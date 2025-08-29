package com.multiple;

class LibraryItem
{
	String title;
	
	public LibraryItem(String title)
	{
		this.title = title;
	}
	public void displayInfo()
	{
		System.out.println("The title of the library item : "+title);
	}
}

class Book extends LibraryItem
{
    String author;
	public Book(String title,String author) {
		super(title);
		this.author = author;
	}
	public void displayBookInfo()
	{
		displayInfo();
		System.out.println("The author name is : "+author);
	}
	
}

class Ebook extends Book
{
    String fileformat;
	public Ebook(String title, String author,String fileformat)
	{
		super(title, author);
		this.fileformat = fileformat;
	
	}
	public void displayEbookInfo()
	{
		displayBookInfo();
		System.out.println("The ebook format is : "+fileformat);
	}
	
}






public class LibraryDemo 
{

	public static void main(String[] args) {
     
		Ebook e1 = new Ebook("Think and Grow rich","James Clear","PDF");
		e1.displayEbookInfo();
 
	}

}
