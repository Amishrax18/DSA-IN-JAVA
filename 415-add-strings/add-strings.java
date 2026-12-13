
class Solution {
    public String addStrings(String num1, String num2) {
        Deque<Character> st1 = new ArrayDeque<>();
        Deque<Character> st2 = new ArrayDeque<>();
        Deque<Integer> st3 = new ArrayDeque<>();

        for (char ch : num1.toCharArray()) {
            st1.push(ch);
        }

        for (char ch : num2.toCharArray()) {
            st2.push(ch);
        }
        int carry = 0;

        while (!st1.isEmpty() || !st2.isEmpty()) {
            int sum = carry;

            if (!st1.isEmpty()) {
                sum += st1.pop() - '0';
            }

            if (!st2.isEmpty()) {
                sum += st2.pop() - '0';
            }

            st3.push(sum % 10);
            carry = sum / 10;
        }

        if (carry > 0) {
            st3.push(carry);
        }

        StringBuilder ans = new StringBuilder();

        while (!st3.isEmpty()) {
            ans.append(st3.pop());
        }

        return ans.toString();
    }
}