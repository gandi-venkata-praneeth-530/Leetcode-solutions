class MyQueue {

    private Deque<Integer> main = new ArrayDeque<>();
    private Deque<Integer> helper = new ArrayDeque<>();
    public MyQueue() {
    }
    
    public void push(int x) {
        while(!main.isEmpty()){
            helper.push(main.pop());
        }
        main.push(x);
        while(!helper.isEmpty()){
            main.push(helper.pop());
        }
    }
    
    public int pop() {
        return main.pop();
    }
    
    public int peek() {
        return main.peek();
    }
    
    public boolean empty() {
        return main.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */