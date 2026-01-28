package models;

import java.util.Random;

public class Book {
    Random random = new Random();
    int book_id =random.nextInt();
    boolean available = true;
    String book_name= null;
    String author_name= null;
    Book(String book_name, String author_name){
        this.book_name= book_name;
        this.author_name= author_name;

    }


}
