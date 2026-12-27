class Solution {
    public long findPermutationDifference(String s, String t) {
        char st[] = s.toCharArray();
        char tt[] = t.toCharArray();
        long sum=0;
       char ch = 'a';
        while(ch<='z'){
            int i=0;
            int j=0;
            while(i<st.length && j<tt.length){
                while(i<st.length && st[i] != ch){
                    i++;
                }
                while(j<tt.length && tt[j] != ch){
                    j++;
                }
                if(i<st.length && j<tt.length){
                    sum+=Math.abs(i-j);
                    i++;
                    j++;
                }
               
            }
             ch++;
        }
        return sum;
    }
}