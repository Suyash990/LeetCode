class Solution {
    public int calculate(String s) {
        Stack<Integer> st = new Stack<>();
        int num = 0;
        char op = '+';
        s += '+';  // sentinel operator

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == ' ') continue;

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
                continue;
            }

            if (op == '+') st.push(num);
            else if (op == '-') st.push(-num);
            else if (op == '*') st.push(st.pop() * num);
            else if (op == '/') st.push(st.pop() / num);

            op = c;
            num = 0;
        }

        int res = 0;
        while (!st.isEmpty()) res += st.pop();
        return res;
    }
}
