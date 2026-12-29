class Solution {
    public int[] distributeCandies(int candies, int num_people) {
        
        int i=0;
        int[] ans = new int[num_people];
        int p = 1;
        while(candies>0){
            int x=0;
            if(p>candies){
                ans[i]+=candies;
                candies=0;
            }else{
                x=candies-p;
                // p+=1;
                candies=x;
                ans[i]+=p;
            }
            i+=1;
            if(i>=num_people){
                i=0;
            }
            p+=1;
        }
        return ans;
    }
}