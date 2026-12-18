class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int cnt = 0;
        int maxcnt = 0;
        int x;
        for(int n : nums){
            set.add(n);
        }
       for(int num : set){
        if(!set.contains(num-1)){
            cnt = 1;
           x = num;
            while(set.contains(x+1)){
                cnt++;
                x++;
            }
            maxcnt = Math.max(maxcnt,cnt);
        }
       }
       return maxcnt;
    }
}
