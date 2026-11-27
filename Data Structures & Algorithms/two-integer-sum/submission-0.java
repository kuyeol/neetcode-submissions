class Solution {
    public int[] twoSum(int[] f, int y) {
        int[] pair = new int[2];
        int n = f.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (y == f[i] + f[j]) {
                    pair[0] = i;
                    pair[1] = j;
                    return pair;
                }
            }
        }

        return pair;
    }
}
