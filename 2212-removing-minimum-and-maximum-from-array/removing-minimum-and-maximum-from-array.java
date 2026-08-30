class Solution {
    public int minimumDeletions(int[] nums) {

        int min_index = 0;
        int max_index = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] < nums[min_index]) {
                min_index = i;
            }

            if (nums[i] > nums[max_index]) {
                max_index = i;
            }
        }

        int left = Math.min(min_index, max_index);
        int right = Math.max(min_index, max_index);

        int front = right + 1;
        int back = n - left;
        int mid = (left + 1) + (n - right);

        return Math.min(front, Math.min(back, mid));
    }
}