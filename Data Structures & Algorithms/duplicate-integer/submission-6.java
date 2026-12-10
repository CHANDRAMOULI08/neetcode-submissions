class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> unique = new HashSet();
      //array loop
      for(int num : nums){
        boolean isUnique = unique.add(num);
        if(!isUnique){
            return true;
        }
      }
      return false;        
    }
}