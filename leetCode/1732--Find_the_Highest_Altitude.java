class Solution {
    public int largestAltitude(int[] gain) {
        int max=Integer.MIN_VALUE;
        int x=0;

        for(int val: gain){
           x+=val;
           if(x>max){
            max=x;
           }
        }
        if(max>0){
           return max;
        }
        return 0;
        
    }
}