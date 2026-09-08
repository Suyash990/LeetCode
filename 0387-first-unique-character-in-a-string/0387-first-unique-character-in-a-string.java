class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character,Integer> mp=new HashMap<>();
        int res=-1;
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(mp.get(ch)==1){
                return i;
            }
        }
        return -1;
    }
}