class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five_count=0;
        int ten_count=0;
        int thenty_count=0;

        for(int val: bills){
            if(val==5){
                five_count++;
            }else if(val==10 && five_count>0){
                five_count--;
                ten_count++;
            }else if(ten_count>0 && five_count>0){
                 ten_count--;
                 five_count--;
            }else if(five_count>2){
                five_count=five_count-3;
            }else{
                return false;
            }
        }
        return true;
    }
}