class Solution {
    public int minEatingSpeed(int[] piles, int h) {
       int low = 1;
       int high = 0;
       for(int p : piles){
        high = Math.max(p,high);
       }
       while(low <= high){
        int mid = low + (high-low)/2;
        if(possible(piles,h,mid)){
            high = mid -1;
        }
        else{
            low = mid + 1;
        }
       }
       return low;
    }
    public boolean possible(int[] piles,int h,int mid){
        long hr = 0;
        for(int p : piles){
            hr += ((long)p + mid - 1)/mid;
        }
        return hr <= h;
    }
}
