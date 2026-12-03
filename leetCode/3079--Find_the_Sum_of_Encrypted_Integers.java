class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int sum=0;
        for(int i=0; i<nums.length; i++){
            int max=0;
            int val=nums[i];
            int count=0;

            while(val>0){
               int rem=val%10;
               if (rem>max){
                max=rem;
               }
               val=val/10;
               count++;
            }
            
            int totalMax=0;
            while(count!=0){
                totalMax=(totalMax*10)+max;
                count--;
            }
            sum+=totalMax;
        }
        return sum;
    }
}