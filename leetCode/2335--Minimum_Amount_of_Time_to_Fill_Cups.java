class Solution {
    public int fillCups(int[] amount) {
        int count=0;
        int l=amount.length;

        while(amount[0]>0 || amount[1]>0 || amount[2]>0){
            
            for(int i=1; i<l; i++){
              int val=amount[i];
              int j=i-1;

                while(j>=0 && amount[j]>val){
                    amount[j+1]=amount[j];
                    j--;
                }
                amount[++j]=val;
            }

            if(amount[1]>0){
                amount[1]--;
                amount[2]--;
                count++;
            }else if(amount[2]>0){
                amount[2]--;
                count++;
            }
        }
          
        return count;
    }
}