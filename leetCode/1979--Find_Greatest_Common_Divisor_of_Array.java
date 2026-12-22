class Solution {
    public int findGCD(int[] nums) {
         
         int small=nums[0];
         int large=nums[0];

        for(int val: nums){
            
            if(val<small){
                small=val;
            }

            if(val>large){
                large=val;
            }
        }

        if(small ==large){
            return small;
        } 

        int max=0;
        for(int i=1; i<=large/2; i++){    
            if(small%i==0 && large%i==0){
                if(i>max){
                   max=i;
                }
            }
        }
        return max;
    }
}