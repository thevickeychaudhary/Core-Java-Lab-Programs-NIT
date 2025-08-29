package lab_05.Dec.Method.Overriding;

class Animal 
{
     String species;
     public Animal(String species)
     {
        this.species=species;    	 
     }
	public String getSpecies() {
		return this.species;
	}
    public void makeSound()
    {
    	System.out.println("Generic animal sound");
    }
	@Override
	public String toString() {
		return "Animal [species=" + species + "]";
	}
	
     public String reproduce()
     {
    	 System.out.println(" Generic reproduction method for all animals ");
    	 Animal animal = new Animal("Unknown");
    	 return animal.getSpecies();
     }
}
