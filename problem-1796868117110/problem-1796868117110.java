// Last updated: 12/10/2026, 7:31:57 AM
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int arr[]=new int[nums.length];
4        int leftsum=0,rightsum=0;
5        for(int i=0;i<nums.length;i++){
6            rightsum+=nums[i];
7        }
8        for(int i=0;i<nums.length;i++){
9            rightsum-=nums[i];
10            arr[i]=Math.abs(leftsum-rightsum);
11            leftsum+=nums[i];
12        }
13        return arr;
14    }
15}