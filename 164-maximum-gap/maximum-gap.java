class Solution {
    private void digitSort(int[] nums, int exp, int[] output) {
        int[] count = new int[10];
        for(int num : nums)
            count[(num / exp) % 10]++;

        for(int i = 1; i < 10; i++)
            count[i] = count[i] + count[i - 1];

        for(int i = nums.length - 1; i >= 0; i--) {
            output[--count[(nums[i] / exp) % 10]] = nums[i];
        }

        System.arraycopy(output, 0, nums, 0 , nums.length);
    }
    public int maximumGap(int[] nums) {
        if(nums.length < 2)
            return 0;
        int max = Arrays.stream(nums).max().getAsInt();
        int[] output = new int[nums.length];
        for(int exp = 1; max / exp > 0; exp *= 10) {
            digitSort(nums, exp, output);
        }

        max = 0;
        for(int i = 1; i < nums.length; i++) {
            max = nums[i] - nums[i - 1] > max ? nums[i] - nums[i - 1] : max;
        }

        return max;
    }
}