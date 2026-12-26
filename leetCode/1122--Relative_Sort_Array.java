class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        
        int [] count=new int [1001];
        int [] finalArr=new int [arr1.length];

        for(int val:arr1){
            count[val]++;
        }

        int l=arr2.length;
        int idx=0;

        for(int i=0; i<l ;i++){
            int curr=arr2[i];
            while(count[curr]!=0){
                finalArr[idx++]=curr;
                count[curr]--;
            }
        }

        for(int i=0; i<count.length; i++){
            while(count[i]!=0){
                finalArr[idx++]=i;
                count[i]--;
            }
        }
        return finalArr;
    }
}
