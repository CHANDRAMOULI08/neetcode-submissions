class Solution {
    public int search(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap();
        for(int i = 0; i< nums.length; i++){
            map.put(i, nums[i]);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Integer key = entry.getKey();
            Integer value = entry.getValue();
            if(value == target){
                return key;
            }
        }
        

        return -1;
        
    }
}
