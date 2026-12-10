class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        java.util.Map<Integer, Integer> index = new java.util.HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            index.put(nums[i], i);
        }
        for (int[] op : operations) {
            int oldValue = op[0];
            int newValue = op[1];
            int idx = index.remove(oldValue);
            nums[idx] = newValue;
            index.put(newValue, idx);
        }
        return nums;
    }
}