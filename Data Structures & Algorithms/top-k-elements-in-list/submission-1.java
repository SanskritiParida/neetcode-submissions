class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
          int[] ans = new int[k];
        for(int n : nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        List<List<Integer>> bucket = new ArrayList<>();
        for(int i = 0; i <= nums.length; i++){
            bucket.add(new ArrayList<>());
        }
        for(int num : map.keySet()){
            int freq = map.get(num);
            bucket.get(freq).add(num);
        }
        int idx = 0;
        for(int i = nums.length; i >= 0; i--){
           for(int num : bucket.get(i)){
              ans[idx++] = num;
              if(idx == k){
                return ans;
              }
           }
        }
        return ans;
    }
}
