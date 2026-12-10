class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1; // No need for replaceAll(" ", "") since spaces are skipped too!

        while (left < right) {
            char c1 = s.charAt(left);
            char c2 = s.charAt(right);

            // 1. Skip non-alphanumeric character on the left
            if (!Character.isLetterOrDigit(c1)) {
                left++;
            } 
            // 2. Skip non-alphanumeric character on the right
            else if (!Character.isLetterOrDigit(c2)) {
                right--;
            } 
            // 3. Both are letters/digits: compare them
            else {
                if (Character.toLowerCase(c1) != Character.toLowerCase(c2)) {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }
}