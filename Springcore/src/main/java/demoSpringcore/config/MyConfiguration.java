/*package demoSpringcore.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "demoSpringcore.pojo")
public class MyConfiguration 
{

}*/

/*package demoSpringcore.config;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "demoSpringcore.pojo")
@PropertySource("classpath:application.properties")
public class MyConfiguration 
{

}*/

//Bean Example
/*package demoSpringcore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import demoSpringcore.pojo.Teacher;

@Configuration
@ComponentScan(basePackages = "demoSpringcore.pojo")
public class MyConfiguration 
{
	@Bean
	public Teacher getTeacher()
	{
		return new Teacher();
	}
}*/


//scope example
package demoSpringcore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import demoSpringcore.pojo.Teacher;

@Configuration
@ComponentScan(basePackages = "demoSpringcore.pojo")
public class MyConfiguration 
{
	@Scope("prototype")
	@Bean
	public Teacher getTeacher()
	{
		return new Teacher();
	}
}



