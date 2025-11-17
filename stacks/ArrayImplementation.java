package cli.stacks;

 

public class ArrayImplementation {

    public static class Stack{

        int arr[]=new int[5];
        int idx=0;

        void push(int x){
            if(isFull()){
                System.out.println("stack is full");
            }
            arr[idx]=x;
            idx++;
        }

        int peek(){
            if(idx==0) {
                System.out.println("stack is empty:");
                return -1;
            }
            return arr[idx-1];
        }

        void pop(){
            if(idx==0){
                System.out.println("statck is empty:");
            }
            int top=arr[idx-1];
            idx--;
            
        }

        int size(){
            return idx;
        }

        boolean isEmpty(){
            if(arr[idx]==0) return true;
            else return false;
        }

        boolean isFull(){
            if(idx==arr.length) return true;
            else return false;
        }

        void display(){
            for(int i=0;i<idx;i++){
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {

        Stack st = new Stack();
        st.push(2);
        st.push(5);
        st.push(10);
        st.push(12);
        st.push(19);
        st.display();
        st.pop();
        System.out.println(st.size());
        st.display();
        System.out.println(st.isFull());
        
        
        
    }
    
}
