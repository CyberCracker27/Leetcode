// Last updated: 12/10/2026, 7:18:35 AM
1class Solution {
2    public int countPrefixSuffixPairs(String[] words) {
3        int c=0;
4        for(int i=0;i<words.length;i++){
5            for(int j=i+1;j<words.length;j++){
6                if(isprefixandsuffix(words[i],words[j])){
7                    c++;
8                }
9            }
10        }
11        return c;
12    }
13    public boolean isprefixandsuffix(String a,String b){
14        if(a.length()<=b.length()){
15            boolean f=true;
16            for(int i=0;i<a.length();i++){
17                if(a.charAt(i)!=b.charAt(i)){
18                    f=false;
19                }
20            }
21            int j=b.length()-1;
22            for(int i=a.length()-1;i>=0;i--){
23                if(a.charAt(i)!=b.charAt(j)){
24                    f=false;
25                }
26                j--;
27            }
28            return f;
29
30        }else{
31            return false;
32        }
33    }
34}