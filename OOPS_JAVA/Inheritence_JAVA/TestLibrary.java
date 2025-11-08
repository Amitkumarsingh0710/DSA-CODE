package Inheritence_JAVA;

import java.util.*;
//import Inheritence_JAVA.LibraryItem;

public class TestLibrary {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the Item-id:");
        int id = inp.nextInt();
        inp.nextLine();
        System.out.println("Enter the Title of the book:");
        String title = inp.nextLine();
        System.out.println("Enter the Author of the book:");
        // inp.nextLine();
        String author = inp.nextLine();
        LibraryItem lb = new LibraryItem(id,title,author);
        //System.out.printf("Tilte of the book is: %s\n",lb.title);
        lb.checkOut();

        // System.out.println(lb);


        //CHILD CLASS OBJECT CREATION--->
        System.out.println("Enter the ISBN number of the book:");
        // inp.nextLine();
        String isbn = inp.next();
        Book bk  = new Book(id,title,author,isbn);
        System.out.printf("ISBN number of the book is:%s\n",bk.getISBN());
        System.out.println(bk);
     }
}
