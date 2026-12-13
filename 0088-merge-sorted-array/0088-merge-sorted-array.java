
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // Copy all elements of nums2 into the trailing placeholder slots of nums1
        for (int i = 0; i < n; i++) {
            nums1[m + i] = nums2[i];
        }
        
        // Sort nums1 in place
        Arrays.sort(nums1);
    }
}
