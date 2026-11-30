class Solution {
    public void sortColors(int[] nums) {
        int[] count = new int[3];

        for(int n : nums)
            count[n]++;
        
        int i = 0;
        for(int n = 0; n < 3; n++) {
            while(count[n]-- > 0) {
                nums[i++] = n;
            }
        }
    }
}