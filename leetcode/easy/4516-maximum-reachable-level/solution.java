class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(x<100){
            int temp = (x< 70)?fastRate : slowRate;
            if(t>=temp){
                t-=temp;
                x++;
            }else{
                break;
            }
        }
        return x;
    }
}