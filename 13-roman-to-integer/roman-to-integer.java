class Solution {
    private Map<Character, Integer> romanMap = new HashMap<>(Map.of(
                'I', 1,
                'V', 5,
                'X', 10,
                'L', 50,
                'C', 100,
                'D', 500,
                'M', 1000)
            );
    public int romanToInt(String s) {
        int out = romanMap.get(s.charAt(s.length() - 1));
        boolean isSub = false;
        for (int i = s.length() - 2; i >= 0; i--) {
            if(romanMap.get(s.charAt(i)) < romanMap.get(s.charAt(i + 1))
            || isSub && s.charAt(i) == s.charAt(i + 1)) {
                isSub = true;
                out -= romanMap.get(s.charAt(i));
                continue;
            }
            isSub = false;
            out += romanMap.get(s.charAt(i));
        }
        return out;
    }
}