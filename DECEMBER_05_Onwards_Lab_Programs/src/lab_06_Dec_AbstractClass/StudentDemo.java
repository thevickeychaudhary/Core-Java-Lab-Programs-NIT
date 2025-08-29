package lab_06_Dec_AbstractClass;

abstract class Student
{
     protected String studentName;
     protected String studentClass;
     protected static int  totalNoOfStudents;
     
     public Student() {} ; // no argument constructor
     
     public Student(String studentName,String studentClass)
     {
    	 this.studentName=studentName;
    	 this.studentClass=studentClass;
    	 totalNoOfStudents++;
     }
     
     
     public abstract int getPercentage();   // abtract method
     
     public static int getTotalNoStudents()
     {
    	return totalNoOfStudents; 
     }

	@Override
	public String toString() {
		return "Student [studentName=" + studentName + ", studentClass=" + studentClass + "]";
	}
     
     
}

class ScienceStudent extends Student
{
	private int physicsMarks;
	private int chemistryMarks;
	private int mathMarks;
	
	
	public ScienceStudent(String studentName, String studentClass,int physicsMarks, int chemistryMarks, int mathMarks)
	{
		super(studentName, studentClass);
		this.physicsMarks = physicsMarks;
		this.chemistryMarks = chemistryMarks;
		this.mathMarks = mathMarks;
	}

	@Override
	public int getPercentage() 
	{
		
		return (physicsMarks+chemistryMarks+mathMarks)/3;
	}
	
	
}
class HistoryStudent extends Student
{
	private int historyMarks;
	private int cicicMarks;
	
	public HistoryStudent(String studentName, String studentClass,int historyMarks, int cicicMarks)
	{
		super(studentName, studentClass);
		this.historyMarks = historyMarks;
		this.cicicMarks = cicicMarks;
	}

	@Override
	public int getPercentage() {
		
		return (historyMarks+cicicMarks)/2;
	}

	

}
public class StudentDemo
{

	public static void main(String[] args)
	{
	  ScienceStudent[] s1 =  new ScienceStudent [4];
      s1[0] = new ScienceStudent("Navneet","12th",90,89,78);
      s1[1] = new ScienceStudent("Chaudhary","12th",60,39,78);
      s1[2] = new ScienceStudent("Vikram","12th",80,89,78);
      s1[3] = new ScienceStudent("Vicky","12th",50,79,78);
      System.out.println(s1);
      System.out.println("Science Student Percentage = "+s1.length);
      
      
      
      HistoryStudent s2= new HistoryStudent("Gaurav","10th",80,99);
      System.out.println(s2);
      System.out.println("History Student Percentage = "+s2.getPercentage());
      
      System.out.println("Total Student = "+Student.getTotalNoStudents());
      
	}

	

}
