class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        if(strs.length == 0){
            new ArrayList();
        }

        Map<String, List> map = new HashMap();

        for(String str : strs){
            char[] ch = str.toCharArray();
            Arrays.sort(ch);
            String newStr = new String(ch);

            map.putIfAbsent(newStr, new ArrayList());
            map.get(newStr).add(str);
        }
        return new ArrayList(map.values());
        
    }
}
