// class Solution {
//     public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
//         List<List<Integer>> list= new ArrayList<>();
//         List<Integer> subList1 = new ArrayList<>();
//         List<Integer> subList2= new ArrayList<>();
//         list.add(subList1);
//         list.add(subList2);

//         for(int val1:nums1){
//             int flag=0;
//             for(int val2: nums2){
//                 if(val1==val2){
//                     flag=1;
//                     break;
//                 }
//             }
//             if(flag==0 && !subList1.contains(val1)){
//                subList1.add(val1);
//             }
//         }

//         for(int val2:nums2){
//             int flag=0;
//             for(int val1: nums1){
//                 if(val2==val1){
//                     flag=1;
//                     break;
//                 }
//             }
//             if(flag==0 && !subList2.contains(val2)){
//                subList2.add(val2);
//             }
//         }
//         return list;
//     }
// }

class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> list= new ArrayList<>();
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2= new HashSet<>();

        List<Integer> l1= new ArrayList<>();
        List<Integer> l2= new ArrayList<>();

        for(int val1:nums1){
            set1.add(val1);
        }

        for(int val2: nums2){
            set2.add(val2);
        }

        for(int val1:set1){
            if(!set2.contains(val1)){
                l1.add(val1);
            }
        }

        for(int val2:set2){
            if(!set1.contains(val2)){
                l2.add(val2);
            }
        }

       list.add(l1);
       list.add(l2);
       
        return list;
    }
}