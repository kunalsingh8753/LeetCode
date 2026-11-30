
class Solution {
    public int atMostNGivenDigitSet(String[] digits, int n) {
        String s = String.valueOf(n);
        int len = s.length();
        int m = digits.length;
        int ans = 0;
        for (int i = 1; i < len; i++) {
            ans += Math.pow(m, i);
        }
        for (int i = 0; i < len; i++) {
            int count = 0;

            for (String d : digits) {
                if (d.charAt(0) < s.charAt(i)) {
                    count++;
                }
            }
            ans += count * Math.pow(m, len - i - 1);
            boolean found = false;
            for (String d : digits) {
                if (d.charAt(0) == s.charAt(i)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return ans;
            }
        }
        return ans + 1;
    }
}
