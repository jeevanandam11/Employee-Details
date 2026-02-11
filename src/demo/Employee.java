package demo;

public class Employee {
	private int id;
	private String name;
	private String password;
	private int age;
	private int salary;
	private String city;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}

	
	public Employee(int id, String name, String password, int age, int salary, String city) {
		super();
		this.id = id;
		this.name = name;
		this.password = password;
		this.age = age;
		this.salary = salary;
		this.city = city;
	}
	public Employee( String name, String password, int age, int salary, String city) {
		super();
		
		this.name = name;
		this.password = password;
		this.age = age;
		this.salary = salary;
		this.city = city;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", password=" + password + ", age=" + age + ", salary="
				+ salary + ", city=" + city + "]";
	}
	
	

}
