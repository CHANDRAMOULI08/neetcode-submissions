class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] nums3 = new int[nums1.length + nums2.length];
        int l = 0, r = 0, k = 0;

        // 1. Merge elements while both arrays still have items
        while (l < nums1.length && r < nums2.length) {
            if (nums1[l] <= nums2[r]) {
                nums3[k++] = nums1[l++];
            } else {
                nums3[k++] = nums2[r++];
            }
        }

        // 2. Copy any remaining elements after the main loop finishes
        while (l < nums1.length) {
            nums3[k++] = nums1[l++];
        }
        while (r < nums2.length) {
            nums3[k++] = nums2[r++];
        }

        // 3. Calculate the median for both even and odd total lengths
        int n = nums3.length;
        if (n % 2 == 1) {
            return nums3[n / 2];
        } else {
            return (nums3[n / 2 - 1] + nums3[n / 2]) / 2.0;
        }
    }
}
