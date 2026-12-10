class Solution {
    public boolean isPalindrome(String s) {

        char[] str = s.toCharArray();
        StringBuffer sb = new StringBuffer();
        for(Character c : str){
             if (Character.isLetterOrDigit(c) && c != ' ') {
                sb.append(Character.toLowerCase(c));;
            }
        }
        String orgStr = sb.toString();
        String revStr = sb.reverse().toString();

        return orgStr.equals(revStr);
        
    }
}
