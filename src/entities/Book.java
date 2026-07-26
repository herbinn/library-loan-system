package entities;

public class Book {
	private String title;
	private String author;
	private Double price;
	
	public Book() {
		
	}

	public Book(String title, String autor, Double price) {
	
		this.title = title;
		this.author = author;
		this.price = price;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Books data: \n");
	return sb.toString();
	}

}
