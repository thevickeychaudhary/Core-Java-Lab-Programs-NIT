package lab_05.Dec.Method.Overriding;

class Mammal extends Animal
{

	boolean hasFur;
	public Mammal(String species,boolean hasFur)
	{
		super(species);
	    this.hasFur=hasFur;
	}
	
	@Override
	public void makeSound()
	{
		super.makeSound();
	}

	@Override
	public String toString() 
	{
		return super.toString();
	}  
    @Override
    public String reproduce()
    {
    	System.out.println("Mammals give birth to live young.");
    	
    	Mammal mammal = new Mammal("Unknown",true);
    	return mammal.getSpecies();
    }
    public void nurseYoung()
    {
    	System.out.println("mammsls bursing their young");
    }
    

}
