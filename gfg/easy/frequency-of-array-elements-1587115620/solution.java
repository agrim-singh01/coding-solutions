class Solution {
    public ArrayList<Integer> frequencyCount(int[] arr) {
        HashMap<Integer,Integer> map = new HashMap<>();
        ArrayList<Integer> List = new ArrayList<>();
        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int i=1;i<=arr.length;i++){
            List.add(map.getOrDefault(i,0));
        }
        return List;
    }
}
