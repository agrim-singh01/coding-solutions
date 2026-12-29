class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            Set<Character> set = new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    continue;
                }
                if(set.contains(board[i][j])){
                    return false;
                }
                set.add(board[i][j]);
            }
        }
        /////////////////////////////////////////////////////
        for(int i=0;i<9;i++){
            Set<Character> set = new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[j][i] == '.'){
                    continue;
                }
                if(set.contains(board[j][i])){
                    return false;
                }
                set.add(board[j][i]);
            }
        }
        ///////////////////////////////////////////
        //checck all 3x3 subgrid
        for(int i=0;i<9;i+=3){
            int ei=i+2;
            for(int j=0;j<9;j+=3){
                int ej=j+2;
                if(!checkBox(i,ei,j,ej,board)){
                    return false;
                }
                
            }
           
        }
 return true;
    }
    public boolean checkBox(int si,int ei,int sj,int ej,char[][] board){
        Set<Character> set = new HashSet<>();
        for(int i=si;i<=ei;i++){
            for(int j=sj;j<=ej;j++){
                if(board[j][i] == '.'){
                    continue;
                }
                if(set.contains(board[j][i])){
                    return false;
                }
                set.add(board[j][i]);
            }
        }
        return true;
    }
}