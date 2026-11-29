class Solution {
    public boolean isPalindrome(int x) {
        if(x < 0 || x == 10)
            return false;
        
        long reversed = 0;
        int copy = x;
        while(copy > 0) {
            reversed *= 10;
            reversed += copy % 10;
            copy /= 10;
        }

        return (long)x == reversed;
    }
}