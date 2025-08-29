package overriding2;

public class HospitalManagementSystem {

	public static void main(String[] args)
	{
		
		HospitalStaff hospital = new HospitalStaff ("Gaurav",25,"Compounder");
		hospital.work();
		
		hospital = new Doctor("Navneet ",25,"Doctor","Ortho");
		hospital.work();
		
		hospital = new Nurse ("Sonam",30,"Nurse",10);
		hospital.work();
		
		
		

	}

}
