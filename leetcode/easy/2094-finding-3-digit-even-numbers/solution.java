class Solution {
    public int[] findEvenNumbers(int[] digits) {
        boolean[] tf = new boolean[900];
        int count = 0;

        for (int i = 0; i < digits.length; i++) {
            if (digits[i] == 0) {
                continue;
            }
            for (int j = 0; j < digits.length; j++) {
                if (i == j) {
                    continue;
                }
                for (int k = 0; k < digits.length; k++) {
                    if (i == k || j == k || digits[k] % 2 != 0) {
                        continue;
                    }
                    
                    int num = digits[i] * 100 + digits[j] * 10 + digits[k];
                    if (!tf[num - 100]) {
                        tf[num - 100] = true;
                        count++;
                    }
                }
            }
        }

        int[] result = new int[count];
        int idx = 0;
        for (int i = 0; i < 900; i++) {
            if (tf[i]) {
                result[idx++] = i + 100;
            }
        }

        return result;
    }
}
