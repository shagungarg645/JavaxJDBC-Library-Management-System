package com.LibraryManagementSystem;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class LibraryManagementSystem {
	
	private static final Scanner scanner=new Scanner(System.in);
	private static final BookDAO bookDao=new BookDAO();
	
	private static void displayMenu() {
        System.out.println("\n┌────────────────────────────────────────────────┐");
        System.out.println("│              MAIN MENU                         │");
        System.out.println("├────────────────────────────────────────────────┤");
        System.out.println("│  1. Add New Book                               │");
        System.out.println("│  2. View All Books                             │");
        System.out.println("│  3. View Book by ID                            │");
        System.out.println("│  4. Search Books (by Title/Author)             │");
        System.out.println("│  5. Update Book                                │");
        System.out.println("│  6. Delete Book                                │");
        System.out.println("│  7. View Inventory Value                       │");
        System.out.println("│  8. Exit                                       │");
        System.out.println("└────────────────────────────────────────────────┘");
    }

	public static void main(String[] args) throws SQLException {
		System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║   LIBRARY MANAGEMENT SYSTEM - JDBC CRUD APP    ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        
        boolean running=true;
        
        while(running) {
        	displayMenu();
        	int choice=getIntInput("Enter your choice: ");
        	
        	switch(choice) {
        	case 1:
        		addNewBook();
        		break;
        	case 2:
        		viewAllBooks();
        		break;
        	case 3:
        		viewBookById();
        		break;
        	case 4:
        		searchBooks();
        		break;
        	case 5:
        		updateBooks();
        		break;
        	case 6:
        		deleteBook();
        		break;
        	case 7:
        		viewInventoryValue();
        		break;
        	case 8:
        		running=false;
        		System.out.println("Thankyou for using library management system.");
        		System.out.println("Exiting application");
        		break;
        	default:
        		System.out.println("Invalid choice! Select a number in (1-8) range.");
        	}
        	
        	if(running) {
        		System.out.println("\nPress enter to continue.");
        		scanner.nextLine();
        	}
        }
        scanner.close();
	}
	
	public static void addNewBook() throws SQLException {
		System.out.println("\n══════ ADD NEW BOOK ══════");
		
		String isbn=getStringInput("Enter isbn: ");
		String title=getStringInput("Enter title: ");
		String author=getStringInput("Enter author: ");
		String publisher=getStringInput("Enter publisher: ");
		int year_published=getIntInput("Enter year published: ");
		int quantity=getIntInput("Enter quantity: ");
		Double price=getDoubleInput("Enter price: $");
		
		Book b=new Book(isbn,title,author,publisher,year_published,quantity,price);
		
		if(bookDao.addBook(b)) {
			System.out.println("Book added successfully.");
		}else {
			System.out.println("Failed to add book.");
		}
		
	}
	
	public static void viewAllBooks() throws SQLException {
		System.out.println("\n══════ ALL BOOKS ══════");
		
		List<Book> books=bookDao.getAllBooks();
		
		if(books.isEmpty()) {
			System.out.println("No books found in library.");
		}
		else {
			System.out.println("Total books found: "+books.size());
			System.out.println("-".repeat(120));
			for(Book b:books) {				
				System.out.println(b);
			}
			System.out.println("-".repeat(120));
		}
		
	}
	
	private static void viewBookById() {
		System.out.println("\n══════ VIEW BOOK BY ID ══════");
		int id=getIntInput("Enter book id: ");
		Book b=bookDao.getBookById(id);
		if(b==null) {
			System.out.println("Book not found.");
		}
		else {
			System.out.println(b);
		}
	}
	
	private static void searchBooks() {
		 System.out.println("\n══════ SEARCH BOOKS ══════");
		 
		 String keyword=getStringInput("Enter search string: ");
		 List<Book> books=bookDao.searchBook(keyword);
		 if(!books.isEmpty()) {
			 System.out.println("Total books with key: "+keyword+" = "+books.size());
			 System.out.println("-".repeat(120));
			 for(Book b:books) {
				 System.out.println(b);
			 }
			 System.out.println("-".repeat(120));
		 }
		 else {
			 System.out.println("No book found having key: "+keyword);
		 }
	}
	
	public static void updateBooks() {
		System.out.println("\n══════ UPDATE BOOK ══════");
		
		int id = getIntInput("Enter Book ID to update: ");
        Book book = bookDao.getBookById(id);
        
        if(book==null) {
        	System.out.println("There is no book with id: "+id);
        }
        else {
        	System.out.println("\nCurrent details: ");
        	System.out.println(book);
        	System.out.println("Enter new details (press Enter to keep current value):");
        	
        	String isbn = getStringOptional("ISBN [" + book.getIsbn() + "]: ", book.getIsbn());
            String title = getStringOptional("Title [" + book.getTitle() + "]: ", book.getTitle());
            String author = getStringOptional("Author [" + book.getAuthor() + "]: ", book.getAuthor());
            String publisher = getStringOptional("Publisher [" + book.getPublisher() + "]: ", book.getPublisher());
            int year = getIntOptional("Year [" + book.getYearPublished() + "]: ", book.getYearPublished());
            int quantity = getIntOptional("Quantity [" + book.getQuantity() + "]: ", book.getQuantity());
            double price = getDoubleOptional("Price [" + book.getPrice() + "]: ", book.getPrice());
            
            book.setIsbn(isbn);
            book.setTitle(title);
            book.setAuthor(author);
            book.setPublisher(publisher);
            book.setYearPublished(year);
            book.setQuantity(quantity);
            book.setPrice(price);
            
            if (bookDao.updateBook(book)) {
                System.out.println("\n✓ Book updated successfully!");
            } else {
                System.out.println("\n✗ Failed to update book.");
            }
        }
	}
	
	public static void deleteBook() {
		System.out.println("\n══════ DELETE BOOK ══════");
		int id=getIntInput("Enter book id to delete: ");
		
		Book book=bookDao.getBookById(id);
		
		System.out.println("\nBook to delete:");
		System.out.println(book);
		
		String confirm=getStringInput("\nAre you sure (yes/no): ");
		
		if(confirm.equals("yes")) {
			if(bookDao.deleteBook(id)) {
				System.out.println("\nBook successfully deleted");
			}
			else {
				System.out.println("\nFailed to delete book.");
			}
		}
		else {
			System.out.println("\nDeletion cancelled...");
		}
	}
	
	private static void viewInventoryValue() throws SQLException {
		System.out.println("\n══════ INVENTORY VALUE ══════");
		Double d=bookDao.getTotalInventoryValue();
		int totalBooks=bookDao.getAllBooks().size();
		
		System.out.println("Total books in library: "+totalBooks);
		System.out.println("Total inventory value is: $"+d);
	}
	
	public static int getIntInput(String prompt) {
		while(true) {
			try {
				System.out.print(prompt);
				int value=Integer.parseInt(scanner.nextLine().trim());
				return value;
			} catch (NumberFormatException e) {
				System.out.println("Invalid number format");
			}
		}
	}
	
	public static String getStringInput(String prompt) {
		System.out.print(prompt);
		return scanner.nextLine().trim();
	}
	
	public static Double getDoubleInput(String prompt) {
		while(true) {
			try {
				System.out.print(prompt);
				double value=Double.parseDouble(scanner.nextLine().trim());
				return value;
			} catch (NumberFormatException e) {
				System.out.println("Invalid number format");
			}
		}
	}
	
	public static String getStringOptional(String prompt, String defaultValue) {
		System.out.print(prompt);
		String input=scanner.nextLine().trim();
		return input.isEmpty()?defaultValue:input;
	}
	
	public static int getIntOptional(String prompt, int defaultValue) {
		System.out.print(prompt);
		String input=scanner.nextLine().trim();
		if (input.isEmpty()) {
			return defaultValue;
		}
		else {
			while(true) {
				try {
					int value=Integer.parseInt(scanner.nextLine().trim());
					return value;
				} catch (NumberFormatException e) {
					System.out.println("Invalid number format");
				}
			}
		}
	}
	
	public static Double getDoubleOptional(String prompt, double defaultValue) {
		System.out.println(prompt);
		String input=scanner.nextLine().trim();
		if (input.isEmpty()) {
			return defaultValue;
		}
		else {
			while(true) {
				try {
					double value=Double.parseDouble(scanner.nextLine().trim());
					return value;
				} catch (NumberFormatException e) {
					System.out.println("Invalid number format");
				}
			}
		}
	}

}
