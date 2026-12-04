class Solution {
    public int[] numberGame(int[] nums) {
    
    Arrays.sort(nums);

    int [] arr=new int[nums.length];
    int k=0;

    for(int i=1;i<nums.length; i=i+2) {

        arr[k++]=nums[i];
        arr[k++]=nums[i-1];
    }

    return arr;
    }
}