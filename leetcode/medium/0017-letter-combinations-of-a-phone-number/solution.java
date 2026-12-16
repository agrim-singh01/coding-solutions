class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        
        // Edge case: return an empty list if input is empty
        if (digits == null || digits.isEmpty()) {
            return ans;
        }

        Map<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        solve(0, digits, "", map, ans);
        return ans;
    }

    private void solve(int index, String s, String temp, Map<Character, String> map, List<String> ans) {
        if (index == s.length()) {
            ans.add(temp);
            return;
        }

        char ch = s.charAt(index);
        String str = map.get(ch);

        for (int i = 0; i < str.length(); i++) {
            temp += str.charAt(i);
            solve(index + 1, s, temp, map, ans);
            temp = temp.substring(0, temp.length() - 1);
        }
    }
}
