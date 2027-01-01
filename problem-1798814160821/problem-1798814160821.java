// Last updated: 1/1/2027, 8:06:00 PM
1class Solution {
2    public int[] getSneakyNumbers(int[] nums) {
3        HashMap<Integer,Integer> map=new HashMap<>();
4        List<Integer> li=new ArrayList<>();
5        for(int i=0;i<nums.length;i++){
6            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
7        }
8        for(int i:map.keySet()){
9            if(map.get(i)>1){
10                li.add(i);
11            }
12        }
13        int arr[]=new int[li.size()];
14        int i=0;
15        for(int j:li){
16            arr[i++]=j;
17        }
18        return arr;
19    }
20}