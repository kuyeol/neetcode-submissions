class Solution {
    public List<List<String>> groupAnagrams(String[] str) {
        int n = str.length;
        HashMap<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String key = sortedString(str[i]);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str[i]);
        }
        return map.values().stream().toList();
    }

    static String sortedString(String s) {
        char[] c = s.toCharArray();
        Arrays.sort(c);
        return String.copyValueOf(c);
    }
}
