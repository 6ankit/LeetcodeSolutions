class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[100+1];
        for(Integer bulb : bulbs){
            if(arr[bulb]==0) arr[bulb]=1;
            else  arr[bulb]=0;
        }
        List<Integer> ans = new ArrayList<>();

        for(int i=0;i<arr.length;i++){
            if(arr[i]==1) ans.add(i);
        }
        return ans;
    }
}