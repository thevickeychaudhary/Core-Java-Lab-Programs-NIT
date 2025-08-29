package com.single_inheritance;


class Student
{
    protected String name;
    protected int rollNumber;
    
    public Student(String name,int rollNumber)
    {
    	this.name = name;
    	this.rollNumber = rollNumber;
    }
   
    public void displayDetails()
    {
    	System.out.println("Student name is : "+name+"\nRoll number is : "+rollNumber);
    }
   
    public double calculatePercentage()
    {
    	
    	return 0;
    }
}
class ScienceStudent extends Student
{
	private int physicsMarks;
	private int chemistryMarks;
	private int mathMarks;
	
	public ScienceStudent(String name,int rollNumber,int physicsMarks,int chemistryMarks,int mathMarks )
	{
		super(name,rollNumber);
		this.physicsMarks = physicsMarks;
		this.chemistryMarks = chemistryMarks;
		this.mathMarks = mathMarks;
	}
	public void displayDetails()
	{	
		if(physicsMarks <=0 || chemistryMarks <= 0 || mathMarks<=0)
		{
			System.out.println(" Error Invalid Input");
		}
		else 
		{
		
			
		   super.displayDetails();
		   System.out.println("Physics Marks : "+physicsMarks+"\nChemistry Marks :"+chemistryMarks+"\nMath Marks : "+mathMarks);
		   super.calculatePercentage();
	
		}
	}
	
	@Override
	public double calculatePercentage()
	{

		return (physicsMarks+chemistryMarks+mathMarks)/3;
		
	}
	
}
class ArtStudent extends Student
{
	private int historyMarks;
	private int geographyMarks;
	private int englishMarks;
	
	public ArtStudent(String name,int rollNumber,int historyMarks,int geographyMarks,int englishMarks)
	{
		super(name,rollNumber);
		this.historyMarks = historyMarks;
		this.geographyMarks = geographyMarks;
		this.englishMarks = englishMarks;
	}
	
	 
	
	    public void displayDetails()
	    {
	    	if(historyMarks <=0 || geographyMarks <= 0 || englishMarks<=0)
			{
				System.out.println(" Error Invalid Input");
			}
			else 
			{
			   super.displayDetails();
			   System.out.println("historyMarks Marks : "+geographyMarks+"\nChemistry Marks :"+geographyMarks+"\nenglishMarks Marks : "+englishMarks);
			   super.calculatePercentage();
		
			}
	    }
	    
	    	 public double calculatePercenatge()
		      {
			   return (historyMarks+geographyMarks+englishMarks)/3;
		      }
	     
	    
	

}	

public class StudentDemo 
{
	public static void main(String[] args) 
	{

          ScienceStudent ss = new ScienceStudent("Vicky",14,89,78,90);
          System.out.println("Science Student Details ");
          ss.displayDetails();
          
          
          System.out.println("---------------------------");
          
          ArtStudent as = new ArtStudent("Kanha",17,85,80,90);
          System.out.println("Art Studednt Details");
          as.displayDetails();
         
	}

}
