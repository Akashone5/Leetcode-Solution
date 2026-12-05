class Solution {
    public String resultingString(String s) {
     Deque<Character> de=new ArrayDeque<>();
     for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(!de.isEmpty()){
            int d=Math.abs((ch-'a')-(de.peekLast()-'a'));
        if(d==1||d==25){
            de.pollLast();
            continue;
        }
        }
        de.addLast(ch);
        }
        StringBuilder sb=new StringBuilder();
        while(!de.isEmpty()){
            sb.append(de.pollFirst());
        }
        return sb.toString();

    }
}