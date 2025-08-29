package Set_C;

class Director
{
	String name;
	int birthYear;
	
	public Director(String name,int birthYear)
	{
		this.name=name;
		this.birthYear=birthYear;
	}
	public void displayDetails()
	{
		System.out.println("Director name is = "+name+"\nDOB is = "+birthYear);
	}
}
class Movie
{
	String title;
	String genre;
	int releaseYear;
	Director director;
	
	public Movie(String title,String genre,int releaseYear,Director director)
	{
		this.title=title;
		this.genre=genre;
		this.releaseYear=releaseYear;
		this.director=director;
	}
	public void displayDetials()
	{
		System.out.println("Movie title is = "+title+"\nMovie genre is = "+genre+"\nReaseYear is = "+releaseYear);
		director.displayDetails();
	}
}


public class DirectorManagementSystem
{

	public static void main(String[] args) 
	{
	     Director director = new Director("Sanjay Leela Bhansali",1988);
	     
	     Movie movie =  new Movie("Bahubali","Action",2018,director);
	     movie.displayDetials();
	}

}
