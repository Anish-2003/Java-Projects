package cli.stacks;



public class LLImplementation {

    public static class Node{
        int data;Node next;
        Node(int data){
            this.data=data;
        }
    }

    public static class LLStack{
        Node head = null;
        int size=0;

        void push(int x){
            Node temp=new Node(x);
            temp.next=head;
            head=temp;
            size++;
        }

        void pop(){
            if(head==null){
                System.out.println("empty stack");
                
            }
            int  p = head.data;
            head=head.next;
            size--;
           
        }

        int size(){

            return size;
            
        }

        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data + " ");
                temp=temp.next;
            }
            System.out.println();
        }

        int peek(){
            if(head==null){
                System.out.println("empty stack");
                return -1;
            }
            return head.data;

        }
    }
    public static void main(String[] args) {

        LLStack st = new LLStack();
        st.push(2);
        st.push(5);
        st.push(10);
        st.push(12);
        st.push(19);
        st.display();
        st.pop();
        st.display();
        st.pop();
        st.display();
        System.out.println(st.size());
        st.display();
        
        
    }
    
}
