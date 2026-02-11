package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;


public class Employee_Details {
	
	
	public  ArrayList<Employee> viewEmployee() throws Exception {
		
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee","root","ssajm5158");
			Statement st=con.createStatement( );
			ResultSet rs=st.executeQuery("select* from employee_details");
			ArrayList<Employee> list=new ArrayList<Employee>();
			
			while(rs.next()) {
                
				int id=rs.getInt("id");
				String name=rs.getString("name");
				String password=rs.getString("password");
				int age=rs.getInt("age");
				int salary=rs.getInt("salary");
				String city=rs.getString("city");
//				System.out.println( e.getId()+" ," +e.getName()+" ,"+e.getPassword()+" ,"+e.getAge()+" ,"+e.getSalary()+" ,"+e.getCity());
				Employee e=new Employee(id,name,password,age,salary,city);
				list.add(e);
		
			}
			return list;
	}
	public Employee createEmployee(Employee e ) throws Exception{

		
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee","root","ssajm5158");
			String query="insert into employee_details values(?,?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, e.getId());
			ps.setString(2, e.getName());
			ps.setString(3, e.getPassword());
			ps.setInt(4, e.getAge());
			ps.setInt(5, e.getSalary());
			ps.setString(6, e.getCity());
			
			int a=ps.executeUpdate();
			if(a>0) {
				System.out.println("Data inserted successfully");
			}else {
				System.out.println("no");
			}
		return null;
	}
	public Employee updateEmployee(int id,Employee e ) throws Exception{

		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee","root","ssajm5158");
		String query="update employee_details set name=?,password=?,age=?,salary=?,city=? where id=?";
		PreparedStatement ps=con.prepareStatement(query);
		
		ps.setString(1, e.getName());
		ps.setString(2, e.getPassword());
		ps.setInt(3, e.getAge());
		ps.setInt(4, e.getSalary());
		ps.setString(5, e.getCity());
		ps.setInt(6, id);
		
		int a=ps.executeUpdate();
		if(a>0) {
			System.out.println("Data updated successfully");
		}else {
			System.out.println("failed...!");
		}
	return null;
}
	
	public Employee deleteEmployee(int id) throws Exception{
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee","root","ssajm5158");
		String query="delete from employee_details where id=? ";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1, id);
		int b=ps.executeUpdate();
		if(b>0) {
			System.out.println("Data deleted successfully");
		}else {
			System.out.println("failed...!");
		}
		return null;
	}
	
	public static void main(String[] args)  throws Exception{
		Employee_Details ed=new Employee_Details();

		String option="insert";
        switch (option) {
     	case "insert": {
     		ed.createEmployee(new Employee(6,"kumar","kkk233",33,25000,"pondicherry"));
			break;
		}
        case "view": {
        	ArrayList<Employee> details=ed.viewEmployee();
    		for(Employee employeeDetails:details ) {
    			System.out.println(employeeDetails);
    		}
    		break;
		}
        case "update": {
			ed.updateEmployee(4,new Employee("ram","la333",32,27000,"chennai"));
			break;
		}
        case "delete": {
	        ed.deleteEmployee(6);
		   break;
        }
		default:
			throw new IllegalArgumentException("Unexpected value: " + option);
		}
	}
}
