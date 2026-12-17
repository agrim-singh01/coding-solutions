class Solution {
    public boolean checkIfPangram(String sentence) {
        if(sentence.length()<26){
            return false;
        }
        Set<Character> set = new HashSet<>();
        for(char num : sentence.toCharArray()){
            set.add(num);
        }
        if(set.size()==26){
            return true;
        }
        return false;
    }
}