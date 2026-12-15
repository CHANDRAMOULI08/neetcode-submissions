
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        return map.keySet().stream()
                  .sorted((a, b) -> map.get(b) - map.get(a))
                  .limit(k)
                  .mapToInt(Integer::intValue)
                  .toArray();
    }
}
