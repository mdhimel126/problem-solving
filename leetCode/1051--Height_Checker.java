class Solution {
    public int heightChecker(int[] heights) {
        int [] sortedHeights=heights.clone();
        Arrays.sort(sortedHeights);

        int l=heights.length;
        int count=0;

        for(int i=0; i<l; i++){
            if(heights[i]!=sortedHeights[i]){
                count++;
            }
        }

        return count;

    }
}