class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder("");
        int p1=0,p2=0;
        
        int max= Math.max(word1.length(),word2.length());
        int i =0;
        while(i<max){
            if(p1<word1.length()){
                sb.append(word1.charAt(p1));
                p1++;
            }
            if(p2<word2.length()){
                sb.append(word2.charAt(p2));
                p2++;
            }
            i++;
        }
        return sb.toString();
    }
}