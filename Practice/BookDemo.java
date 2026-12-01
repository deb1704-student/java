/* Declare package bookpack */
package bookpack;
/* Import built in packages as needed */
import java.util.Scanner;

class Book {
	private String title, author;
	private int pubYear;
	Book(String t, String a, int y) {title=t; author=a; pubYear=y;}
	void show() {System.out.println(title+"|"+author+"|"+pubYear);}
}

class BookDemo {
	public static void main(String...args) {
		int max = 2;
		Book[] books=new Book[2];
		books[0]=new Book("Java Fundamentals", "Schildt & Skrien", 2013);
		books[1]=new Book("Programming With Java: A Primer", "Balagurusamy", 2014);

		// Input book number (1..max)
		Scanner sc = new Scanner(System.in);
		while(true){
			System.out.println("\n1. Add new book"); System.out.println("2. Query book"); System.out.println("0. Quit"); System.out.print("Enter your choice: ");
			int choice = sc.nextInt();
			sc.nextLine(); // Consume the newline character
			
		}

		// Query loop and show when matched

	}
}

