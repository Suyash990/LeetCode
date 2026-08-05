class Solution {
    public String sortVowels(String s) {
        List<Character> v=new ArrayList<>();
        for(char c:s.toCharArray()){
            if("AEIOUaeiou".indexOf(c)!=-1){
                v.add(c);
            }
        }
        Collections.sort(v);
        int Vind=0;
        StringBuilder str=new StringBuilder();
        for(char c:s.toCharArray()){
            if("AEIOUaeiou".indexOf(c) != -1){
                str.append(v.get(Vind++));
            }else{
                str.append(c);
            }
        }
        return str.toString();
    }
}