/*package demoSpringcore.pojo;
import org.springframework.stereotype.Component;

//@Component
public class Student 
{
	private Principle principle;
	public Student() 
	{
		System.out.println("Student Created!!");		
	}
	public void study()
	{
		System.out.println("student is studying");	
	}
	public Principle getPrinciple() {
		return principle;
	}
	public void setPrinciple(Principle principle) {
		this.principle = principle;
	}
}*/


//Field Injection
/*package demoSpringcore.pojo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student 
{
	@Value(value = "Pallavi")
	private String name;
	public Student() 
	{
		System.out.println("Student Created!!");		
	}
	public void study()
	{
		System.out.println("student is studying");	
	}
}*/


//Constructor Injection
/*package demoSpringcore.pojo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student 
{
	private String name;
	public void study()
	{
		System.out.println("student is studying");	
	}
	public Student(@Value(value = "Pallavi")String name) {
		super();
		System.out.println("Student Initilized");
		this.name = name;
	}
}*/

//Setter Injection
/*package demoSpringcore.pojo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student 
{
	private String name;
	public Student() 
	{
		System.out.println("Student Created!!");		
	}
	public void study()
	{
		System.out.println("student is studying");	
	}
	public String getName() {
		return name;
	}
	@Value(value = "Pallavi")
	public void setName(String name) {
		this.name = name;
	}
}*/



/*package demoSpringcore.pojo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student 
{
	@Value(value = "${appname}")
	private String app_name;
	
	@Value(value = "${appversion}")
	private String app_version;
	public Student() 
	{
		System.out.println("Student Created!!");		
	}
	public void appname()
	{
		System.out.println("application name"+app_name);	
		System.out.println("application version"+app_version);	
	}
}*/