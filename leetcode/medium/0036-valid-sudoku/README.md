# Valid Sudoku

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Determine if a `9 x 9` Sudoku board is valid. Only the filled cells need to be validated  **according to the following rules** :

- Each row must contain the digits 1-9 without repetition.
- Each column must contain the digits 1-9 without repetition.
- Each of the nine 3 x 3 sub-boxes of the grid must contain the digits 1-9 without repetition.

 **Note:** 

- A Sudoku board (partially filled) could be valid but is not necessarily solvable.
- Only the filled cells need to be validated according to the mentioned rules.

 

Original
Java
 **Example 1:** 

```
Input: board = 
[["5","3",".",".","7",".",".",".","."]
,["6",".",".","1","9","5",".",".","."]
,[".","9","8",".",".",".",".","6","."]
,["8",".",".",".","6",".",".",".","3"]
,["4",".",".","8",".","3",".",".","1"]
,["7",".",".",".","2",".",".",".","6"]
,[".","6",".",".",".",".","2","8","."]
,[".",".",".","4","1","9",".",".","5"]
,[".",".",".",".","8",".",".","7","9"]]
Output: true

```

 **Example 2:** 

```
Input: board = 
[["8","3",".",".","7",".",".",".","."]
,["6",".",".","1","9","5",".",".","."]
,[".","9","8",".",".",".",".","6","."]
,["8",".",".",".","6",".",".",".","3"]
,["4",".",".","8",".","3",".",".","1"]
,["7",".",".",".","2",".",".",".","6"]
,[".","6",".",".",".",".","2","8","."]
,[".",".",".","4","1","9",".",".","5"]
,[".",".",".",".","8",".",".","7","9"]]
Output: false
Explanation: Same as Example 1, except with the 5 in the top left corner being modified to 8. Since there are two 8's in the top left 3x3 sub-box, it is invalid.

```

 

 **Constraints:** 

- board.length == 9
- board[i].length == 9
- board[i][j] is a digit 1-9 or '.'.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 51.42%)  
**Memory:** 45.9 MB (beats 65.17%)  
**Submitted:** 2026-12-02T10:15:06.060Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/valid-sudoku/)