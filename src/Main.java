import linkedList.MyLinkedList;
import linkedList.Node;
import queue.MyQueue;
import stack.MyStack;


public class Main {
    public static void main(String[] args) {

        //Stack
        MyStack stack = new MyStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.pop();


        //Queue

        MyQueue queue = new MyQueue(10);

        queue.enqueue(20);
        queue.enqueue(10);
        queue.enqueue(30);


        //LinkedList

        MyLinkedList list = new MyLinkedList();

        Node node1 = new Node(1);
        Node node2 = new Node(2);

        list.insert(0, node1);
        list.insert(1, node2);
        list.insert(2, new Node(31));
        System.out.println(list.size());
        list.printList();

        Node element = list.elementAt(1);
        System.out.println(element.getValue());
    }
}