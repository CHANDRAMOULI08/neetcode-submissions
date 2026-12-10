class Solution {
    public int lengthOfLongestSubstring(String s) {

        int left = 0;
        Set<Character> seen = new HashSet();
        int res = 0;

       for(int r =0 ; r<s.length(); r++){

        Character current = s.charAt(r);
        while(seen.contains(current)){
            seen.remove(s.charAt(left));
            left++;
        }

        seen.add(current);
        res = Math.max(res, r-left+1);

       }
        return res;
        
    }
}
