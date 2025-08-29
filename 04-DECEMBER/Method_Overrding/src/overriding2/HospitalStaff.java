package overriding2;

 class HospitalStaff 
{
    private String name;
    private int age;
    private String role;
    
    public HospitalStaff (String name,int age,String role)
    {
    	this.name=name;
    	this.age=age;
    	this.role=role;
    }
    
    public void work()
    {
    	System.out.println(name+" is working "+"as a "+role);
    }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

}
