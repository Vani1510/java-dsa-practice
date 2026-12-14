class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int ans[] = new int[temperatures.length];

        for (int i = temperatures.length - 2; i >= 0; i--) {
            int j = i + 1;
            int count = 1;

            while (temperatures[j] <= temperatures[i]) {
                if (ans[j] == 0) {
                    count = 0;
                    break;
                }
                count += ans[j];
                j += ans[j];
            }

            ans[i] = count;
        }

        return ans;
    }
}