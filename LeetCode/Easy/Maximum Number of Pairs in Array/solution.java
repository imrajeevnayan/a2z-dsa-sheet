class Solution {
    public int[] numberOfPairs(int[] nums) {
        int freq[]=new int[101];
        int pairs=0,left=0;
        for(int num: nums) freq[num]++;
        for(int f:freq){
            pairs+=f/2;
            left+=f%2;
        }
        return new int[]{pairs,left};
    }
}