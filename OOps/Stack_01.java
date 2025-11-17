package cli.OOps;
import java.util.*;

public class Stack_01 {
    int top=-1,c=0;
    int a[]=new int[6];

    void push(int x){
        if(top==6){
            System.out.println("stack is full");
        }
        else{
            a[c]=x;
            c++;
            top++;
            System.out.println(x + "pushed into stack");
        }
    }

    int pop(){
        int p=-1;
        if(top==-1)
        p=-1;
        else{
            p=a[top];
            c--;
            top--;
        }
        return p;
    }

    void display(){
        int i;
        if(top==-1){
            System.out.println("stack is empty");
        }
        else{
            System.out.println("your stack is:");
            for(i=0;i<=top;i++)
            System.out.print(a[i] + " ,");
            System.out.println("\n Number of element = " + c);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         Stack_01 ob=new Stack_01();
         int n=1,p;
         System.out.println("\n press 1: to push \n press 2: to pop \n press 3: to display \n press 4: to exit\n");

         while(true){
            System.out.println("enter your choice(1/2/3/4):");
            n=sc.nextInt();

            switch(n)
            {

                case 1:
                System.out.println("enter the element to push:");
                n=sc.nextInt();
                ob.push(n);
                break;
            
                 
            case 2:
           p=ob.pop();
           if(p==-1)
           System.out.println("stack is empty");
           else
           System.out.println("popped item : " + p);
           break;

           case 3:
           ob.display();
           break;
           case 4:
           System.exit(0);
           default:
           System.out.println("enter proper option");
           
         }
        }         
    }
}


    
    


