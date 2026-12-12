class Solution {
    public long maxProduct(int[] nums) {
        int max1 = -1;
        int max2 = -1;
        
        for (int num : nums) {
            int value = Math.abs(num);
            if (value >= max1) {
                max2 = max1;
                max1 = value;
            } else if (value > max2) {
                max2 = value;
            }
        }
        
        return (long) max1 * max2 * 100000L;
    }
}