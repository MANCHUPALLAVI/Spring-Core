/*package demoSpringcore.pojo;

public class Teacher 
{
	public Teacher() 
	{
		System.out.println("Teacher Created!!");	
	}	
	private int id;
	private String name;
	private int age;
	public int getId() {
		return id;
	}
	public void setId(int id)
	{
		System.out.println("id");
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name)
	{
		System.out.println(name+"name done");
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age)
	{
		System.out.println("age");
		this.age = age;
	}
	public void displaydetails()
	{
		System.out.println(id);
		System.out.println(name);
		System.out.println(age);
	}
}*/

/*package demoSpringcore.pojo;

public class Teacher 
{	
	int id;
	String name;
	int age;
	public Teacher(int id, String name, int age) 
	{
		super();
		System.out.println("value intialized");
		this.id = id;
		this.name = name;
		this.age = age;
	}
	public void displaydetails()
	{
		System.out.println(id);
		System.out.println(name);
		System.out.println(age);
	}
}
*/


//Bean Example
//assuming that is built-in class or interface
/*package demoSpringcore.pojo;
public class Teacher 
{	
	public Teacher()
	{
		System.out.println("Teacher created!!");
	}
}*/

//Scope Example
package demoSpringcore.pojo;
import org.springframework.context.annotation.Scope;

//@Scope("SingleTon")
@Scope("prototype")
public class Teacher 
{	
	public Teacher()
	{
		System.out.println("Teacher created!!");
	}
}

//Bean Life Cycle
/*package demoSpringcore.pojo;
public class Teacher 
{	
	public Teacher()
	{
		System.out.println("Teacher created!!");
	}
	private Subjects subject;
	public void teach()
	{
		subject.subname();
	}
	public void init()
	{
		System.out.println("init done!!");
	}
	public void destroy()
	{
		System.out.println("destroy done!!");
	}
	public Subjects getSubject() {
		return subject;
	}
	public void setSubject(Subjects subject) {
		System.out.println("Subject Initilization done!");
		this.subject = subject;
	}
}*/


