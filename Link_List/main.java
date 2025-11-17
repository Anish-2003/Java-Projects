package cli.Link_List;

 class Node{
    int data;Node next;
    Node(int data){
        this.data=data;
    }
}

class Break_List {

    Node head;
//given a list break into two list 1 is odd no list another is even no list;

   public void insert(int data){
    Node newnode = new Node(data);
    if(head==null){
        head=newnode;
    }
    else{
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;
    }
 }
    
 public void printList() {
    Node temp = head;
    while (temp != null) {
        System.out.print(temp.data + " ");
        temp = temp.next;
    }
    System.out.println();
}
    public  void splitlist(Break_List evenlist,Break_List oddlist){
        Node temp=head;
        while(temp!=null){
            if(temp.data%2==0){
                evenlist.insert(temp.data);
            }
            else{
                oddlist.insert(temp.data);
            }
            temp=temp.next;
        }

    }
}
    public class main {
    public static void main(String[] args) {
       
        Break_List a = new Break_List();
        a.insert(12);
        a.insert(5);
        a.insert(22);
        a.insert(11);
        a.insert(9);
        a.insert(2);

        Break_List evenlist = new Break_List();
        Break_List oddlist= new Break_List();

        a.splitlist(evenlist, oddlist);

        System.out.println("Original List:");
        a.printList();

        System.out.println("Odd List:");
        oddlist.printList();

        System.out.println("Even List:");
        evenlist.printList();
        
    }
    
}
