class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        List<Integer> list= new ArrayList<>();
        
        int l=nums.length;
        int [] count= new int [l+1];

        for(int val: nums){
            count[val]++;
        }

        for(int i=1; i<=l; i++){
            if(count[i]==0){
               list.add(i);
            }
        }
        return list;
    }
}