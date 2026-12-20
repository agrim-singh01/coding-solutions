class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        Map<Character,Integer> map = new HashMap<>();
        int total=0;
        for(int i=0;i<limits.length;i++){
            map.put(chars.charAt(i),limits[i]);
        }
        for(int i=0;i<word.length();i++){
            char ch =word.charAt(i);
            if(map.containsKey(ch) && (map.get(ch)>0)){
                total++;
                 map.put(ch,map.get(ch)-1);
            }
           
        }
        return total;
    }
}