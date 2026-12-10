class Solution {
    public static ArrayList<Integer> findUnion(int a[], int b[]) {
        Set<Integer> set = new HashSet<>();
        for(int num : a){
            set.add(num);
        }
        for(int num : b){
                set.add(num);
            }
        
        ArrayList<Integer> res = new ArrayList<>(set);
        Collections.sort(res);
        return res;
    }
}
