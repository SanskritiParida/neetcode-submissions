class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
      int cnt1 = 0;
      int cnt2 = 0;
      int num1 = -1;
      int num2 = -1;
      for(int n : nums){
        if(cnt1 == 0 && n != num2){
            num1 = n;
            cnt1++;
        }
        else if(n == num1){
            cnt1++;
        }
        else if(cnt2 == 0 && n != num1){
            num2 = n;
            cnt2++;
        }
        else if(n == num2){
            cnt2++;
        }
        else{
            cnt1--;
            cnt2--;
        }
      }
      int freq1 = 0;
      int freq2 = 0;
      for(int n : nums){
        if(n == num1){
            freq1++;
        }
        else if(n == num2){
               freq2++;
        }
      }
      if(freq1 > nums.length/3){
          ans.add(num1);
      }
      if(freq2 > nums.length/3){
        ans.add(num2);
      }
      return ans;
    }
}