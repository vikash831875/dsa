class Solution {
    public String replaceDigits(String s) {
        String ans = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                char prev = s.charAt(i - 1);
                ch = (char)(prev + (ch - '0'));
            }

            ans = ans + ch;
        }

        return ans;
    }
}