class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        if(nums.length == 0){
            return new int[]{};
        }

        Map<Integer, Integer> frequents = new HashMap();

        for(Integer i : nums){

            frequents.put(i, frequents.getOrDefault(i,0)+1);

        }

        return frequents.entrySet().stream()
            .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
            .limit(k)
            .mapToInt(Map.Entry::getKey)
            .toArray();
        
    }
}