package PACKAGE_NAME.lms.services;

import PACKAGE_NAME.lms.model.Book;
import PACKAGE_NAME.lms.model.DVD;
import PACKAGE_NAME.lms.model.Libaryitem;
import PACKAGE_NAME.lms.model.Member;

import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();
    ArrayList<DVD> dvds = new ArrayList<>();


    public void addItem(Libaryitem item) {
        if(item instanceof Book book){
            books.add(book);
        }else if(item instanceof DVD dvd){
            dvds.add(dvd);
        }
    }


    public void addMember(Member m){
        members.add(m);
    }

    public void listItem(){
        System.out.println("\t\t__BOOK__");

        for(Book b: books){
            System.out.println(b.toString());
        }
        System.out.println("\t\t__DVD__");
        for(DVD d:dvds){
            System.out.println(d.toString());
        }
    }

    public void streamIfPossible(Libaryitem i){
        if(i instanceof  DVD dvd){
           dvd.Streaming();
        }else{
            System.out.println(i.getTitle() + " cannot be streamed - it isn't a DVD.");
        }
    }


    public void listMembers(){
        System.out.println("\t\t__Members__");

        for(Member m: members){
            System.out.println(m.toString());
        }
    }


    public void printLateFeeAll(int days){
        System.out.println("\t\tLate FEEs");


        for(DVD d:dvds){
            System.out.println(d.getTitle()+": "+d.calculateLateFee(days));
        }
        for(Book b:books){
            System.out.println(b.getTitle()+": "+b.calculateLateFee(days));

        }
    }




}
