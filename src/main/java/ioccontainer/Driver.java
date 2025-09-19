package ioccontainer;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class Driver {
	public static void main(String[] args) {
		//core-container
	Resource resource= new ClassPathResource("student.xml");
	BeanFactory factory=new XmlBeanFactory(resource);
	Student student= (Student) factory.getBean("mystudent");
	student.start();
	student.stop();
	}


}