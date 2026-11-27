class Solution {
    public boolean hasDuplicate(int[] ns) {
        int n = ns.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j != i && ns[i] == ns[j]) {
                    return true;
                }
            }
        }
        return false;
    }
}