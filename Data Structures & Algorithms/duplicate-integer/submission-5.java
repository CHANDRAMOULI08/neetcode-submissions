class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> unique = new HashSet();
      //array loop
      for(int num : nums){
        if(!unique.add(num)){
            return true;
        }else {
            unique.add(num);
        }
      }
      return false;        
    }
}