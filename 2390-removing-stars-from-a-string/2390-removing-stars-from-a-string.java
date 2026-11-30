class Solution {
    public String removeStars(String s) {
      Deque<Character> de=new ArrayDeque<>();
      for(int i=0;i<s.length();i++){
        if(s.charAt(i)=='*'){
            de.removeLast();
        }
        else de.addLast(s.charAt(i));
      } 
      String ss="";
      for(char ch:de){
        ss+=de.removeFirst();
      } 
      return ss.toString();
    }
}