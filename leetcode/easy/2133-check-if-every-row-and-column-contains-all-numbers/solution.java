class Solution {
    public boolean checkValid(int[][] matrix) {
       
        for(int i=0;i<matrix.length;i++){
            Set<Integer> set1 = new HashSet<>();
            Set<Integer> set2 = new HashSet<>();
            for(int j=0;j<matrix[i].length;j++){
                if(!set1.add(matrix[i][j]) && !set2.add(matrix[i][j])){
                    return false;
                }
            }
        }
        return true;
    }
}