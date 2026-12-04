class Solution {
    public int firstMatchingIndex(String s) {
        
        for(int i=0;i<s.length();i++){
            int index = s.length()-i-1;
            if(s.charAt(i)==s.charAt(index)){
                return i;
            }
        }
        return -1;
    }
}