class Solution {
    int getCount(String s, int k) {
       int[] count = new int[26];
           
            solve(s,0,count);
            int result = 0;
                    for (int freq : count) {
                        if (freq == k) {
                            result++;
                        }
                    }
                    return result;
    }
    private void solve(String s,int i,int[] count){
        if (i == s.length()) {
                   return;
               }
        if (i == 0 || s.charAt(i) != s.charAt(i - 1)) {
                char ch = s.charAt(i);
                count[ch - 'a']++;
             }
             solve(s,i+1,count);
    }
}