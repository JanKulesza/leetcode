class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int n = s.length();
        int l = 0;
        int longest = 0;

        for(int r = 0; r < n; r++) {
            char c = s.charAt(r);
            if(map.containsKey(c)) {
                if(map.get(c) >= l) {
                    l = map.get(c) + 1;
                }
                map.remove(c);
            }
            longest = Math.max(longest, r - l + 1);
            map.put(c, r);
        }
        return longest;
    }
}