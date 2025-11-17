package cli.OOps;

 class library {

  private int AvailableBooks;

  public library(int AvailableBooks){

    this.AvailableBooks=AvailableBooks;
}

public void addBook(int Books){

    AvailableBooks+=Books;
}

public void issueBook(int Books){

    if(AvailableBooks>=Books){

        AvailableBooks-=Books;
    }
    else{
        System.out.println("insufficent amount of book");
    }
}

public void returnBook(int Books){
    AvailableBooks+=Books;
}

public int getAvailableBooks(){
    return AvailableBooks;
}


 public static void main(String[] args) {

    library lb = new library(10);
    System.out.println("no of books available in library is:" + lb.getAvailableBooks());

    lb.addBook(5);
    System.out.println("after adding of books:" + lb.getAvailableBooks() );

    lb.issueBook(3);
    System.out.println("after issuue remaning book is:" + lb.getAvailableBooks());

    lb.returnBook(2);
    System.out.println("after returning books:" + lb.getAvailableBooks());

    System.out.println("no of books available in library is:" + lb.getAvailableBooks());

 }   
}
 
