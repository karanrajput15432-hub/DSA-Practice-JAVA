class Solution {
    public int heightChecker(int[] heights) {
        
        int[] expected = heights.clone(); //make copy of array.

        Arrays.sort(expected);
        
        int count=0;

        for(int i=0;i<heights.length;i++){
            if(heights[i] != expected[i]) count++;
        }

        return count;   
    }
}