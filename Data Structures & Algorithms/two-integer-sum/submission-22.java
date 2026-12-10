class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap();
        int index = 0;
        for(int num : nums){
            int val = target - nums[index];
            if(map.containsKey(val)){
                return new int[]{
                    map.get(val), index
                };
            }
            map.put(num, index);
            index ++;
        }


        return new int[]{};
    }
}
