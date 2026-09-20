class Solution {
    public int findPages(int[] arr, int k) {
        if(k > arr.length) return -1;
        long low = 0;
        long high = 0;
        
        for(int i = 0; i < arr.length; i++){
            high += arr[i];
            low = Math.max(arr[i], low);
        }
        
        long ans = -1;
        while(low <= high){
            long mid = low + (high - low) / 2;
            
            if(canAllocate(arr, k , mid)){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return(int) ans;
    }
    public boolean canAllocate(int[] arr, int k,long maxPages){
        int student = 1;
        int pages = 0;
        
        for(int book : arr){
            if(pages + book <= maxPages){
                pages += book;
            }else{
                student++;
                pages = book;
                
                if(student > k) return false;
            }
        }
        return true;
    }
}