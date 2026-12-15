class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        if(strs.length == 0){
            new ArrayList();
        }

        Map<String, ArrayList<String>> map = new HashMap();

        for(String str : strs){

            char[] strArr = str.toCharArray();
            Arrays.sort(strArr);
            String newAtring = new String(strArr);

            map.putIfAbsent(newAtring, new ArrayList());
            map.get(newAtring).add(str);

        }

        return new ArrayList(map.values());
        
    }
}
