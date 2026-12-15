class Solution {
    public String countAndSay(int n) {
        if(n==1) return "1";
        String s = countAndSay(n - 1);
        String ans = "";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int frq=1;
            while(i<s.length()-1 && s.charAt(i) == s.charAt(i+1)){
                i++;
                frq++;
            }
            ans+=frq;
            ans+=ch;
        }
        return ans;
    }
}