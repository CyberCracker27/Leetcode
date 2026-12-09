// Last updated: 12/9/2026, 7:08:44 AM
1class Solution {
2    public int maxCount(int[] banned, int n, int maxSum) {
3        int arr[]=new int[10001];
4        for(int i=0;i<banned.length;i++){
5            arr[banned[i]]=1;
6        }
7        long sum=0;
8        int cnt=0;
9        for(int i=1;i<=n;i++){
10            if(arr[i]==1) continue;
11            sum+=i;
12            if(sum>maxSum){
13                break;
14            }
15            cnt++;
16        }
17        return cnt;
18    }
19}