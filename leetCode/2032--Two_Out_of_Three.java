class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        
        boolean [] count1=new boolean[101];
        boolean [] count2=new boolean[101];
        boolean [] count3=new boolean[101];

        for(int val:nums1){
            count1[val]=true;
        }

        for(int val:nums2){
            count2[val]=true;
        }

        for(int val:nums3){
            count3[val]=true;
        }
        
        List <Integer> list= new ArrayList<>();

        for(int i=0; i<101; i++){
            if(count1[i] && count2[i] || count1[i] && count3[i] || count2[i] && count3[i]){
                 list.add(i);
            }
        }
        return list;
    }
}