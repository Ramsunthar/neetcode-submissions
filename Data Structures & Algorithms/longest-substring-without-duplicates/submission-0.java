class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] chars = s.toCharArray();
        int n = s.length();
        int maxLen = 0;                                    // final answer → outside the loops

        for (int i = 0; i < n; i++) {
            HashSet<Character> charSet = new HashSet<>();  // current attempt → fresh for each start
            charSet.add(chars[i]);                         // include the start character
            int count = 1;

            for (int j = i + 1; j < n; j++) {
                if (charSet.contains(chars[j])) {
                    break;                                 // repeat: stop this start, try the next i
                }
                charSet.add(chars[j]);
                count++;                                   // count only characters you actually added
            }
            maxLen = Math.max(maxLen, count);
        }
        return maxLen;
    }
}