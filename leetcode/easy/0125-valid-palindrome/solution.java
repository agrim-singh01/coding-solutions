class Solution {
    public boolean isPalindrome(String s) {
       return palindrome(s,0,s.length()-1);
    }
    private boolean palindrome(String s,int left,int right){
        if(left>=right){
            return true;
        }
        char i = s.charAt(left);
        char j = s.charAt(right);

        if(Character.isLetterOrDigit(i)== false){
            return palindrome(s,left+1,right);
        }
        if(Character.isLetterOrDigit(j)==false){
          return  palindrome(s,left,right-1);
        }
        if(Character.toLowerCase(i) != Character.toLowerCase(j)){
            return false;
        }
        return palindrome(s,left+1,right-1);
    }
}