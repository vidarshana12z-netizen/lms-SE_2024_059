package src.lms.services;

import src.lms.model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

    public void lend(Libaryitem l,Member m){
        if(l.isBorrowed()){
            System.out.println(l.getTitle()+ " is a already loan.");
        }else{
            l.loan(m);
            m.incrementBorrowedItem();
            System.out.println(l.getTitle()+" loaned to "+m.getName());
        }
    }

    public void reserveIfPossible(Libaryitem item,Member m){
        if(item instanceof Reservable rItem){
            if(!rItem.isReserved()){
                rItem.reserve(m);
                System.out.println(item.getTitle() +" reserved for "+m.getName());

            }else{
                System.out.println(item.getTitle() +" already reserved.");
            }
        }else{
            System.out.println("Cannot be reserved");
        }
    }
    public void printMembersByActivity() {
        ArrayList<Member> sorted = new ArrayList<>(members);
        Collections.sort(sorted);
        System.out.println("--- Members ranked by activity ---");
        for (Member m : sorted) {
            System.out.println(m.getName() + " (" + m.getBorrowedCount() + " borrowed)");
        }
    }





}
