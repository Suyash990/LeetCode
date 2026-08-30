class Solution {
    public int minimumDeletions(int[] nums) {
        int l=0,r=0;
        int len=nums.length;
        if(len==1) return 1;
        for(int i=1;i<len;i++){
            if(nums[l]<nums[i]){
                l=i;
            }
            if(nums[r]>nums[i]){
                r=i;
            }
        }
        int left = Math.min(l, r);
        int right = Math.max(l, r);

        int front = right + 1;                 
        int back = len - left;                 
        int mix = (left + 1) + (len - right);  

        return Math.min(front, Math.min(back, mix));
    }
}