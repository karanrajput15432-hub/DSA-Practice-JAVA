class Solution {
    public int thirdMax(int[] nums) {

        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for(int ele : nums){
            if(ele > first) first = ele;
        }

        for(int ele : nums){
            if(ele < first && ele > second) second = ele;
        }

        for(int ele : nums){
            if(ele < second && ele > third) third = ele;
        }

        if(third == Long.MIN_VALUE){
            return (int) first;                    //typecasting long to int.
        }
        else{
            return (int) third;
        }
    }
}