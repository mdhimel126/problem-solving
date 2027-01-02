class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int oneCount=0;
        int zeroCount=0;

        for(int val: students){
            if(val==0){
                zeroCount++;
            }else{
                oneCount++;
            }
        }

        for(int val: sandwiches){
            if(val==0 && zeroCount>0){
                zeroCount--;
            }else if(val==1 && oneCount>0){
                oneCount--;
            }else{
                return zeroCount+oneCount;
            }
        }
        return 0;
    }
}