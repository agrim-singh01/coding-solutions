class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        if (bulbs.size() == 0) {
            return new ArrayList<>();
        }
        
        List<Integer> res = new ArrayList<>();
        Collections.sort(bulbs);
        
        int count = 1;
        for (int i = 1; i < bulbs.size(); i++) {
            if (bulbs.get(i).equals(bulbs.get(i - 1))) {
                count++;
            } else {
                if (count % 2 != 0) {
                    res.add(bulbs.get(i - 1));
                }
                count = 1; 
            }
        }
        
      
        if (count % 2 != 0) {
            res.add(bulbs.get(bulbs.size() - 1));
        }
        
        return res;
    }
}
