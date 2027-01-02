class Solution {
    public void nextPermutation(int[] nums) {
         int index=-1;
        int n=nums.length;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                index=i;
                break;
            }
            
        }
        if(index==-1){
            reverseRange(nums,0,nums.length-1);
            return;
        }

        for(int i=n-1;i>index;i--){
            if(nums[index]<nums[i]){
                int temp=nums[index];
                nums[index]=nums[i];
                nums[i]=temp;
                break;
            }
        }
        reverseRange(nums,index+1,nums.length-1);
        
    }
    private void reverseRange(int[] nums, int left, int right) {
        while(left<right){
            int temporary = nums[left];
                nums[left] = nums[right];
                nums[right] = temporary;
    
                left++;
                right--;
        }
    }
    
}