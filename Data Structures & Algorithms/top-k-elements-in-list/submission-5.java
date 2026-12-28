class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] topk = new int[k];
        for (int n: nums) {
            map.put(n, map.getOrDefault(n, 0)+1);
        }
        List<Map.Entry<Integer, Integer>> pair = new ArrayList<>(map.entrySet());
        pair.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));
        int i = 0;
        for (Map.Entry<Integer, Integer> entry: pair) {
            if (i == k) return topk;
            topk[i++] = entry.getKey();
        }
        return topk;
    }
}
