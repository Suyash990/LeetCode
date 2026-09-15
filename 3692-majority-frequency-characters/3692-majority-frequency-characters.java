class Solution {
    public String majorityFrequencyGroup(String s) {
        HashMap<Character,Integer> mp=new HashMap<>();
        for(char ch:s.toCharArray()){
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        }
        HashMap<Integer,String> map=new HashMap<>();
        for(char ch:mp.keySet()){
            map.put(mp.get(ch),map.getOrDefault(mp.get(ch),"")+ch);
        }
        String ans="";
        int max_freq=0,max_size=0;
        for(int i:map.keySet()){
            if(map.get(i).length()>max_size){
                max_freq=i;
                max_size=map.get(i).length();
                ans=map.get(i);
            }
            if(map.get(i).length()==max_size && max_freq<i){
                max_size=map.get(i).length();
                max_freq=i;
                ans=map.get(i);
            }
        }
        return ans;
    }
}