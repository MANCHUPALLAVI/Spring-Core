/*package demoSpringcore.pojo;
public class Person
{
	public Person() 
	{
		System.out.println("Person Created!!");	
	}	
	public String walk()
	{
		return "person is walking";
	}
}*/


/*package demoSpringcore.pojo;
import org.springframework.stereotype.Component;

@Component
public class Person
{
	public Person() 
	{
		System.out.println("Person Created!!");	
	}
}*/



//Field Injection
/*package demoSpringcore.pojo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Person
{
	public Person() 
	{
		super();
		System.out.println("Person Created!!");	
	}
	
	@Autowired
	private Car car;//Field Injection
	public void traveling() 
	{
		car.start();
	}	
}*/


//Constructor Injection
/*package demoSpringcore.pojo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Person
{
	public Person() 
	{
		super();
		System.out.println("Person Created!!");	
	}
	private Car car;
	public Car getCar() {
		return car;
	}
	
	@Autowired
	public void setCar(Car car) {
		System.out.println("Car initilized");
		this.car = car;
	}
	public void traveling() 
	{
		car.start();
	}	
}*/


/*package demoSpringcore.pojo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Person
{
	public Person() 
	{
		super();
		System.out.println("Person Created!!");	
	}
	
	@Autowired
	private Vehicle vehicle;
	/*public Car getCar() {
		return car;
	}
	
	//@Autowired
	public void setCar(Car car) {
		System.out.println("Car initilized");
		this.car = car;
	}
	public void drive() 
	{
		vehicle.start();
	}	
}*/



/*package demoSpringcore.pojo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Person
{
	public Person() 
	{
		super();
		System.out.println("Person Created!!");	
	}
	
	@Autowired
	@Qualifier(value = "car")
	private Vehicle vehicle;
	
	public void drive() 
	{
		vehicle.start();
	}	
}*/


/*package demoSpringcore.pojo;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Person
{
	private Vehicle vehicle;
	
	public Person(@Qualifier(value = "car")Vehicle vehicle) {
		super();
		this.vehicle = vehicle;
	}
	public void drive() 
	{
		vehicle.start();
	}	
}*/

