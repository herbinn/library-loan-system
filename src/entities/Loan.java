package entities;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Loan {
	private Date loanDate;
	private Reader reader;
	private Book bk;
	private List<Book> book = new ArrayList<>();
	private static SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss"); 
	
	public Loan() {
		
	}

	public Loan(Date loanDate, Reader reader) {
		
		this.loanDate = loanDate;
		this.reader = reader;
	}

	public Date getLoanDate() {
		return loanDate;
	}

	public void setLoanDate(Date loanDate) {
		this.loanDate = loanDate;
	}

	public Reader getReader() {
		return reader;
	}

	public void setReader(Reader reader) {
		this.reader = reader;
	}

	public List<Book> getBook() {
		return books;
	}
	public void addBooks(Book books) {
		book.add(books);
	}
	public void removeBooks(Book books) {
		book.remove(books);
	}
	public Double totalValue() {
		Double sum = 0.0;
		for(Book s : book) {
			sum += s.getPrice();
		}
		return sum;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(reader);
		sb.append("Status: " + reader.getStatus() + "\n");
		sb.append(bk);
		for (Book b: book) {
			sb.append("Title: " + b.getTitle() + "\n");
			sb.append("Autor: " + b.getAuthor() + "\n");
			sb.append(String.format("Price: %.2f", b.getPrice()) + "\n");
			sb.append("-----------------------------------------\n");
		}
		sb.append("Date regist: " + sdf1.format(loanDate) + "\n");
		sb.append(String.format("Total price: %.2f",totalValue()) );
		
		return sb.toString();
		
	}
	
	
}
