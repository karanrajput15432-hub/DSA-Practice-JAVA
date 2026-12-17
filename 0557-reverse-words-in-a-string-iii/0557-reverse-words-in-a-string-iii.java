class Solution {
    public String reverseWords(String s) {

        String[] str=s.split(" ");

        StringBuilder res=new StringBuilder();
        
        for(int i=0;i<str.length;i++){

            StringBuilder sb=new StringBuilder(str[i]);
            sb.reverse();

            res.append(sb);

            if(i != str.length-1){
                res.append(" ");
            }

        }

        return res.toString();
    }
}