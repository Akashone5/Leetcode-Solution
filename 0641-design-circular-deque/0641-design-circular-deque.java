class MyCircularDeque {
    int arr[];
    int front;
    int size;
    int capacity;
    public MyCircularDeque(int k) {
        arr=new int[k];
        capacity=k;
        front=0;
        size=0;
    }
    public boolean insertFront(int value) {
       if(isFull()) return false;
       front=(front-1+capacity)%capacity;
       arr[front]=value;
       size++;
       return true; 
    }
    
    public boolean insertLast(int value) {
      if(isFull()) return false;
      int last=(front+size)%capacity;
      arr[last]=value;
      size++;
      return true;  
    }
    
    public boolean deleteFront() {
       if(isEmpty()) return false;
       front=(front+1)%capacity;
       size--;
       return true; 
    }
    
    public boolean deleteLast() {
     if(isEmpty()) return false;
     size--;
     return true;   
    }
    
    public int getFront() {
       if(isEmpty()) return -1;
       return arr[front]; 
    }
    
    public int getRear() {
       if(isEmpty()) return -1;
      int last=(front+size-1)%capacity;
      return arr[last];
    }
    
    public boolean isEmpty() {
        return size==0 ;
    }
    
    public boolean isFull() {
        return size==capacity;
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */