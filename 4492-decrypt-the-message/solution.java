class Solution {
    public String decryptMessage(String message) {
        String[] tokens = message.split(" ");
        String[] result = new String[tokens.length];

        for (int i = 0; i < tokens.length; i++) {
            int hashIdx = tokens[i].indexOf('#');
            String word = tokens[i].substring(0, hashIdx);
            int shift = Integer.parseInt(tokens[i].substring(hashIdx + 1)) % 26;

            char[] chars = word.toCharArray();
            for (int j = 0; j < chars.length; j++) {
                if (chars[j] >= 'a' && chars[j] <= 'z') {
                    chars[j] = (char) ((chars[j] - 'a' - shift + 26) % 26 + 'a');
                } else if (chars[j] >= 'A' && chars[j] <= 'Z') {
                    chars[j] = (char) ((chars[j] - 'A' - shift + 26) % 26 + 'A');
                }
            }
            result[i] = new String(chars);
        }

        return String.join(" ", result);
    }
}

