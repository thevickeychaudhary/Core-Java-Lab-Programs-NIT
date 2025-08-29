package lab_06_Dec_AbstractClass;

abstract class Book
{
	String title;
	
	public Book(String title) {
		super();
		this.title = title;
	}
	
	public abstract void setTitle(String title);
	public abstract String getTitle();
	

}
class MyBook extends Book
{

	public MyBook(String title) {
		super(title);
	}

	@Override
	public void setTitle(String title) 
	{
		this.title=title;
	}

	@Override
	public String getTitle()
	{
	
		return title;
	}
	
}

public class BookDemo 
{
     public static void main (String args[])
     {
    	 MyBook mb = new MyBook("A tale of two cities");
    	 System.out.println("The title of my book : "+mb.getTitle());
    	 
     }
}
