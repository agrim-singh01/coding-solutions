class Solution {
    public int numberOfSteps(int num) {
        return check(num);
    }
    private int check(int num){
        if(num == 0) return 0;
        if(num % 2 ==0){
            return 1+check(num/2);
        }else{
            return 1+check(num-1);
        }

    }
}
