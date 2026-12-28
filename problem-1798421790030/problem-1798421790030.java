// Last updated: 12/28/2026, 7:06:30 AM
1class Solution {
2    public int largestSumAfterKNegations(int[] nums, int k) {
3        Arrays.sort(nums);
4        for(int i=0;i<k;i++){
5            nums[0]=0-nums[0];
6            Arrays.sort(nums);
7        }
8        int c=0;
9        for(int i=0;i<nums.length;i++){
10            c+=nums[i];
11        }
12        return c;
13    }
14}