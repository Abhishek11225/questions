class MinStack {
    ArrayList<Integer>list;
    ArrayList<Integer>min;

    public MinStack() {
        list=new ArrayList<>();
        min=new ArrayList<>();
        
    }
    
    public void push(int value) {
        list.add(value);

        if(min.isEmpty()){
            min.add(value);
        }
        else{
            int minn=Math.min(value,min.get(min.size()-1));
            min.add(minn);
        }
        
    }
    
    public void pop() {
        list.remove(list.size()-1);
        min.remove(min.size()-1);
        
    }
    
    public int top() {
       return list.get(list.size()-1);
        
    }
    
    public int getMin() {
        return min.get(min.size()-1);
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */