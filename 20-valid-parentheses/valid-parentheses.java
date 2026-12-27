import java.util.Stack;

class Solution {
    public boolean isValid(String s) {

        Stack<Character> st = new Stack<>();

        int n = s.length();

        for (int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            // Opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            }
            else {

                // No opening bracket available
                if (st.isEmpty()) {
                    return false;
                }

                // Check matching brackets
                if ((st.peek() == '(' && ch == ')') ||
                    (st.peek() == '{' && ch == '}') ||
                    (st.peek() == '[' && ch == ']')) {

                    st.pop();
                }
                else {
                    return false;
                }
            }
        }

        // Stack must be empty
        return st.isEmpty();
    }
}