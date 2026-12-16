"""Back up accepted submissions using LeetHub's default paths."""

import json
import os
import re
import time
from html import escape
from http.client import HTTPSConnection, HTTPException
from pathlib import Path

CURSOR = Path(".github/last-leetcode-submission")
EXT = dict(
    bash="sh", c="c", cpp="cpp", csharp="cs", dart="dart", elixir="ex",
    erlang="erl", golang="go", java="java", javascript="js", kotlin="kt",
    mssql="sql", mysql="sql", oraclesql="sql", postgresql="sql", php="php",
    python="py", python3="py", pythondata="py", racket="rkt", ruby="rb",
    rust="rs", scala="scala", swift="swift", typescript="ts",
)
LIST = """query ($offset: Int!) {
  submissionList(offset: $offset, limit: 20) {
    hasNext submissions { id statusDisplay lang titleSlug }
  }
}"""
DETAIL = """query ($id: Int!) {
  submissionDetails(submissionId: $id) {
    code question { questionFrontendId titleSlug title content }
  }
}"""
AUTH_ERROR = "Check LEETCODE_SESSION and LEETCODE_CSRF_TOKEN in Actions secrets."


def query(operation, **variables):
    csrf = os.environ["LEETCODE_CSRF_TOKEN"]
    session = os.environ["LEETCODE_SESSION"]
    if not csrf or not session:
        raise RuntimeError(AUTH_ERROR)
    headers = {
        "Content-Type": "application/json", "Origin": "https://leetcode.com",
        "Referer": "https://leetcode.com/", "X-CSRFToken": csrf,
        "Cookie": f"csrftoken={csrf}; LEETCODE_SESSION={session};",
    }
    body = json.dumps({"query": operation, "variables": variables})
    for delay in (0, 2, 5, 15):
        time.sleep(delay)
        conn = HTTPSConnection("leetcode.com", timeout=30)
        try:
            conn.request("POST", "/graphql/", body, headers)
            response = conn.getresponse()
            if response.status == 429 or response.status >= 500:
                continue
            if response.status != 200:
                raise RuntimeError(f"LeetCode HTTP {response.status}. {AUTH_ERROR}")
            result = json.load(response)
            if result.get("errors") or not result.get("data"):
                raise RuntimeError(f"LeetCode GraphQL request failed. {AUTH_ERROR}")
            return result["data"]
        except (OSError, HTTPException, json.JSONDecodeError):
            continue
        finally:
            conn.close()
    raise RuntimeError("LeetCode unavailable after retries. Run the workflow again.")


def pending(last_id):
    # Newest first. Python and Python3, for example, share one LeetHub file.
    selected = {}
    offset = 0
    while True:
        page = query(LIST, offset=offset).get("submissionList") or {}
        rows = page.get("submissions")
        if not isinstance(rows, list) or not rows:
            raise RuntimeError(f"Missing submission history. {AUTH_ERROR}")
        for row in rows:
            sid = int(row["id"])
            if sid <= last_id:
                return selected
            if row["statusDisplay"] == "Accepted":
                selected.setdefault((row["titleSlug"], EXT[row["lang"]]), sid)
        if not page["hasNext"]:
            raise RuntimeError("Saved checkpoint missing. Verify the LeetCode account.")
        offset += len(rows)
        time.sleep(1)


def save(slug, ext, detail):
    q = detail["question"]
    number = str(q["questionFrontendId"])
    if (not re.fullmatch(r"[0-9]+", number) or q["titleSlug"] != slug
            or not re.fullmatch(r"[a-z0-9-]+", slug) or not detail["code"]):
        raise RuntimeError("Invalid problem or empty solution. Checkpoint unchanged.")
    prefix = number.zfill(4)
    folder = Path(f"{prefix}-{slug}")
    if any(p != folder for p in Path(".").glob(f"{prefix}-*") if p.is_dir()):
        raise RuntimeError(f"Conflicting folder for {prefix}. Check its slug.")
    folder.mkdir(exist_ok=True)
    target = folder / f"{folder.name}.{ext}"
    if any(p != target for p in folder.glob(f"*.{ext}")):
        raise RuntimeError(f"Unexpected solution filename in {folder}.")
    source = detail["code"]
    if not target.exists() or target.read_text().rstrip("\n") != source.rstrip("\n"):
        target.write_text(source.rstrip("\n") + "\n")
        print(f"Saved {target}")
    readme = folder / "README.md"
    if not readme.exists():
        heading = f'[{number}. {escape(q["title"])}](https://leetcode.com/problems/{slug}/)'
        readme.write_text(f"## {heading}\n\n{q['content'] or ''}\n")


def sync():
    jobs = pending(int(CURSOR.read_text()))
    for (slug, ext), sid in jobs.items():
        detail = query(DETAIL, id=sid).get("submissionDetails")
        if not detail:
            raise RuntimeError(f"Cannot read submission {sid}. {AUTH_ERROR}")
        save(slug, ext, detail)
        time.sleep(1)
    if jobs:
        CURSOR.write_text(f"{max(jobs.values())}\n")
    print(f"Checked {len(jobs)} new problem/language pairs.")


if __name__ == "__main__":
    sync()
