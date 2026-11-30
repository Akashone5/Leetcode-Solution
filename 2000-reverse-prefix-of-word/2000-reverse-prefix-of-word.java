class Solution {
    public String reversePrefix(String word, char ch) {
        int idx=-1;
        String s="";
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)==ch){
               idx=i;
               break;
            }
        }
        int p=idx;
        String ss="";
            for(int i=idx;i>=0;i--){
                ss=ss+word.charAt(i);
                p--;
            }
        for(int i=idx+1;i<word.length();i++){
            ss+=word.charAt(i);
        }
        return ss;
    }
}