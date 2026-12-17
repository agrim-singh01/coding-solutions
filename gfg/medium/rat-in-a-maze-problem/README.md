# Rat in Maze

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a square binary matrix **maze[][]**  containing values **0** and **1**, find all possible paths for a rat to travel from the top-left cell to the bottom-right cell. The rat can move in four directions: up(U), down(D), left(L), and right(R).

- 1 represents an open cell through which the rat can move.
- 0 represents a blocked cell that cannot be traversed.

The rat can move only through open cells and cannot visit the same cell more than once in a path. Return all valid paths as strings consisting of 'U', 'D', 'L', and 'R', representing the sequence of moves taken by the rat.

 **Note:** Return the paths in lexicographically increasing order. If no valid path exists, return an empty list.

 **Examples:** 

```
Input: maze[][] = [[1, 0, 0, 0], [1, 1, 0, 1], [1, 1, 0, 0], [0, 1, 1, 1]]
Output: ["DDRDRR", "DRDDRR"]
Explanation: There are two valid paths from the source cell (0, 0) to the destination cell (3, 3).

``` ```
Input: maze[][] = [[1, 0], [1, 0]]
Output: []
Explanation: No path exists as the destination cell (1, 1) is blocked.

```

## Solution

**Language:** Java  
**Runtime:** 0.23 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T03:18:04.185Z  

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<String> ratInMaze(int[][] maze) {
        ArrayList<String> ans = new ArrayList<>();
        int n = maze.length;

       
        if (n == 0 || maze[0][0] == 0 || maze[n - 1][n - 1] == 0) {
            return ans;
        }

        boolean[][] vis = new boolean[n][n];
        solve(0, 0, n, vis, ans, "", maze);
        return ans;
    }

    void solve(int i, int j, int n, boolean[][] vis, ArrayList<String> ans, String temp, int[][] arr) {
       
        if (i < 0 || i >= n || j < 0 || j >= n || arr[i][j] == 0 || vis[i][j]) {
            return;
        }

        
        if (i == n - 1 && j == n - 1) {
            ans.add(temp);
            return;
        }

       
        vis[i][j] = true;

       
        solve(i + 1, j, n, vis, ans, temp + 'D', arr);
        solve(i, j - 1, n, vis, ans, temp + 'L', arr);
        solve(i, j + 1, n, vis, ans, temp + 'R', arr);
        solve(i - 1, j, n, vis, ans, temp + 'U', arr);

        
        vis[i][j] = false;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/rat-in-a-maze-problem/1)