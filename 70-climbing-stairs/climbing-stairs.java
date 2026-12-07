class Solution {
    public int climbStairs(int n) {
        if(n < 3)
            return n;
        int last = 1;
        int curr = 2;
        for(int i = 2; i < n; i++) {
            int temp = last + curr;
            last = curr;
            curr = temp;
        }
        return curr;
    }
}