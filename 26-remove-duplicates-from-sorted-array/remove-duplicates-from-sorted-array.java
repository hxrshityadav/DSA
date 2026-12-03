class Solution {
    public int removeDuplicates(int[] nums) {
        int k = 1;

        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[k - 1]) {
                nums[k] = nums[read];
                k++;
            }
        }

        return k;
    }
}