
class Staff
{
	String name;
	int id;
	public Staff(String name,int id)
	{
       this.name=name;
	   this.id=id;
	}
	public void displayInfo()
	{
		System.out.println("Staff name = "+name);
		System.out.println("Staff id = "+id);
	}
}
class Faculty extends Staff
{
	String department;
	public Faculty(String name,int id,String department)
	{
		super(name,id);
		this.department=department;
	}
	public void teachSubject()
	{
		super.displayInfo();
		System.out.println("Faculty department name = "+department);
		
	}
}

class Professor extends Faculty
{
	String researchArea;
	public Professor(String name,int id,String department,String researchArea)
	{
		super(name,id,department);
		this.researchArea=researchArea;
	}
	public void conductResearch()
	{
		super.teachSubject();
		System.out.println("Research area of the professor = "+researchArea);
	}
}

public class UniversityStaffManagementSystem
{
	public static void main(String []args)
	{
		Professor p1 = new Professor("Sanjay Tiwari",121,"Computer Science","Machine Learning");
		p1.conductResearch();
	}
	
}