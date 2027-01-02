class Solution {
    public int secondHighest(String s) {
        char[] arr = s.toCharArray();
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]<='9' && arr[i]>='0'){
                int num = arr[i]-'0';
            if(num > largest){
                second = largest;
                largest = num;
            }else if(num > second && num < largest){
                second = num;
            }
            
            }
        }
       
      
        if(second == Integer.MIN_VALUE){
            return -1;
        }
         return second;
        
    }
}