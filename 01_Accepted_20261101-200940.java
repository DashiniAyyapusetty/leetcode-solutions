class Solution {
    public boolean isPalindrome(String s) {

        String clean = "";
        String reverse = "";

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(Character.isLetterOrDigit(ch)) {
                clean += Character.toLowerCase(ch);
            }
        }

        for(int i = clean.length() - 1; i >= 0; i--) {
            reverse += clean.charAt(i);
        }

        return clean.equals(reverse);
    }
}