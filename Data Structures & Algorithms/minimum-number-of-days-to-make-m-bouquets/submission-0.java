class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
      int low = 0;
      int high = 0;
      for(int n : bloomDay){
        low = Math.min(low,n);
        high = Math.max(high,n);
      }
      long need = 1L * m * k;
      if(need > bloomDay.length){
        return -1;
      }
      while(low <= high){
        int mid = low + (high-low)/2;
        if(possible(bloomDay,m,k,mid)){
            high = mid - 1;
        }
        else{
            low = mid + 1;
        }
      }
      return low;
    }
    public boolean possible(int[] bloomDay,int m,int k,int mid){
        int cnt = 0;
        int bouquets = 0;
        for(int d : bloomDay){
            if(d <= mid){
                cnt++;
            }
            else{
               bouquets += cnt / k;
               cnt = 0;
            }
        }
        bouquets += cnt/k;
        return bouquets >= m;
    }
}
