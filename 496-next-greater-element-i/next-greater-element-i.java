class Solution {
    public int[] nextGreaterElement(int[] num1, int[] num2) {

        int n1 = num1.length;
        int n2 = num2.length;

        int ansofn2[] = new int[n2];
        int res[] = new int[n1];

        for (int i = 0; i < n2; i++) {
            ansofn2[i] = -1;
        }

        for (int i = 0; i < n2; i++) {
            for (int j = i + 1; j < n2; j++) {
                if (num2[j] > num2[i]) {
                    ansofn2[i] = num2[j];
                    break;
                }
            }
        }

        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                if (num1[i] == num2[j]) {
                    res[i] = ansofn2[j];
                    break;
                }
            }
        }

        return res;
    }
}