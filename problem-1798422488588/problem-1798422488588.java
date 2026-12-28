// Last updated: 12/28/2026, 7:18:08 AM
1class Solution {
2    public int maxProductDifference(int[] nums) {
3        Arrays.sort(nums);
4        int i=0,j=nums.length-1;
5        return (nums[j]*nums[j-1])-(nums[i]*nums[i+1]);
6    }
7}