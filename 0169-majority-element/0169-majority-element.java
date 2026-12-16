class Solution {
    public int majorityElement(int[] nums) {
        int element=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(count==0){
                element=nums[i];
            }
            if(element==nums[i]){
                count++;
            }
            else{
                count--;
            }
        }
        for(int j=0;j<nums.length;j++){
            if(element==nums[j])
                count++;
        }
        if(count>nums.length/2){
            return element;
        }
        return -1;
    }
}