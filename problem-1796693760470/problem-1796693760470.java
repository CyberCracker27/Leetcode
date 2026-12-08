// Last updated: 12/8/2026, 7:06:00 AM
1class Solution {
2    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
3        int c=0;
4        for(int i=0;i<fruits.length;i++){
5            int j=0;
6            while(j<baskets.length && fruits[i]>baskets[j]){
7                j++;  
8            }
9            if(j<baskets.length && fruits[i]<=baskets[j]){
10                baskets[j]=0;
11            }else{
12                c++;
13            }
14        }
15        return c;
16    }
17}