// Last updated: 12/9/2026, 7:21:37 AM
1class Solution {
2    public int[] arrayChange(int[] nums, int[][] operations) {
3        HashMap<Integer,Integer> map=new HashMap<>();
4        for(int i=0;i<nums.length;i++){
5            map.put(nums[i],i);
6        }
7        for(int[] a:operations){
8            nums[map.get(a[0])]=a[1];
9            map.put(a[1],map.get(a[0]));
10        }
11        return nums;
12    }
13}