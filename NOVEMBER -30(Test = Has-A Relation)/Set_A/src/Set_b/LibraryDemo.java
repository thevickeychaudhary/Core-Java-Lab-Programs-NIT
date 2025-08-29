package Set_b;

class Book
{
	String title;
	String author;
	
	public Book(String title,String author)
	{
		this.title=title;
		this.author=author;
	}
	public void displayDetails()
	{
		System.out.println("Book title is = "+title);
		System.out.println("Book author name is = "+author);
		
	}	
}
class Library
{
	String name;
	Book book;
	public Library(String name,Book book)
	{
	
	    this.name=name;
	    this.book=book;	
}
	public void displayLibraryDetails()
	{
		
		System.out.println("Library name is ="+name);
		book.displayDetails();
	}
	
	
	}
public class LibraryDemo
{
    public static void main (String []args)
    {
    	Book book = new Book("The Catcher in the Rye","J.D. Salinger");
    	
    	Library l1 = new Library("Central Library",book);
    	l1.displayLibraryDetails();
    	
    }
}
