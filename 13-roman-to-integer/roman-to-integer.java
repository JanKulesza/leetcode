class Solution {
    private int toRoman(char c) {
        return switch(c) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            case 'M' -> 1000;
            default -> 0;
        };
    }
    public int romanToInt(String s) {
        int out = toRoman(s.charAt(s.length() - 1));
        boolean isSub = false;
        for (int i = s.length() - 2; i >= 0; i--) {
            if(toRoman(s.charAt(i)) < toRoman(s.charAt(i + 1))
            || isSub && s.charAt(i) == s.charAt(i + 1)) {
                isSub = true;
                out -= toRoman(s.charAt(i));
                continue;
            }
            isSub = false;
            out += toRoman(s.charAt(i));
        }
        return out;
    }
}