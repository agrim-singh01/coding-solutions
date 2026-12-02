class Solution {
    private boolean rows(char[] row){
        Set<Character> set = new HashSet<>();
        
        for(char x : row){
            if(x == '.'){
                continue;
            }
            if(!set.add(x)){
                return false;
            }
        }
         return true;
    }
    private boolean cols(char[][] col){
       for(int i=0;i<col[0].length;i++){
         Set<Character> set = new HashSet<>();
        for(int j=0;j<col.length;j++){
            if(col[j][i] == '.'){
                continue;
            }
            if(!set.add(col[j][i])){
                return false;
            }
        }
       }
       return true;
    }
    private boolean boxes(char[][] box){
        for(int k=0;k<9;k++){
            int r = (k/3)*3;
            int c=(k%3)*3;
        HashSet<Character> set = new HashSet<>();
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){

                if(box[r+i][c+j] == '.'){
                    continue;
                }
                if(!set.add(box[r+i][c+j])){
                    return false;
                }
            }
        }
        }
        return true;
    }
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<board.length;i++){
            if(rows(board[i])==false){
                return false;
            }
        }
        return (cols(board)&&boxes(board));
    }
}