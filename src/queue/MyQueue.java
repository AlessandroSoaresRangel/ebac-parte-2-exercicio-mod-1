package queue;


import java.util.Objects;

public class MyQueue {

    private Integer[] queue;
    private Integer capacity;
    private Integer head;
    private Integer tail;
    private Integer size;

    public MyQueue(Integer capacity) {
        this.capacity = capacity;
        this.head= 0;
        this.tail = -1;
        this.size = 0;
        this.queue = new Integer[capacity];
    }

    public Boolean isFull() {
        return Objects.equals(this.size, this.capacity);
    }

    public Boolean isEmpty() {
        return this.size == 0;
    }

    public void enqueue(Integer number) {

        if(this.isFull()) {
            throw new IllegalStateException("the queue is empty");
        }

        this.tail++;
        this.queue[tail] = number;
        this.size++;
    }

    public Integer dequeue() {
        if (this.isEmpty()) {
            throw new IllegalStateException("the queue is empty");
        }

        Integer removedElement = this.queue[this.head];
        this.queue[head] = 0;
        this.head++;
        this.size--;

        return removedElement;
    }

    public Integer front() {
        if (isEmpty()) {
            throw new IllegalStateException("the queue is empty");
        }

        return this.queue[this.head];
    }

    public Integer rear() {
        if (isEmpty()) {
            throw new IllegalStateException("the queue is empty");
        }

        return this.queue[tail];
    }

    public Integer getSize() {
        return this.size;
    }


}
