class Solution {
    public void printNos(int n) {
        if(n==0) return;
        System.out.print(n+" ");
      printNos(n-1);
    }
    // private void print(int i,int n){
    //     if(i==0){
    //         return;
    //     }
    //     System.out.print(i+" ");
    //     print(i-1,n);
    // }
}