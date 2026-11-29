class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] top = new int[k];
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.merge(nums[i], 1, Integer::sum);
        }

        List<Integer> topNKeys =
            map.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(k)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        int i = k - 1;
        for (int x : topNKeys) {
            top[i--] = x;
        }

        return top;
    }
}
