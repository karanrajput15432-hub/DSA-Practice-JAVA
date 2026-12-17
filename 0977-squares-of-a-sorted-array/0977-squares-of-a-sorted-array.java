class Solution {
    public int[] sortedSquares(int[] nums) {

         for(int i=0;i<nums.length;i++){
            nums[i]=(int) Math.pow(nums[i],2);     // typecasting because Math.pow() return double data type  value.
        }

        Arrays.sort(nums);
        return nums;
    }
}