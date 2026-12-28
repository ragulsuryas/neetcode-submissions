class Solution {
    public boolean isPalindrome(String s) {
        int i=0, j=s.length()-1;
        while (i <= j) {
            if (!alphaNumeric(s.charAt(i))) {
                i++;
                continue;
            }
            if (!alphaNumeric(s.charAt(j))) {
                j--;
                continue;
            }
            if ((s.charAt(i) & '_') != (s.charAt(j) & '_')) return false;
            i++;
            j--;
        }
        return true;
    }

    static boolean alphaNumeric(char c) {
        if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9'))
            return true;
        return false;
    }
}
