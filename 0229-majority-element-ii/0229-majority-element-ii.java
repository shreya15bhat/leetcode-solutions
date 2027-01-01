class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int element1=0;
        int element2=0;
        int count1=0;
        int count2=0;
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(element1==nums[i]){
                count1++;
            
            }
            else if(element2==nums[i]){
                count2++;
            }
           else if(count1==0){
                element1=nums[i];
                count1++;
           }
           else if(count2==0){
                element2=nums[i];
                count2++;
           }
           else{
            count1--;
            count2--;
           }
            
        }
        count1=0;
        count2=0;
        for(int j=0;j<nums.length;j++){
            if(element1==nums[j]){
                count1++;
            }
            if(element2==nums[j]){
                count2++;
            }
        }
        if(count1>nums.length/3){
            ans.add(element1);
        }
        if(count2>nums.length/3&& element1 != element2){
            ans.add(element2);
        }
        return ans;
    }
}