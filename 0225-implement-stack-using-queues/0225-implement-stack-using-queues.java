class MyStack {

Deque<Integer>q1;
// Deque<Integer>q2;

    public MyStack() {
        // q2=new ArrayDeque<>();
q1=new ArrayDeque<>();
        
    }
    
    public void push(int x) {
        // inset into q2 copy form q1 then swap
        // q2.offer(x);

        // while(!q1.isEmpty()){
        //     q2.offer(q1.poll());
        // }
        // Deque<Integer>temp=q1;
        // q1=q2;
        // q2=temp;

        // using one queue

        q1.offer(x);

        int n=q1.size()-1;

        for(int i=1;i<=n;i++){
            int val=q1.poll();

            q1.offer(val);
        }

        
    }
    
    public int pop() {

        return q1.poll();
        
    }
    
    public int top() {

        return q1.peek();
        
    }
    
    public boolean empty() {

        return q1.isEmpty();
        
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */