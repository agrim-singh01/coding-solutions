class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
       List<Integer> list = new ArrayList<>(map.values());
       Collections.sort(list);
       int d = list.size()-k;
       if(d<=0){
        return 0;
       }
       int del=0;
       for(int i=0;i<d;i++){
            del+=list.get(i);
       }
       return del;
        
    }
}