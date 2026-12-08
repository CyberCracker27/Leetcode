// Last updated: 12/8/2026, 6:57:19 AM
1class Solution {
2    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
3        int c=0;
4        for(int a:arr1){
5            if(isvalid(a,arr2,d)) c++;
6        }
7        return c;
8    }
9    public boolean isvalid(int a,int arr[],int d){
10        for(int b:arr){
11            if(Math.abs(a-b)<=d) return false;
12        }
13        return true;
14    }
15}