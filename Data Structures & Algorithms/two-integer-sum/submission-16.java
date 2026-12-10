class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap();
        for(int i = 0; i<nums.length; i++){
            int dec = target - nums[i];
            if(map.containsKey(dec)){
                return new int[]{map.get(dec), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }
}
