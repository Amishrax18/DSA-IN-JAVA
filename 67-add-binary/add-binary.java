
class Solution {
    public String addBinary(String a, String b) {
        // StringBuilder ans = new StringBuilder();

        // int i = a.length() - 1;
        // int j = b.length() - 1;
        // int carry = 0;

        // while (i >= 0 || j >= 0 || carry > 0) {
        //     int sum = carry;

        //     if (i >= 0) {
        //         sum += a.charAt(i) - '0';
        //         i--;
        //     }

        //     if (j >= 0) {
        //         sum += b.charAt(j) - '0';
        //         j--;
        //     }

        //     ans.append(sum % 2);
        //     carry = sum / 2;
        // }

        // return ans.reverse().toString();

        Deque<Character> st1 = new ArrayDeque<>();
        Deque<Character> st2 = new ArrayDeque<>();
        Deque<Integer> st3 = new ArrayDeque<>();

        for (char ch : a.toCharArray()) {
            st1.push(ch);
        }

        for (char ch : b.toCharArray()) {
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

            st3.push(sum % 2);
            carry = sum / 2;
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
