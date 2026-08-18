class Solution {
    public int largestInteger(int[] nums, int k) {
        int l=nums.length;
        int[] arr=new int[51];
        for(int n:nums){
            arr[n]++;
        }
        
        if(k==l){
            int ans=0;
            for(int i=0;i<l;i++){
                ans=Math.max(nums[i],ans);
            }
            return ans;
        }
        if(k==1){
            for(int i=50;i>=0;i--){
                if(arr[i]==1){
                    return i;
                }
            }
        }

        int answer = -1;

        if (arr[nums[0]] == 1) {
            answer = Math.max(answer, nums[0]);
        }

        if (arr[nums[l - 1]] == 1) {
            answer = Math.max(answer, nums[l - 1]);
            }
        return answer;
    }
}