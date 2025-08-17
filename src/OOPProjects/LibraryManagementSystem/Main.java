package OOPProjects.LibraryManagementSystem;

import java.util.Scanner;

public class Main {
    static Scanner s;
    public static void main(String[] args) {
        System.out.println("!!!Welcome to LIBRARY MANAGEMENT SYSTEM!!!");
        System.out.println("1. Login\n2. New User");
        s = new Scanner(System.in);
        int n = s.nextInt();
        switch(n) {
            case 1: login();
            case 2: newUser();
            default:
                System.out.println("error!!!");
        }
    }

    private static void login(){
        System.out.println("Enter phone number: ");
        String phonenumber = s.next();
        System.out.println("Enter email: ");
        String email = s.next();
    }

    private static void newUser(){
        System.out.println("Enter your name: ");
        String name = s.next();
        System.out.println("Enter email: ");
        String email = s.next();
        System.out.println("Enter phoneNumber: ");
        String phonenumber = s.next();
        System.out.println("1. Admin\n2. Normal User");
        int n2 = s.nextInt();
        if(n2==1){
            User admin = new Admin(name, email, phonenumber);
        }else{
            User user = new User(name, email, phonenumber);
        }

    }
}
