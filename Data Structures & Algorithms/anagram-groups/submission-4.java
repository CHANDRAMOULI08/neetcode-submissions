class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        // check if given input is empty
        if(strs.length == 0){
            return new ArrayList<>(map.values());
        }
        //loop through
        for(String str : strs){
            char[] arr = str.toCharArray();
            // sort the string to compare
            Arrays.sort(arr);
            String newStr = new String(arr);

            if(!map.containsKey(newStr)){
                map.put(newStr, new ArrayList<String>());
            }
            map.get(newStr).add(str);
        }
        return new ArrayList<>(map.values());
    }
}
