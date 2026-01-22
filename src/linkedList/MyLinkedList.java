package linkedList;


public class MyLinkedList {
   private Node head;

    public MyLinkedList() {
        this.head = null;

    }

    public Boolean isEmpty() {
        return this.head == null;
    }

    public void push(Node node) {
        if (this.isEmpty()) {
            this.head = node;
        }

        for (Node x = head; x != null; x=x.next) {
            if (x.next == null) {
                x.next = node;
            }
        }
    }

    public Node pop() {
        Node removedNode = null;
        for (Node x = head; x != null; x=x.next) {
            if (x.next == null) {
                removedNode = x;
                x = null;
                return removedNode;
            }
        }
        return null;

    }

    public void insert(Integer index, Node node) {
        Node temp = head;
        Node after = null;
        int i = 0;
        while (temp != null && index != i) {
            after = temp;
            temp = temp.next;

            i++;
        }

        if (after == null) {
            node.next = head;
            head = node;
        }
        else {
            node.next = after.next;
            after.next = node;
        }


    }

    public void printList() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.value);

            temp = temp.next;
        }
    }

    public void remove(int index) {
        Node temp = head;
        Node after = null;
        int i = 0;
        while(temp != null) {
            if (i == index) {
                if (after == null) {
                    head = temp.next;
                }else {
                    after.next = temp.next;
                }
            }
            after = temp;
            temp = temp.next;
            i++;
        }
    }

    public Integer size () {
        int i = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            i++;
        }
        return i;
    }

    public Node elementAt(int index) {
        Node temp = head;
        int i = 0;
        while (temp != null && i <= index) {
            if (i == index) {
                return temp;
            }
            temp = temp.next;
            i++;
        }
        return null;
    }


}
