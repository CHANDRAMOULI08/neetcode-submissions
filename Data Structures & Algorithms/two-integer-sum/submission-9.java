class Solution {
    public int[] twoSum(int[] nums, int target) {

        if(nums.length == 0){
            return new int[]{};
        }

        HashMap<Integer, Integer> results = new HashMap();

        for(int i = 0; i<nums.length; i++){
            int dec = target - nums[i];
            if(results.containsKey(dec)){
                return new int[] {results.get(dec), i};
            }
            results.put(nums[i], i);
        }
        return new int[]{};
    }
}
