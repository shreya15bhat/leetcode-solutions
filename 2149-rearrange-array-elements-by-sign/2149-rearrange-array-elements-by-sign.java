class Solution {
    public int[] rearrangeArray(int[] nums) {
        int [] answer=new int[nums.length];
        int nextPos=0;
        int nextNeg=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                answer[nextNeg]=nums[i];
                nextNeg+=2;
            }
            else{
                answer[nextPos]=nums[i];
                nextPos+=2;
            }
        }
        return answer;
    }
}