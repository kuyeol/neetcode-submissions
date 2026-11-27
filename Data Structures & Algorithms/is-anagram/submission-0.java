class Solution {
    public boolean isAnagram(String a, String b) {
        var charA = a.toCharArray();
        var charB = b.toCharArray();
    
        if (a.length() != b.length()) {
            return false;
        } else {
            Arrays.sort(charA);
            Arrays.sort(charB);
            for (int i = 0; i < a.length(); i++) {
                
                if (charA[i] != charB[i]) {
                    return false;
                }
            }
        }
        return true;
    }
}
