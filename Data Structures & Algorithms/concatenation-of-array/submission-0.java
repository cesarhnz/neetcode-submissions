class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] numsCombined = new int[nums.length*2];
        for (int i = 0; i < nums.length*2; i++) {
            if (i >= nums.length) {
                numsCombined[i] = nums[i-nums.length];
            } else {
                numsCombined[i] = nums[i];
            }
        }
        return numsCombined;
    }
}