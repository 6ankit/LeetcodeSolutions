class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        char[] ch = s.toCharArray();
        
        int index = 0;
        for(int i=0;i<words.length;i++){
            char[] bh= words[i].toCharArray();
            if(index<ch.length && index+bh.length>ch.length){
                //System.out.println(index+bh.length);
                    return false;
                }
            for(int j=0;j<bh.length;j++){
                
                
   if(index<ch.length&&bh[j]!=ch[index]){
                    return false;}
                index+=1;
            }
        }

        return index>=ch.length ? true : false;
    }
}