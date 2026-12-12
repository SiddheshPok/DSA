class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long pos = 100000;
        long neg = -100000;
        Arrays.sort(nums);
        
        long a =(long)  nums[n-1] * nums[n-2] * pos;
        long b = (long) nums[0] * nums[1] * pos;
        long c = (long) nums[0] * nums[n-1] * neg;
        return Math.max(a,Math.max(b,c));
    }
}