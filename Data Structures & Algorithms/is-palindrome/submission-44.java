class Solution {
    public boolean isPalindrome(String s) {

        char[] ch = s.toCharArray();

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i<ch.length; i++){
            if(Character.isLetterOrDigit(ch[i]) && ch[i] != ' '){
                sb.append(Character.toLowerCase(ch[i]));
            }
        }
        
        String oldString = sb.toString();
        String newString = sb.reverse().toString();

        System.out.println(oldString);
        System.out.println(newString);

        return oldString.equals(newString);
    }
}
