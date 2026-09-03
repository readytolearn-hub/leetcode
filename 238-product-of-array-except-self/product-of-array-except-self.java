class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] ans = new int[nums.length];

        // Product of elements to the left
        int leftProduct = 1;

        for (int i = 0; i < nums.length; i++) {
            ans[i] = leftProduct;
            leftProduct *= nums[i];
        }

        // Product of elements to the right
        int rightProduct = 1;

        for (int i = nums.length - 1; i >= 0; i--) {
            ans[i] *= rightProduct;
            rightProduct *= nums[i];
        }

        return ans;
    }
}