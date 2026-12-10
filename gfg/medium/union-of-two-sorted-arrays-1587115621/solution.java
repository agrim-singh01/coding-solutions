class Solution {
    public static ArrayList<Integer> findUnion(int a[], int b[]) {
        ArrayList<Integer> list = new ArrayList<>();
       int i=0;
       int j=0;
       int m = a.length;
       int n = b.length;
       while(i<m && j<n){
           if(a[i]<=b[j]){
               if(list.isEmpty() || (list.get(list.size()-1)!=a[i])){
                   list.add(a[i]);
                  
               }
               i++;
           }else{
               if(list.isEmpty() || (list.get(list.size()-1)!=b[j])){
                   list.add(b[j]);
                  
               }
               j++;
           }
       }
       while(i<m){
            if(list.isEmpty() || (list.get(list.size()-1)!=a[i])){
                   list.add(a[i]);
                   
               }
               i++;
       }
       while(j<n){
            if(list.isEmpty() || (list.get(list.size()-1)!=b[j])){
                   list.add(b[j]);
                  
               }
               j++;
       }
       return list;
        
    }
}
