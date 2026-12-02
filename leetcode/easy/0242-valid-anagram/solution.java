class Solution {
    public boolean isAnagram(String s, String t) {
         if(s.length() != t.length()){
            return false;
         }
         HashMap<Character,Integer> map1 = new HashMap<>();
         HashMap<Character,Integer> map2 = new HashMap<>();

         for(int i=0;i<s.length();i++){
            char ss = s.charAt(i);
            if(map1.containsKey(ss)){
                int curr = map1.get(ss);
                map1.put(ss,curr+1);
            }else{
                map1.put(ss,1);
            }
         }
         for(int i=0;i<t.length();i++){
            char tt = t.charAt(i);
            if(map2.containsKey(tt)){
                int curr=map2.get(tt);
                map2.put(tt,curr+1);
            }else{
                map2.put(tt,1);
            }
         }
         return map1.equals(map2);
    }
}