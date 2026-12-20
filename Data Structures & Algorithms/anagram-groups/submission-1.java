class Solution {
    public List<List<String>> groupAnagrams(String[] s) {
        HashMap<String,List<String>> mp=new HashMap<>();
        for(int i=0;i<s.length;i++){
            char[] c=s[i].toCharArray();
            Arrays.sort(c);
            String s1=new String(c);
            if(!mp.containsKey(s1)){
                mp.put(s1,new ArrayList<>());
            }
            mp.get(s1).add(s[i]);
        }
        List<List<String>> ans=new ArrayList<>();
        for(List<String> x:mp.values()){
            ans.add(x);
        }
        return ans;

    }
}
