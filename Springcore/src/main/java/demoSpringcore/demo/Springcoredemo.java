/*package demoSpringcore.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("config.xml");
		
		/*config.xml
		 <bean id = "teacher" class = "demoSpringcore.pojo.Teacher"></bean>
         <bean id = "person" class = "demoSpringcore.pojo.Person"></bean> 
	}
}*/


/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import demoSpringcore.pojo.Person;
import demoSpringcore.pojo.Teacher;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		//IOC container 1 teacher
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("config.xml");
		Teacher tch = (Teacher)applicationContext.getBean("teacher");
		tch.teach();
		
		//IOC container 2 person
		ApplicationContext applicationContext1 = new ClassPathXmlApplicationContext("myconfig.xml");
		Person per = (Person)applicationContext1.getBean("person");
		System.out.println(per.walk());	
		/*
		 //config.xml
		 <bean id = "teacher" class = "demoSpringcore.pojo.Teacher"></bean>
		 //myconfig.xml
         <bean id = "person" class = "demoSpringcore.pojo.Person"></bean>
		 
	}
}*/


/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import demoSpringcore.pojo.Teacher;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		//IOC container 1 teacher
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("config.xml");
		Teacher tch = (Teacher)applicationContext.getBean("teacher");
		System.out.println(tch);
		
		Teacher tch1 = (Teacher)applicationContext.getBean("teacher");
		System.out.println(tch1);
		
		/*config.xml
		 <bean id = "teacher" class = "demoSpringcore.pojo.Teacher" scope = "prototype"></bean>
            <bean id = "person" class = "demoSpringcore.pojo.Person"></bean>
            <bean id = "student" class = "demoSpringcore.pojo.Student"></bean>
            <bean id = "subject" class = "demoSpringcore.pojo.Subject"></bean>
    }
}*/


/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import demoSpringcore.pojo.Teacher;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		//IOC container 1 teacher
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("config.xml");
		Teacher tch = (Teacher)applicationContext.getBean("teacher");
		tch.displaydetails();
		
		/*config.xml
		  <bean id = "teacher" class = "demoSpringcore.pojo.Teacher">
            <property name="id" value = "101"></property>
            <property name="name" value = "pallavi"></property>
            <property name="age" value = "22"></property>
            </bean>
            <bean id = "person" class = "demoSpringcore.pojo.Person"></bean>
            <bean id = "student" class = "demoSpringcore.pojo.Student"></bean>
            <bean id = "subject" class = "demoSpringcore.pojo.Subject"></bean>
		 
	}
}*/

//Initializing values by using Constructor
/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import demoSpringcore.pojo.Teacher;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		//IOC container 1 teacher
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("config.xml");
		Teacher tch = (Teacher)applicationContext.getBean("teacher");
		tch.displaydetails();
		
		/*config.xmlm
		 <bean id = "teacher" class = "demoSpringcore.pojo.Teacher">
            <constructor-arg name="id" value = "101"></constructor-arg>
            <constructor-arg name="name" value = "pallavi"></constructor-arg>
            <constructor-arg name="age" value = "22"></constructor-arg>
            </bean>
            <bean id = "person" class = "demoSpringcore.pojo.Person"></bean>
            <bean id = "student" class = "demoSpringcore.pojo.Student"></bean>
            <bean id = "subject" class = "demoSpringcore.pojo.Subject"></bean>
		 
	}
}*/

/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import demoSpringcore.pojo.Car;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		//IOC container 1 teacher
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("config.xml");
		Car car= (Car)applicationContext.getBean("car");
		car.drive();
		
		/*config.xml
		 <bean id = "engine" class = "demoSpringcore.pojo.Engine"></bean>
             <bean id = "car" class = "demoSpringcore.pojo.Car">
             <constructor-arg name = "engine" ref = "engine"></constructor-arg>
             </bean>
		 
	}
}*/


//How to create object by using annotations
/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		//IOC container 1 teacher
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("config.xml");
		
		/*config.xml
		 <context:component-scan base-package="demoSpringcore.pojo"></context:component-scan>
		
	}
}*/



/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import demoSpringcore.config.MyConfiguration;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfiguration.class);
	}
}*/


//Field Injection
/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import demoSpringcore.config.MyConfiguration;
import demoSpringcore.pojo.Person;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfiguration.class);
		Person person = context.getBean(Person.class);
		person.traveling();	
	}
}*/

//setter Injection
/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import demoSpringcore.config.MyConfiguration;
import demoSpringcore.pojo.Person;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfiguration.class);
		Person person = context.getBean(Person.class);
		person.traveling();	
	}
}*/


/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import demoSpringcore.config.MyConfiguration;
import demoSpringcore.pojo.Person;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfiguration.class);
		Person person = context.getBean(Person.class);
		person.drive();	
	}
}*/


/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import demoSpringcore.config.MyConfiguration;
import demoSpringcore.pojo.Student;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfiguration.class);
		Student student = context.getBean(Student.class);
		student.appname();	
	}
}*/



//Bean Example
/*package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import demoSpringcore.config.MyConfiguration;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfiguration.class);
	
		//config.xml
		//<context:component-scan base-package="demoSpringcore.pojo"></context:component-scan>
	}
}*/



//scope Example
package demoSpringcore.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import demoSpringcore.config.MyConfiguration;
import demoSpringcore.pojo.Teacher;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(MyConfiguration.class);
		
		Teacher teacher = context.getBean(Teacher.class);
		System.out.println(teacher);
		
		Teacher teacher1 = context.getBean(Teacher.class);
		System.out.println(teacher1);
		//config.xml
		//<context:component-scan base-package="demoSpringcore.pojo"></context:component-scan>
	}
}


//Bean Life Cycle
/*package demoSpringcore.demo;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import demoSpringcore.pojo.Teacher;
public class Springcoredemo 
{
	public static void main(String[] args)
	{
		ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		
		Teacher teacher = (Teacher)context.getBean("teacher");
		teacher.teach();
		context.close();
		/*config.xml
		 <bean id = "subjects" class = "demoSpringcore.pojo.Subjects"></bean>
            <bean id = "teacher" class = "demoSpringcore.pojo.Teacher"
            init-method = "init"
            destroy-method = "destroy">
            <property name="subject" ref="subjects"></property>
            </bean>
		 
	}
}*/

