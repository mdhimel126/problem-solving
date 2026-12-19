class Solution {
    public boolean isMonotonic(int[] nums) {
        
        int l=nums.length;
        int k=0;

        if(l>1){
            while(nums[k]==nums[k+1]){
               k++;
               if(k==l-1){
                return true;
               }
            } 
            if(nums[k+1]>nums[k]){
                for(int i=1; i<l; i++){
                    if(nums[i]<nums[i-1]){
                        return false;
                    }
                }

            }else{
                for(int i=1; i<l; i++){
                    if(nums[i]>nums[i-1]){
                        return false;
                    }
                }
            }
        }
        return true;
    }
}