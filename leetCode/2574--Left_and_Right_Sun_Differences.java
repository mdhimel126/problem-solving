class Solution {
    public int[] leftRightDifference(int[] nums) {
        
        int l=nums.length;

        int [] arr= new int [nums.length];
        int [] arr2=new int [nums.length];

        arr[0]=0;
        arr2[0]=0;

        int p=1;
        int q=l-2;

        while(p<l && q>-1){
            arr[p]=nums[p-1]+arr[p-1];
            arr2[q]=nums[q+1]+arr2[q+1];
            p++;
            q--;
        }

        for(int i=0; i<l; i++){
            nums[i]=Math.abs(arr[i]-arr2[i]);
        }
        return nums;
    }
}