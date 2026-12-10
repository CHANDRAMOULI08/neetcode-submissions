class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> results = new ArrayList();
        Map<String, List<String>> map = new HashMap<>();

        if(strs.length == 0){
            return results;
        }
        for(String str : strs){
            char[] arr = str.toCharArray();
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
