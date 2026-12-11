// Last updated: 12/11/2026, 7:30:35 AM
1class Solution {
2    public void setZeroes(int[][] matrix) {
3        int row =matrix.length;
4        int col=matrix[0].length;
5        boolean firstrowhaszero=false;
6        boolean firstcolhaszero=false;
7
8        for(int i=0;i<col;i++){
9            if(matrix[0][i]==0){
10                firstrowhaszero=true;
11                break;
12            }
13        }
14
15        for(int j=0;j<row;j++){
16            if(matrix[j][0]==0){
17                firstcolhaszero=true;
18                break;
19            }
20        }
21
22        for(int i=1;i<matrix.length;i++){
23            for(int j=1;j<matrix[0].length;j++){
24                if(matrix[i][j]==0){
25                    matrix[i][0]=0;
26                    matrix[0][j]=0;
27                }
28            }
29        }
30
31        for(int i=1;i<row;i++){
32            if(matrix[i][0]==0){
33                for(int j=1;j<col;j++){
34                    matrix[i][j]=0;
35                }
36            }
37        }
38
39        for(int i=1;i<col;i++){
40            if(matrix[0][i]==0){
41                for(int j=1;j<row;j++){
42                    matrix[j][i]=0;
43                }
44            }
45        }
46        if (firstrowhaszero) {
47            for (int c = 0; c < col; c++) {
48                matrix[0][c] = 0;
49            }
50        }
51        if (firstcolhaszero) {
52            for (int r = 0; r < row; r++) {
53                matrix[r][0] = 0;
54            }
55        } 
56
57    }
58}