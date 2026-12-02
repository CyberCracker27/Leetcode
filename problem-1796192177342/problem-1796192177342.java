// Last updated: 12/2/2026, 11:46:17 AM
1class Solution {
2    public int maximumCount(int[] nums) {
3        int p=0,n=0;
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]>0){
6                p++;
7            }
8            if(nums[i]<0){
9                n++;
10            }
11        }
12        return p>n?p:n;
13    }
14}