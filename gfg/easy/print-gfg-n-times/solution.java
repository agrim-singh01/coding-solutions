class Solution {
    void printGfg(int n) {
        print(1,n);
    }
    private void print(int i,int n){
        if(i>n){
            return;
        }
        System.out.print("GFG"+" ");
        print(i+1,n);
    }
}