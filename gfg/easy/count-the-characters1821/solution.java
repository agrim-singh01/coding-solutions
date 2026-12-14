class Solution {
    int getCount(String s, int k) {
       int[] count = new int[26];
              for(int i=0;i<s.length();i++){
            if (i == 0 || s.charAt(i) != s.charAt(i - 1)) {
                char ch = s.charAt(i);
                count[ch - 'a']++;
             }
              }
              int co=0;
              
              for(int i=0;i<count.length;i++){
                  if(count[i]==k){
                      co++;
                  }
              }
              return co;
              
        
    }
}