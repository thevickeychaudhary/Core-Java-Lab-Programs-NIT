package Feb_20_Serailiaztion;

import java.sql.Date;
import java.util.Scanner;

public class Sudent 
{
    private Integer stuId;
    private String stuName;
    private Double stuFees;
    private Date dateOfAddmission;
	public Sudent(Integer stuId, String stuName, Double stuFees, Date dateOfAddmission) {
		super();
		this.stuId = stuId;
		this.stuName = stuName;
		this.stuFees = stuFees;
		this.dateOfAddmission = dateOfAddmission;
	}
	
	public static Sudent getStudentObject()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Student id :");
		Integer stuId = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Student Name :");
		String studName = sc.nextLine();
		
		System.out.println("Enter Student Fees :");
		Double stuFees = sc.nextDouble();
		
		System.out.println("Enter date of Admission ");
		String dateStr = sc.next();
        Date dateOfAdmission = java.sql.Date.valueOf(dateStr); 
        
        return new Sudent(stuId,studName,stuFees,dateOfAdmission);
        
        
		
	}

	@Override
	public String toString() {
		return "Sudent [stuId=" + stuId + ", stuName=" + stuName + ", stuFees=" + stuFees + ", dateOfAddmission="
				+ dateOfAddmission + "]";
	}
    
}
