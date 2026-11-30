class RecentCounter {
    Deque<Integer> de=new ArrayDeque<>();
    public RecentCounter() {
    }
    public int ping(int t) {
     de.addLast(t);
     while(!de.isEmpty()&&de.peekFirst()<t-3000){
        de.removeFirst();
     }   
     return de.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */