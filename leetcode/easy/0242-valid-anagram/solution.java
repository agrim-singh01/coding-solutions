class Solution {
    public boolean isAnagram(String s, String t) {
       if(s.length() != t.length()){
        return false;
       }
       HashMap<Character,Integer> map1 = new HashMap<>();
       HashMap<Character,Integer> map2 = new HashMap<>();
       for(int i=0;i<s.length();i++){
        char ss = s.charAt(i);
        map1.put(ss,map1.getOrDefault(ss,0)+1);
       }
       for(int i=0;i<t.length();i++){
        char tt = t.charAt(i);
        map2.put(tt,map2.getOrDefault(tt,0)+1);
       }
       return map1.equals(map2); 
    }
}