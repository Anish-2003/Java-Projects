package cli.OOps;

 class LL {
    Node head;
    private int size;

    LL() {
        this.size =0;
    }


    class Node {
        String data;
        Node next;

        Node (String data){
            this.data = data;
            this.next = null;
            size++;
        }
    }

    public void addFirst(String data) {

        Node newNode = new Node(data);

        if(head == null) {
            head = newNode;
            return;

        }

       newNode.next = head;
       head= newNode;

    }

    public void addLast(String data) {

        Node newNode = new Node(data);

        if(head == null) {
            head = newNode;
            return;
    }

    Node currNode = head;
    while(currNode.next != null) {
        currNode = currNode.next;
    }

    currNode.next = newNode;

    }

    public void printList() {

        if(head == null){
            System.out.println("list is empty");
            return;
        }
        Node currNode = head;
        while(currNode != null) {
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }

        System.out.println("NULL");
    }

    public void removefirst() {
        if(head == null){
            System.out.println("the list is empty");
            return;
        }
        size--;
        head = head.next;

    }

    public void removeLast() {
        if(head == null){
            System.out.println("the list is empty");
            return;
        }

        size--;

        if(head.next == null){
            head = null;
            return;
        }

        Node SecondLast = head;
        Node lastNode = head.next;
        while(lastNode.next != null) {
            lastNode = lastNode.next;
            SecondLast = SecondLast.next;      
          }

          SecondLast.next = null;

    }

    public int getsize(){
        return size;
    }


    public static void main(String[] args) {
        LL list = new LL();
        list.addFirst("this");
        list.addLast("is");
        list.addLast("a");
        list.addLast("list");
        list.printList();

        list.removefirst();
        list.printList();

       // list.removeLast();
        list.printList();

      System.out.println(list.getsize());
       
    }
    
}

