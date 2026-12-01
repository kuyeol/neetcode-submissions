class Solution {
    public static boolean isPalindrome(String s) {
        s.toLowerCase();
        char[] c = s.toCharArray();
        int n = c.length;
        int first = 0;
        int last = n - 1;
        while (first < last) {
            while (first < last && !isAlphabet(s ,first) ) {
                first++;
            }
            while (first < last && !isAlphabet(s ,last)) {
                last--;
            }
            if (toLowChar(s,first) != toLowChar(s,last)) {
                return false;
            }
            first++;
            last--;
        }

        return true;
    }


    public static char at(String s,int i){
        return s.charAt(i);
    }


    public static char toLowChar(String s,int i){
        return Character.toLowerCase(at(s,i));
    }

     public static boolean isAlphabet(String s, int i){
        return isAlphabet(at(s,i));
     }   

    public static boolean isAlphabet(char c) {
        boolean isUpper = c >= 'A' && c <= 'Z';
        boolean isLower = c >= 'a' && c <= 'z';
        boolean isNum = c >= '0' && c <= '9';
        return isUpper || isLower || isNum;
    }
}
