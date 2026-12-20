class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else if (ch == ')') {
                if (!handleClosing(st, '('))
                    return false;
            } else if (ch == '}') {
                if (!handleClosing(st, '{'))
                    return false;
            } else if (ch == ']') {
                if (!handleClosing(st, '['))
                    return false;
            }
        }

        return st.isEmpty();
    }

    public static boolean handleClosing(Stack<Character> st, char corresoch) {
        if (st.isEmpty()) {
            return false;
        } else if (st.peek() != corresoch) {
            return false;
        } else {
            st.pop();
            return true;
        }
    }
}