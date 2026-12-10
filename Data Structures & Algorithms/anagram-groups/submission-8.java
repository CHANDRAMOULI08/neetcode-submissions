class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        if(strs.length == 0){
            new ArrayList();
        }

        Map<String, List> map = new HashMap();

        for(String str : strs){
            char[] newStr = str.toCharArray();
            Arrays.sort(newStr);
            String newString = new String(newStr);
            map.putIfAbsent(newString, new ArrayList());
            map.get(newString).add(str);

        }

        return new ArrayList(map.values());
        
    }
}
