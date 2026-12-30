// Last updated: 12/30/2026, 7:28:19 AM
1class NumArray {
2    int arr[];
3    public NumArray(int[] nums) {
4        arr=new int[nums.length];
5        for(int i=0;i<nums.length;i++){
6            arr[i]=nums[i];
7        }
8    }
9    
10    public int sumRange(int left, int right) {
11        int c=0;
12        for(int i=left;i<=right;i++){
13            c+=arr[i];
14        }
15        return c;
16    }
17}
18
19/**
20 * Your NumArray object will be instantiated and called as such:
21 * NumArray obj = new NumArray(nums);
22 * int param_1 = obj.sumRange(left,right);
23 */