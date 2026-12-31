
class Solution {
    public long countSubarrays(int[] nums, int k) {

        int max = 0;

        // Find maximum element in the array
        for (int num : nums) {
            max = Math.max(max, num);
        }

        int left = 0;
        int count = 0;
        long ans = 0;

        // Expand the window
        for (int right = 0; right < nums.length; right++) {

            // Count occurrences of maximum element
            if (nums[right] == max) {
                count++;
            }

            // Shrink while window is valid
            while (count >= k) {

                // Count all valid extensions
                ans += nums.length - right;

                // Remove left element
                if (nums[left] == max) {
                    count--;
                }

                left++;
            }
        }

        return ans;
    }
}
