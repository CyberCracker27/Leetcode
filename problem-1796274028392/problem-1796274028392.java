// Last updated: 12/3/2026, 10:30:28 AM
1class Solution {
2    public int[] transformArray(int[] nums) {
3        int e=0,o=0;
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]%2==0){
6                e++;
7            }else{
8                o++;
9            }
10        }
11        int a[]=new int[nums.length];
12        for(int i=0;i<e;i++){
13            a[i]=0;
14        }
15        for(int i=0;i<o;i++){
16            a[i+e]=1;
17        }
18        return a;
19    }
20}