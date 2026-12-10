class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        ArrayList<Integer> list = new ArrayList<>();
        int i=0;
        int j=0;
        int m = nums1.length;
        int n = nums2.length;
        while(i<m && j<n){
            if(nums1[i] == nums2[j]){
                list.add(nums1[i]);
                i++;
                j++;
            }else if(nums1[i]<nums2[j]){
                i++;
            }else{
                j++;
            }
        }
       int[] result = new int[list.size()];
       int idx=0;
       for(int num : list){
        result[idx]=num;
        idx++;
       }
       return result;
    }
}