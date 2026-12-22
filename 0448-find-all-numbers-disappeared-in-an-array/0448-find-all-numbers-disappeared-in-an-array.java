class Solution {
    public List<Integer> findDisappearedNumbers(int[] arr) {

        List<Integer> l=new ArrayList<>();

        for(int i=0;i<arr.length;i++){

            int index=Math.abs(arr[i])-1;

            if(arr[index]>0){
                arr[index]=-arr[index];
            }

        }

        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                l.add(i+1);
            }
        }

        return l;
    }
}