class Solution {
    public int digitFrequencyScore(int n) {
        HashMap<Integer,Integer> mp=new HashMap<>();
        while(n>0){
            int temp=n%10;
            n/=10;
            mp.put(temp,mp.getOrDefault(temp,0)+1);
        }
        int ans=0;
        for(int i:mp.keySet()){
            ans+=(i*mp.get(i));
        }
        return ans;
    }
}