class Solution {
    public int[] shuffle(int[] nums, int n) {
       int mid=nums.length/2;   
       int [] arr= new int [nums.length];
       int k=0;

       for(int i=0; i<n; i++){
         arr[k++]=nums[i];
         arr[k++]=nums[i+n];
       }
       return arr;
    }
}