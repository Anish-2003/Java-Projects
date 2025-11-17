package cli.Queue;

public class circuler_queue {

    public static class CqArr{
        int f=-1;
        int r=-1;
        int size=0;
        int[] arr = new int[10];

        public void add(int val) throws Exception {
            if(size==arr.length){
                throw new Exception ("queue is full");
            }
            else if(size==0){
                f=r=0;
                arr[0]=val;
            }
            else if(r<arr.length-1){
                arr[++r]=val;
            }
            else if(r==arr.length-1){
                r=0;
                arr[0]=val;
            }
            size++;
        }

        public int remove() throws Exception {
            if(size==0){
                throw new Exception("queue is empty");
            }
            else{
                int val=arr[f];
                if (f==arr.length-1) f=0;
                else f++;
                size--;
                return val;
            }
        }
        public int peek() throws Exception {
            if(size==0){
                throw new Exception("queue is empty");
            }
        else    return arr[f]; 
        }

        public void dispaly(){
            if(size==0){
                System.out.println("queue is empty");
                return;
            }
            else if(f<=r){
                for(int i=f;i<=r;i++){
                System.out.print(arr[i] + " ");
            }
            
        }
        else 
            for(int i=f;i<=arr.length;i++){
                System.out.print(arr[i] + " ");
            }
            for(int i=0;i<=r;i++){
                System.out.print(arr[i] + " ");
            }
        }
    }
    public static void main(String[] args) throws Exception {
        CqArr a = new CqArr();
        a.dispaly();
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        a.peek();
        a.dispaly();
       
        a.remove();
        a.dispaly();
       
        
        
    }
    
}
