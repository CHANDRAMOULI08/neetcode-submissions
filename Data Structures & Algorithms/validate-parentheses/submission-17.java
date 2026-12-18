class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for(int i=0; i<s.length(); i++){

            char c = s.charAt(i);
            if(c == '(' || c == '{' || c == '['){
                stack.push(c);
            }else{
                if(stack.empty()){
                    return false;
                }
                char top = stack.pop();
                System.out.println(top);
                char newChar =  s.charAt(i);
                System.out.println(newChar);
                if((newChar == ')' && top != '(') 
                || (newChar == '{' && top != '}')
                || (newChar == ']' && top != '[')){
                    return false;
                }
            }
        }

        return stack.empty();
    }
}