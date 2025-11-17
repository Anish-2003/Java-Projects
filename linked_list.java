package cli;

class linked_list {
    Node head;
   

    public class Node {
       int Node;
        Node next;

        public int data;

        Node(int data) {

            this.data = data;
            this.next = null;
        }    
    }

    public void addFirst (int data) {

        Node newNode = new Node(data);
        

        newNode.next = head;
        head = newNode;

    }

    public void addLast(int data) {
        Node newNode = new Node(data);

        if(head == null) {
             head = newNode ;
            return;
        }

        Node lastNode = head;
        while(lastNode.next != null) {
            lastNode = lastNode.next;
        }

        lastNode.next = newNode ;

    }
public void printList() {
    Node currNode = head;

    while(currNode != null) {
        System.out.print(currNode.data+ " -> ");
        currNode = currNode.next;
    }
    System.out.print("null");
}

public void deleteFirst() {
    if(head == null) {
        System.out.println("the list is empty");
   return;
     }

     head= this.head.next;
}

public void deleteLast() {
    if(head == null) {
        System.out.println("the list is empty");
        return;
    }
    if(head.next == null) {
        head=null;
        return;
    }
    Node currNode = head;
    Node lastNode = head.next;
    while(lastNode.next != null) {
        currNode = currNode.next;
        lastNode = lastNode.next;
    }
    currNode.next = null;
}




        public static void main(String[] args) {

        linked_list  list = new linked_list();
        list.addFirst(1);
        list.addLast(5);
        list.addLast(7);
        list.addLast(9);
        list.addLast(8);
        list.addLast(2);

        list.deleteLast();
        list.deleteFirst();
       
        list.printList();        
    }
    
}
