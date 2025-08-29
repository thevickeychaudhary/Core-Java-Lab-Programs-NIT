package lab_05.Dec.Method.Overriding;

class Bird extends Animal
{
	boolean calFly;
  public Bird(String species,boolean canFly) 
  {
		super(species);
		this.calFly=canFly;
	
	}
    @Override
    public void makeSound() {
	
	 super.makeSound();
     }
   @Override
   public String toString() {
	
	return super.toString();
    }
  @Override
   public String reproduce() {
	
	//return super.reproduce();
	  System.out.println("Birds lay eggs as a means of reproduction");
	  Bird bird = new Bird("Unknown",true);
	  return bird.getSpecies();
    }
   public void buidNest()
   {
	   System.out.println("Bird building nest for their eggs.");
   }


}
