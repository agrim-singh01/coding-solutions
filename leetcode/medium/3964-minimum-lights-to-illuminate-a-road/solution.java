class Solution {
    public int minLights(int[] lights) {
        int[] diff = new int[lights.length+1];
        boolean[] lit = new boolean[lights.length];
        for(int i=0;i<lights.length;i++){
            if(lights[i]>0){
            int left=Math.max(0,i-lights[i]);
            int right = Math.min(lights.length-1,i+lights[i]);
            diff[left]++;
            diff[right+1]--;
            }
        }
        int added = 0;
        for(int i=0;i<lights.length;i++){
            added+=diff[i];
            if(added>0){
                lit[i]=true;
            }
        }
        int i=0,minbulb=0;
        while(i<lights.length){
            if(!lit[i]){
                minbulb++;
                i+=3;
            }else{
                i++;
            }
        }
        return minbulb;
    }
}