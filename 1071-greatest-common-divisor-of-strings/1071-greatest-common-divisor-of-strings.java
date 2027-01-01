class Solution {
    public String gcdOfStrings(String str1, String str2) {
       
        int s1= str1.length();
        int s2= str2.length();
         int n= Math.min(s1,s2);
        StringBuilder sb = new StringBuilder("");
        if(str2.repeat(s1/s2).equals(str1)){
            return str2;
        }
        else {
                while(n>0){
                    sb.setLength(0);
                    for(int i=0;i<n;i++){
                        
                        sb.append(str2.charAt(i));
                        
                    }
                    if(sb.length()>0){
                    if(sb.toString().repeat(s1/sb.length()).equals(str1) && sb.toString().repeat(s2/sb.length()).equals(str2)){
                    return sb.toString();
                     }
                    }
                     n--;
                     
                }
        }

        return "";
       
    
    }
}