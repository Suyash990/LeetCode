class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hs=new HashMap<>();
        for(String s:strs){
            char[] ch=s.toCharArray();
            Arrays.sort(ch);
            String st=new String(ch);
            if(!hs.containsKey(st)){
                List<String> l=new ArrayList<>();
                hs.put(st,l);
            }
            hs.get(st).add(s);

        }
        List<List<String>> ans = new ArrayList<>();
        for (List<String> group : hs.values()) {
            ans.add(group);
        }
        return ans;

    }
}