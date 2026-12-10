class Solution {
    public int[] twoSum(int[] numbers, int target) {

        Map<Integer, Integer> map = new HashMap();

        for(int i = 0; i < numbers.length ; i++){
            int sub = target - numbers[i];
            if(map.containsKey(sub)){
                return new int[]{map.get(sub), i+1};
            }
            map.put(numbers[i], i+1);
        }
        return new int[]{};
    }
}
