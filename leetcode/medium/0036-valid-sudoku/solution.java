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
            Set<Character> set = new HashSet<>();
            int st = (k/3)*3;
            int ed = (k%3)*3;
            for(int i=0;i<3;i++){
                for(int j=0;j<3;j++){
                    if(box[st+i][ed+j]=='.'){
                        continue;
                    }
                    if(!set.add(box[st+i][ed+j])){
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
        return (cols(board) && boxes(board));
    }
}