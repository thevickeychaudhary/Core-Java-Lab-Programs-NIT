package set_a;

class Theater
{
	String theaterName;
	boolean is3DEnabled;
	public Theater(String theaterName, boolean is3dEnabled) 
	{
		super();
		this.theaterName = theaterName;
		this.is3DEnabled = is3dEnabled;
	}
	public void  getTheaterDetails()
	{
		System.out.println("Theate NAME : "+theaterName);
		System.out.println("is3DEnable is not  : "+is3DEnabled);
	}
}

class IMAXTheater extends Theater
{

	public IMAXTheater(String theaterName, boolean is3dEnabled) {
		super(theaterName, is3dEnabled);
		
	}

	@Override
	public void getTheaterDetails() {
		super.getTheaterDetails();
		return new IMAXTheater();
	}
	
	
}

public class TheaterDemo
{

}
