class Solution {
    int ans=0;
    public void count(int num,int n){
        while(num > 0){
            int tem=num%10;
            num/=10;
            if(tem==n){
                ans++;
            }
        }
    }
    public int countDigitOccurrences(int[] nums, int digit) {
        for(int i:nums){
            count(i,digit);
        }
        return ans;
    }

}