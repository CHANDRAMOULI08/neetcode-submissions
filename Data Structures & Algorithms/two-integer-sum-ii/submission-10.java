class Solution {
    public int[] twoSum(int[] numbers, int target) {

        HashMap<Integer, Integer> map = new HashMap();

        for(int i =0; i<numbers.length; i++){
            int deci = target - numbers[i];
            if(map.containsKey(deci)){
                return new int[]{map.get(deci), i+1};
            }
            map.put(numbers[i], i+1);
        }

        return new int[]{};
        
    }
}
