class Solution {
    public int minDeletion(String s, int k) {
      int[] counts = new int[26];
      for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        counts[ch-'a']++;
      }  
      List<Integer> list = new ArrayList<>();
      for(int i=0;i<counts.length;i++){
        if(counts[i]>0){
        list.add(counts[i]);
        }
      }
      Collections.sort(list);
      int d =list.size()-k;
      if(d<=0){
        return 0;
      } 
      int mindel = 0;
      for(int i=0;i<d;i++){
        mindel+=list.get(i);
      }
      return mindel;
    }
}