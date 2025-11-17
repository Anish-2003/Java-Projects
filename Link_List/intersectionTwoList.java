package cli.Link_List;

public class intersectionTwoList {

    public static Node Getintersection_node(Node head1,Node head2){

        Node tempA=head1;
        Node tempB=head2;

        int lengthA=0;
        while(tempA!=null){
            lengthA++;
            tempA=tempA.next;  
        }

        int lengthB=0;
        while(tempB!=null){
            lengthB++;
            tempB=tempB.next;   
        }
        tempA=head1;
        tempB=head2;
        if(lengthA>lengthB){
            int steps=lengthA-lengthB;
            for(int i=1;i<=steps;i++){
                tempA=tempA.next;
            }
        }
        else{
            int steps=lengthB-lengthA;
            for(int i=1;i<=steps;i++){
                tempB=tempB.next;
            }
        }
        while(tempA!=tempB){
            tempA=tempA.next;
            tempB=tempB.next;
        }
        return tempA;
    }

    void display(Node head1){
        while(head1!=null){
            System.out.println(head1.data + " ");
            head1=head1.next;
        }
    }
    public static class Node{
        int data;Node next;
        Node(int data){
            this.data=data;
        }
    }
           public static void main(String[] args) {
           Node head1=new Node(5);
           head1.next=new Node(9);
           head1.next.next=new Node(12);
           head1.next.next.next=new Node(23);
           
           Node head2 = new Node(1);
           head2.next=head1.next.next;
           Node intersectionPoint = Getintersection_node(head1, head2);
           if(intersectionPoint==null){
            System.out.println("no intersectionpoint\n");
           }
           else{
            System.out.println("INTERSECTION POINT IS:" + intersectionPoint.data);
           }
    }
    
}
