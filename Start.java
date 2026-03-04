import java.lang.*;
import Entity.Book;
import EntityList.*;



import java.util.Scanner;

public class Start{
	public static void main(String []args){
		Scanner cin = new Scanner(System.in);
		Scanner cinLine = new Scanner(System.in);
		BookList bookList = new BookList(100);
		
		System.out.println("Welcome to Book Management Demo.");
		
		while(true){
			System.out.println("1. Insert a New Book.");
			System.out.println("2. Delete Book by ID.");
			System.out.println("3. Update Book Stock by ID.");
			System.out.println("4. Show All Books.");
			System.out.println("5. Show a Book By Id.");
			System.out.println("0. Exit.");
			
			System.out.print("Enter an Option: ");
			int option = cin.nextInt();
			
			if(option == 1){
				System.out.println("Data Entry for New Book");
				System.out.print("Enter Book Id: ");
				String id = cinLine.nextLine();
				System.out.print("Enter Book Name: ");
				String name = cinLine.nextLine();
				System.out.print("Enter Book Author Name: ");
				String author = cinLine.nextLine();
				System.out.print("Enter Book Type: ");
				String type = cinLine.nextLine();
				System.out.print("Enter Book Publisher: ");
				String publisher = cinLine.nextLine();
				
				System.out.print("Enter Book Copy: ");
				int copy = cin.nextInt();
				
				bookList.insert( new Book(id,name,author,type,copy) );
				
				bookList.getById(id).setBookPublisher(publisher);
				
			}
			else if(option == 2){
				System.out.print("Enter Book Id to Delete: ");
				String id = cinLine.nextLine();
				bookList.deleteById(id);
			}
			else if(option == 3){
				System.out.print("Enter Book Id to Update: ");
				String id = cinLine.nextLine();
				Book b = bookList.getById(id);
				if(b!=null){
					System.out.print("Enter New Stock: ");
					int amount = cin.nextInt();
					b.addBookCopy(amount);
					System.out.println("Book Stock Updated ");
					b.showBookInfo();
				}
			}
			else if(option == 4){
				bookList.showAll();
			}
			else if(option == 5){
				System.out.print("Enter Book Id to Search: ");
				String id = cinLine.nextLine();
				Book b = bookList.getById(id);
				if(b!=null){
					b.showBookInfo();
				}
			}
			else if(option == 0){
				break;
			}
			else{
				System.out.println("!! Please Enter a Valid Option.");
			}
			
		}
		
	}
}