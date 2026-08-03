class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        int n = nums2.length;
        int[] res = new int[n];

        for(int i = n - 1; i>= 0; i--){
            while(!st.isEmpty() && st.peek() <= nums2[i]){
                st.pop();
            }

            if(st.isEmpty()){
                res[i] = -1;
            }else{
                res[i] = st.peek();
            }
            st.push(nums2[i]);
        }

        int[] val = new int[nums1.length];
        for(int i = 0; i < nums1.length; i++){
            for(int j = 0; j < n; j++){
                if(nums1[i] == nums2[j]){
                    val[i] = res[j];
                    break;
                }
            }
        }
        return val;
    }
}
