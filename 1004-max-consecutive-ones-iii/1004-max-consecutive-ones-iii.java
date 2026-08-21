class Solution {
    public int longestOnes(int[] nums, int k) {
      int st=0;
      int zero=0,ans=0;
      for(int end=0;end<nums.length;end++){
        if(nums[end]==0){
            zero++;
        }
        while(zero>k){
            if(nums[st]==0){
                zero--;
            }
            st++;
        }
        ans=Math.max(end-st+1,ans);
      }
      return ans;  
    }
}