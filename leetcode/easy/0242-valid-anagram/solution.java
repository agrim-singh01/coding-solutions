class Solution {
    public boolean isAnagram(String s, String t) {
       if(s.length() != t.length()){
        return false;
       }
       HashMap<Character,Integer> map = new HashMap<>();
       for(int i=0;i<s.length();i++){
        char ss = s.charAt(i);
        map.put(ss,map.getOrDefault(ss,0)+1);
       }
       for(int i=0;i<t.length();i++){
        char tt = t.charAt(i);
        if(map.containsKey(tt) && map.get(tt)>0){
        int curr = map.getOrDefault(tt,0);
        map.put(tt,curr-1);
        }else{
            return false;
        }
       }
       return true; 
    }
}