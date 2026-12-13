class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int m = piles[0];
        for (int i = 1; i < n; i++) {
            m = Math.max(m, piles[i]);
        }

        int low = 1;
        int high = m;

        while (low < high) {
            int mid = low + (high - low) / 2;
            long hours = 0;

            for (int i = 0; i < n; i++) {
                hours += (piles[i] + mid - 1) / mid;
            }

            if (hours <= h) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}