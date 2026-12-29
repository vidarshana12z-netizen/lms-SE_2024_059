package PACKAGE_NAME.lms.services;

import PACKAGE_NAME.lms.model.Book;
import PACKAGE_NAME.lms.model.Member;

import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();


    public void addBook(Book b){
        books.add(b);
    }

    public void addMember(Member m){
        members.add(m);
    }

    public void listBooks(){
        for(Book b: books){
            System.out.println(b.toString());
        }
    }


    public void listMembers(){
        for(Member m: members){
            System.out.println(m.toString());
        }
    }


}
