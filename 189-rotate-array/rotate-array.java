class Solution {
    public void rotate(int[] nums, int k) {
        // int ans[] = new int[nums.length];
        // for(int i = 0; i < nums.length; i++) {
        //     ans[(i+k) % nums.length] = nums[i];
        // }
        // for(int j = 0; j < nums.length; j++) {
        //     nums[j] = ans[j];
        // }
        int n = nums.length;
        int ans[] = new int[n];
        for(int i = 0; i < n; i++) {
            // ans[i] = nums[(i+k)%n];  for left by k!!!
            ans[(i+k)%n] = nums[i];
        }
        for(int j = 0; j < n; j++) {
            nums[j] = ans[j];
        }
    }
}