class Solution {
    public boolean isPalindrome(int x) {
        if(x < 0 || x % 10 == 0)
            return x == 0;
        
        int reversed = 0;
        while(reversed < x) {
            reversed *= 10;
            reversed += x % 10;
            if(reversed == x)
                return true;
            x /= 10;
        }

        return x == reversed;
    }
}