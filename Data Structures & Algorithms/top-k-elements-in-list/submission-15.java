class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap();

        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

       return map.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue())) // Sort by frequency descending
                .limit(k)                                               // Keep top k entries
                .mapToInt(Map.Entry::getKey)                            // Extract the number (key) as primitive int
                .toArray();  
        
    }
}
