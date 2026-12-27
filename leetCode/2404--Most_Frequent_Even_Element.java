class Solution {
    public int mostFrequentEven(int[] nums) {
        
        Map <Integer, Integer> frequency= new HashMap<>();
        for(int v:nums){

            if(v%2==0){
                frequency.put(v, frequency.getOrDefault(v,0)+1);
            }
        }

            int smallestOne=-1;
            int prevCount=0;

            for(Map.Entry<Integer,Integer> entry: frequency.entrySet()){
                int val=entry.getKey();
                int count=entry.getValue();

                if(count>prevCount || (count ==prevCount && val<smallestOne)){
                    smallestOne=val;
                    prevCount=count;
                }
            }

        return smallestOne;       
    }
}