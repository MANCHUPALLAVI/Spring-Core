/*package demoSpringcore.pojo;
public class Car 
{
	Engine engine;

	public void drive() 
	{
		engine.start();
		System.out.println("Car is Running");
	}
	public Car(Engine engine) {
		super();
		System.out.println("Car created");
		System.out.println("engine initilized");
		this.engine = engine;
	}
}*/

//Field Injection
/*package demoSpringcore.pojo;
import org.springframework.stereotype.Component;

@Component
public class Car 
{
	public Car() 
	{
		System.out.println("Car created");
	}
	public void start() 
	{
		System.out.println("Car started");
	}
}*/


/*package demoSpringcore.pojo;
import org.springframework.stereotype.Component;

@Component
public class Car implements Vehicle 
{
	public Car() 
	{
		System.out.println("Car created");
	}
	public void start() 
	{
		System.out.println("Car started");
	}
}*/

