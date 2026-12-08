class Solution {
    public int minimumAverageDifference(int[] nums) {
        //  System.out.print(nums[0]+" ");
        long[] arr = new long[nums.length];
        arr[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            arr[i]=nums[i]+arr[i-1];
            //  System.out.print(nums[i]+" ");
        }
        long minAverage = Integer.MAX_VALUE;
        long minIndex = Integer.MAX_VALUE;

        int i=0;
        while(i<arr.length){
           long leftSide = arr[i]/(i+1);
           long rightSide = arr[arr.length-1]-arr[i];
           long div=(arr.length-i-1);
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