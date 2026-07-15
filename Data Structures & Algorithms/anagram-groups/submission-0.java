class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap <String,List<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] t=strs[i].toCharArray();
            Arrays.sort(t);
            String p=new String(t);
            if(map.containsKey(p)){
                map.get(p).add(strs[i]);
            }
            else{
                List<String> l=new ArrayList<>(); 
                l.add(strs[i]);
                map.put(p,l);
            }
        }return new ArrayList<>(map.values());
    }
}
