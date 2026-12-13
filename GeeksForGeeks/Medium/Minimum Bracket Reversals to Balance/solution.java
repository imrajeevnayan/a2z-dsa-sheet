class Solution {
    public int countMinReversals(String s) {
        int n = s.length();

        // Odd length hai toh balance nhi hoga
        if (n % 2 != 0) return -1;
        
        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == '{')  st.push(ch);
            else {
                if (!st.isEmpty() && st.peek() == '{')  st.pop(); // balanced pair found
                else st.push(ch);
                
            }
        }

        int open = 0, close = 0;

        while (!st.isEmpty()) {
            if (st.pop() == '{')open++;
            else  close++;
        }

        return (open + 1) / 2 + (close + 1) / 2;
    }
}