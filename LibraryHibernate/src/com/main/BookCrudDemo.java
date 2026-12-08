package com.main;

import com.dao.BookCrud;
import com.model.Book;

public class BookCrudDemo {
public static void main(String[] args) {
	 BookCrud crud = new BookCrud();
	 
//     Book book = new Book();
//    
//     book.setTitle("test Book");
//     book.setAuthor("test Author");
//     book.setPrice(300);
//     book.setCategory("fiction");
//     book.setBookCode("BKO-33");
//     crud.addBook(book);

     Book result = crud.readBook(10);
     if (result != null) {

         System.out.println("Title: " + result.getTitle());
         System.out.println("Author: " + result.getAuthor());
         System.out.println("Price: " + result.getPrice());
     }
//     crud.raisePrice(12, 10);
//     crud.deleteBook(11);
}
}
