class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            // 1. Push opening brackets onto the stack
            if (current == '(' || current == '{' || current == '[') {
                stack.push(current);
            } else {
                // 2. If we see a closing bracket with nothing to match it, it's invalid
                if (stack.isEmpty()) {
                    return false;
                }

                // 3. Pop the top opening bracket and verify it matches the closing one
                char top = stack.pop();
                if ((current == ')' && top != '(') ||
                    (current == '}' && top != '{') ||
                    (current == ']' && top != '[')) {
                    return false;
                }
            }
        }

        // 4. Valid only if all opening brackets were closed
        return stack.isEmpty();
    }
}