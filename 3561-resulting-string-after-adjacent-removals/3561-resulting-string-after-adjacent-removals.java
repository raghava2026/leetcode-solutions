class Solution {
    public String resultingString(String s) {

        Stack<Integer> st = new Stack<>();

        for (char ch : s.toCharArray()) {
            int nn = ch - 'a';

            if (!st.isEmpty() &&
                (Math.abs(st.peek() - nn) == 1 ||
                 Math.abs(st.peek() - nn) == 25)) {
                st.pop();
            }
            else {
                st.push(nn);
            }
        }

        StringBuilder sb = new StringBuilder();

        while (!st.isEmpty()) {
            sb.append((char)(st.pop() + 'a'));
        }

        return sb.reverse().toString();
    }
}