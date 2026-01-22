package stack;

public class MyStack {

    private Integer topPosition;
    private Integer[] stack;

    public MyStack() {
        topPosition = -1;
        stack = new Integer[10];
    }

    public Boolean isEmpty() {
        return topPosition == -1;
    }

    public Integer size() {
        if (this.isEmpty()) {
            return 0;
        }
        return topPosition + 1;
    }

    public void push (Integer number) {
        if (this.topPosition < this.stack.length) {
            this.stack[++topPosition] = number;
        }
    }

    public Integer pop() {
        if (this.isEmpty()) {
            return null;
        }
        return this.stack[--topPosition];
    }

    public Integer top () {
        if (this.isEmpty()) {
            return null;
        }
        return this.stack[topPosition];
    }
}
