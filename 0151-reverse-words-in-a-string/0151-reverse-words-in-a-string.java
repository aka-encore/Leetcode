class Solution {
    public String reverseWords(String s) {
        int max =s.length()-1;
        StringBuilder sb = new StringBuilder("");
        char[] w = new char[max+1];
        int top=-1;
        for(int i=max;i>=0;i--){
            if(s.charAt(i)== ' '){
                
                if(sb.length()>0 && top!=-1){
                   
                        sb.append(" ");
                    
                }
                for(int j=top;j>=0;j--){
                    sb.append(w[j]);
                }
                top=-1;

            }else{
                w[++top]=s.charAt(i);
                
            }
        }
        if(sb.length()>0 && top!=-1)
        {sb.append(" ");}
         for(int j=top;j>=0;j--){
                    sb.append(w[j]);
                }
        return sb.toString();
    }
}