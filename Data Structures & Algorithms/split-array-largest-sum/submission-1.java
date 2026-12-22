class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0;
        int high = 0;
        for(int n : nums){
            low = Math.max(low,n);
            high += n;
        }
        while(low <= high){
            int mid = low + (high-low)/2;
            if(cntsplit(nums,mid) <= k){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return low;
    }
    public int cntsplit(int[] nums,int mid){
        int cnt = 1;
        int cap = 0;
        for(int n: nums){
            cap += n;
            if(cap > mid){
                cnt++;
                cap = n;
            }
        }
        return cnt;
    }
}