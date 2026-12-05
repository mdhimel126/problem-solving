class Solution {
    public int returnToBoundaryCount(int[] nums) {
        
        int boundary=0;
        int count=0;
        for(int val: nums){
            boundary+=val;
            if(boundary==0){
                count++;
            }
        }
        return count;
    }
}