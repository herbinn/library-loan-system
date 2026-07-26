package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Book;
import entities.Loan;
import entities.Reader;
import entities.enums.Status;

public class Program {

	public static void main(String[] args) throws ParseException {
	Locale.setDefault(Locale.UK);
	Scanner sc = new Scanner(System.in);
	SimpleDateFormat  sdf = new SimpleDateFormat("dd/MM/yyyy");
	
	System.out.println("Enter the data: ");
	System.out.print("Name: ");
	String name = sc.nextLine();
	System.out.print("Email: ");
	String email = sc.nextLine();
	System.out.print("Birth date(DD/MM/YYYY): ");
	String birthDate = sc.nextLine();
	System.out.print("Status: ");
	String status = sc.nextLine();
	Reader reader = new Reader(name, email, sdf.parse(birthDate), Status.valueOf(status));
	Loan loan = new Loan(new Date(),reader);
    
	System.out.println("Enter to book data: ");
	System.out.print("How many books will you add?: ");
	int n = sc.nextInt();
	sc.nextLine();

	for(int i = 0;i < n ; i++) {
		System.out.print("Title: ");
		String title = sc.nextLine();
		System.out.print("Autor: ");
		String autor = sc.nextLine();
		System.out.print("Price: ");
		Double price = sc.nextDouble();
		sc.nextLine();
		Book book = new Book(title, autor, price);
		loan.addBooks(book);
	}
	
	System.out.println(loan);
	
	sc.close();
	}

}
