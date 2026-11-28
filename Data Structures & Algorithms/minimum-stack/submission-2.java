class MinStack {
    Stack<Integer> st;
    Stack<Integer> minSt;
    public MinStack() {
        st = new Stack<>();
        minSt = new Stack<>();
    }
    
    public void push(int val) {
        if(st.isEmpty()){
            st.push(val);
            minSt.push(val);
        }
        else{
            st.push(val);
            if(val <= minSt.peek()){
                minSt.push(val);
            }
        }
    }
    
    public void pop() {
        if(st.isEmpty()) return;

        int x = st.pop();
        if(!minSt.isEmpty() && x == minSt.peek()){
            minSt.pop();
        }
    }
    
    public int top() {
        if(st.isEmpty()) return -1;

        return st.peek();
    }
    
    public int getMin() {
        if(minSt.isEmpty()) return -1;

        return minSt.peek();
    }
}
