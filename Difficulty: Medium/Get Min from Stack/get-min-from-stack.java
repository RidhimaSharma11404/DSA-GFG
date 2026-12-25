import java.util.Stack;

class SpecialStack {
    private Stack<Integer> st;
    private Stack<Integer> minSt;

    public SpecialStack() {
        st = new Stack<>();
        minSt = new Stack<>();
    }

    public void push(int x) {
        st.push(x);
        if (minSt.isEmpty() || x <= minSt.peek()) {
            minSt.push(x);
        }
    }

    public void pop() {
        if (st.isEmpty()) {
            return;
        }
        int removed = st.pop();
        if (!minSt.isEmpty() && removed == minSt.peek()) {
            minSt.pop();
        }
    }

    public int peek() {
        if (st.isEmpty()) {
            return -1;
        }
        return st.peek();
    }

    public boolean isEmpty() {
        return st.isEmpty();
    }

    public int getMin() {
        if (minSt.isEmpty()) {
            return -1;
        }
        return minSt.peek();
    }
}