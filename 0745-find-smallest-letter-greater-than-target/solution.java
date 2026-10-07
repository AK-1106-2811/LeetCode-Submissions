class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int min = Integer.MAX_VALUE;
        for(int i = 0;i<letters.length;i++)
        {
            if(letters[i]-target<min && letters[i]-target>0)
            {
                min = letters[i]-target;
            }
        }
        if(min== Integer.MAX_VALUE)
        {
            return letters[0];
        }
        return (char)(min+target);
    }
}
