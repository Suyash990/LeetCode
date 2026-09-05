class Solution {
    public int firstStableIndex(int[] nums, int k) {
      int len=nums.length,min=Integer.MAX_VALUE;
      int[] arr = new int[len];
      for(int i=len-1;i>=0;i--){
        min=Math.min(min,nums[i]);
        arr[i]=min;
      }
      int max=0;
      for(int i=0;i<len;i++){
        max=Math.max(max,nums[i]);
        int ans=max-arr[i];
        if(ans<=k){
            return i;
        }
      }
      return -1;
    }
}