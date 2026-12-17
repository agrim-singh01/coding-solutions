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
