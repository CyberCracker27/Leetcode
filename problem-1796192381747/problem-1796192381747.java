// Last updated: 12/2/2026, 11:49:41 AM
1class Solution {
2    public List<Integer> targetIndices(int[] nums, int target) {
3        Arrays.sort(nums);
4        List<Integer> li=new ArrayList<>();
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]==target){
7                li.add(i);
8            }
9        }
10        return li;
11    }
12}