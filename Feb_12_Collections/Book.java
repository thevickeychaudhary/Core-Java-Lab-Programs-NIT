package Feb_12_Collections;

public record Book( String name,String author ) implements Comparable<Book>
{

	@Override
	public int compareTo(Book p2) {
		
		return p2.name.compareTo(this.name);
	}
     
}
