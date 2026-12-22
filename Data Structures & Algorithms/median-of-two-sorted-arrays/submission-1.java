class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int lenA = nums1.length;
        int lenB = nums2.length;
        int l = 0;
        int r = lenA;
        while (l <= r) {
            int partA = (l + r) / 2;
            int partB = (lenA + lenB + 1) / 2 - partA;
            int maxLeftA = partA == 0 ? Integer.MIN_VALUE : nums1[partA - 1];
            int maxLeftB = partB == 0 ? Integer.MIN_VALUE : nums2[partB - 1];
            int minRightA = partA == lenA ? Integer.MAX_VALUE : nums1[partA];
            int minRightB = partB == lenB ? Integer.MAX_VALUE : nums2[partB];

            if (maxLeftA <= minRightB && maxLeftB <= minRightA) {
                if ((lenA + lenB) % 2 == 0) {
                    double d = (Math.max(maxLeftA, maxLeftB) + Math.min(minRightA, minRightB)) / 2.0;
                    return d;
                } else {
                    return Math.max(maxLeftA, maxLeftB) * 1.0;
                }
            } else if (maxLeftA > minRightB) {
                r = partA - 1;
            } else {
                l = partA + 1;
            }
        }

        return 0.0;
    }
}
