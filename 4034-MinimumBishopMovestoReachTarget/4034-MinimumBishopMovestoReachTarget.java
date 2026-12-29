// Last updated: 12/29/2026, 7:31:52 AM
1class Solution {
2    public int minBishopMoves(int[] source, int[] target) {
3        if((source[0]+source[1])%2!=(target[0]+target[1])%2){
4            return -1;
5        }
6        if(Math.abs(source[0]-target[0])==Math.abs(source[1]-target[1])){
7            return 1;
8        }
9        return 2;
10    }
11}