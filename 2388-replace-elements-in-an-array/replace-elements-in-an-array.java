class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>(n);
        for(int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }
        for(int[] op : operations) {
            int i = map.remove(op[0]);
            nums[i] = op[1];
            map.put(op[1], i);
        }

        return nums;
    }
}