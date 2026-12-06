class Solution {
    public int sumOfUnique(int[] nums) {
        int [] count=new int[101];
        int sum=0;

        for(int val: nums){
            count[val]++;
        }

        for(int i=0; i<nums.length; i++){
            if(count[nums[i]]==1){
                sum+=nums[i];
            }
        }
        return sum;
    }
}