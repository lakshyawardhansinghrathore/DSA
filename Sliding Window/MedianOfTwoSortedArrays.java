class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length, m = nums2.length;
        int i = 0, j = 0;
        int curr = -1, prev = -1;
        int total = (m + n);

        for(int count = 0; count <= total /2; count++){
            prev = curr;
            if (i < n && (j >= m || nums1[i] <= nums2[j])) {
                curr = nums1[i++];
            } else {
                curr = nums2[j++];
            }
        }

        if(total % 2 != 0){
            return curr;
        }else{
            return (prev + curr)/2.0;
        }
    }
}