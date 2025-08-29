package Lab_10_Dec_AbstractClass;

abstract class food
{
	double proteins;
	double fats;
	double carbs;
	//double tastyScore;
	
	public food(double proteins, double fats, double carbs) 
	{
		this.proteins=proteins;
		this.fats=fats;
		this.carbs=carbs;
	//	this.tastyScore=tastyScore;
	}

	public abstract void getMacroNutrients();

}

class egg extends food
{
	int tastyScore=7;
	String type = "non-veg";
	public egg(double proteins,double fats,double carbs)
	{
		super(proteins,fats,carbs);
		
		
	}
	public int getTastyScore() {
		return this.tastyScore;
	}

	public String getType() {
		return this.type;
	}

	@Override
	public void getMacroNutrients() 
	{
		System.out.println("An egg has "+this.proteins+" gms of protein, "+this.fats+" gms of fats and "+this.carbs+" gms of carbohydrates.");
		
	}
	
}
class Bread extends food
{
	int tastyScore = 8;
	String type = "vegetarian";
	public Bread(double proteins, double fats, double carbs)
	{
		super(proteins, fats, carbs);
		
	}
	 
	public int getTastyScore() {
		return this.tastyScore;
	}

	public String getType() {
		return this.type;
	}

	@Override
	public void getMacroNutrients() 
	{
	
		System.out.println("A slice of bread has "+this.proteins+" gms of protein,"+this.fats+" gms of fats and "+this.carbs+" gms of carbohydraetes.");
	}
	
}

public class FoodDemo {

	public static void main(String[] args)
	{
	  egg e1 = new egg(8.5,250.66,230.77);
	  System.out.println("Egg is "+e1.getType());
	  e1.getMacroNutrients();
	  System.out.println("Taste : "+e1.getTastyScore());
	  
	  System.out.println("----------------------------------");
	  Bread b1 = new Bread (6.7,300.00,89);
	  System.out.println("Bread is "+b1.getType());
	  b1.getMacroNutrients();
	  System.out.println("Taste : "+b1.getTastyScore());

	}

}
