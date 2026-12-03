class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int n = s.length();
        int l = 0;
        int curr = 0;
        int longest = 0;

        for(int r = 0; r < n; r++) {
            char c = s.charAt(r);
            if(set.contains(c)) {
                while(set.contains(c)) {
                    set.remove(s.charAt(l));
                    l++;
                    curr--;
                }
            }
            longest = Math.max(longest, ++curr);
            set.add(c);
        }
        return longest;
    }
}