package Inheritence_JAVA;

import java.util.*;


class LibraryItem {
    int itemID;
    String title;
    String author;

    LibraryItem(){
        System.out.println("Default constructor of the Parent class is called ");
    }

    LibraryItem(int itemID,String title,String  author){
        this.itemID = itemID;
        this.title = title;
        this.author = author;
    }

    void checkOut(){
        System.out.printf("Checkout from library \n");
    }

    void returnItem(){
        System.out.printf("Returning the book that I had taken whose author is %s\n",this.author);
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder("{Id of the book is :")
        .append(this.itemID)
        .append(" and author of the book is: ")
        .append(this.author)
        .append("}");

        return sb.toString();
    }

}

class Book extends LibraryItem{
    
    String ISBN ;

    // Book(int ISBN){
    //     this.ISBN = ISBN;
    // } 

     Book(int itemID, String title, String author, String ISBN) {
        super(itemID, title, author);
        this.ISBN = ISBN;
    }

    public String getISBN(){
    //    System.out.print("ISBN Number is :%d\n",this.ISBN);
    return this.ISBN;
    }

    @Override
    public String toString() {
        return super.toString() + " ISBN: " + this.ISBN;
    }
}

// class Magazine extends LibraryItem{
//     int issueNumber;

//     Magazine(int issueNumber){
//         this.issueNumebr = issueNumber;
//     }

//     public void getIssueNumber(){
//         System.out.printf("Issue Number of the book is:%d\n",this.issueNumber);
//     }
// }
