class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String,List<String>> mp = new HashMap<>();

        for(int i=0;i<strs.length;i++) {
         char[] ch=strs[i].toCharArray();
         Arrays.sort(ch);
         String sb=new String(ch);
         if(mp.containsKey(sb)){
            List<String> temp=mp.get(sb);
            temp.add(strs[i]);
             mp.put(sb,temp);
         }
         else {
            List<String> s=new ArrayList<>();
            s.add(strs[i]);
            mp.put(sb,s);
         }
        }


        List<List<String>> ans = new ArrayList<>();
        for(Map.Entry<String,List<String>> m:mp.entrySet()){
            List<String> temp=m.getValue();
            ans.add(temp);
        }
        return ans;
    }
}