class Solution {
    public int minimumAverageDifference(int[] nums) {
        //  System.out.print(nums[0]+" ");
        long arr = nums[0];
        for(int i=1;i<nums.length;i++){
            arr=arr+nums[i];
            //  System.out.print(nums[i]+" ");
        }
        long minAverage = Integer.MAX_VALUE;
        long minIndex = Integer.MAX_VALUE;

        int i=0;
        long brr=0;
        while(i<nums.length){
            brr+=nums[i];
           long leftSide = brr/(i+1);
           long rightSide = arr-brr;
           long div=(nums.length-i-1);
           rightSide = div!=0 ? rightSide=rightSide/div : 0;
           long finalAns = Math.abs(leftSide-rightSide);
           if(finalAns<minAverage){
                minAverage=finalAns;
                minIndex=i;
           }
           else if(finalAns==minAverage){
                minIndex = Math.min(minIndex,i);
           }
           i+=1;
        }
        return (int) minIndex;
    }
}