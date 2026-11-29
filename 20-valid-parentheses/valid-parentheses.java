class Solution {
    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(c == '(' || c == '[' || c == '{') {
                st.push(c);
                continue;
            }
            if(st.isEmpty() || Math.abs(st.pop() - c) > 2)
                return false;
        }
        return st.isEmpty();
    }
}