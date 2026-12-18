class Solution {
    public void printNos(int n) {
      print(n,n);
    }
    private void print(int i,int n){
        if(i==0){
            return;
        }
        System.out.print(i+" ");
        print(i-1,n);
    }
}