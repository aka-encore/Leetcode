class Solution {
    public String reverseVowels(String s) {

        ArrayList<Character>  v = new ArrayList<>();

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='A' || s.charAt(i)=='E' || s.charAt(i)=='I' || s.charAt(i)=='O' || s.charAt(i)=='U' || s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u'){
                v.add(s.charAt(i));
            }
        }

        StringBuilder sb = new StringBuilder("");
        int p=v.size()-1;
        for(int i=0;i<s.length();i++){

            if(s.charAt(i)=='A' || s.charAt(i)=='E' || s.charAt(i)=='I' || s.charAt(i)=='O' || s.charAt(i)=='U' || s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u'){

                sb.append(v.get(p));
                p--;

            }else{
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }
}