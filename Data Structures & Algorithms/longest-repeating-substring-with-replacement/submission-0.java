class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();   // created once, outside the loop
        int l = 0;
        int res = 0;

        for (int r = 0; r < s.length(); r++) {            // r is the loop variable
            char c = s.charAt(r);
            map.put(c, map.getOrDefault(c, 0) + 1);

            while ((r - l + 1) - maxFreq(map) > k) {      // too many changes → shrink
                char left = s.charAt(l);
                map.put(left, map.get(left) - 1);
                l++;
            }

            res = Math.max(res, r - l + 1);               // window is valid here
        }
        return res;
    }

    // biggest count in the window
    private int maxFreq(Map<Character, Integer> map) {
        int max = 0;
        for (int v : map.values()) {
            max = Math.max(max, v);
        }
        return max;
    }
}