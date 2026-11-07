class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] numsCombined = new int[nums.length*2];
        int n = nums.length;
        for (int i = 0; i < nums.length; i++) {
            numsCombined[i] = nums[i];
            numsCombined[i + n] = nums[i];
        }
        return numsCombined;
    }
}