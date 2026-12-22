class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0;
        int high = 0;
        for(int w : weights){
            low = Math.max(low,w);
            high += w;
        }
        while(low <= high){
            int mid = low + (high-low)/2;
            if(possible(weights,mid,days)){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return low;
    }
    public boolean possible(int[] weights,int mid,int days){
        int cap = 0;
        int d = 1;
        for(int w : weights){
            cap += w;
            if(cap > mid){
               d++;
               cap = w;
            }
        }
        return d <= days;
    }
}