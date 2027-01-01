// Last updated: 1/1/2027, 8:11:06 PM
1class Solution {
2    public List<Integer> findDuplicates(int[] nums) {
3        List<Integer> li=new ArrayList<>();
4        HashMap<Integer,Integer> map=new HashMap<>();
5        for(int i=0;i<nums.length;i++){
6            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
7        }
8        for(int i:map.keySet()){
9            if(map.get(i)>1){
10                li.add(i);
11            }
12        }
13        return li;
14    }
15}