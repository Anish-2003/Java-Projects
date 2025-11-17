package cli.akb.assignment;

import java.util.*;

 public class lexo {
    public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
      System.out.println("enter no of strings");
      int n = sc.nextInt();
      String words[] = new String[n];

      for(int i = 0; i < n; i++) {
         System.out.println("enter word");
         words[i] = sc.next();
      }

      String temp;
      for(int i = 0; i < n; i++) {
         for(int j = i+1; j < n; j++) {
            if (words[i].compareTo(words[j]) > 0) {
               temp=words[i];
               words[i]=words[j];
               words[j]=temp;
            }
         }
      }

      System.out.println("sorted words are:");

      for(int i = 0; i < n;i++) {
         System.out.println(words[i]);
      }

   }
}

    


