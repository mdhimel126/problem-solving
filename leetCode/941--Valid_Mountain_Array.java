class Solution {
    public boolean validMountainArray(int[] arr) {
        
        int l=arr.length;
        int flag=0;

        if(l<3 || arr[1]<=arr[0]){
            return false;
        }

        for(int i=1; i<l; i++){
            if(flag==0 && arr[i]<=arr[i-1]){
                flag=1;
                if(arr[i]==arr[i-1]){
                    return false;
                }

            }else if(flag ==1){
                if(arr[i]>=arr[i-1]){
                    return false;
                }
            }
        }
        if (flag==0){
            return false;
        }else{
            return true;
        }
    }
}