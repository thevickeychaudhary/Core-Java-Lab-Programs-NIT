package Feb_06_Collections;

public class EmployeeDirectoryMain 
{
     public static void main(String args[])
     {
    	 Directory directory = new Directory();
    	 
    	 directory.addEmployee(new Employee("Alice","Manager",60000.0));
    	 directory.addEmployee(new Employee("Bob","Developer",50000.0));
    	 
    	 directory.displayEmployees();
    	 
    	 directory.updateEmployee(1, "Bob", "Senior Manager", 80000.0);
    	 
    	 directory.displayEmployees();
    	 
    	 directory.deleteEmployee(1);
    	 directory.displayEmployees();
     }
}
