package SpringClassDemo;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class BookStoreMain {

	public static void main(String[] args) {
		
		Resource r=new ClassPathResource("SpringClassDemo/configuration.xml");
		BeanFactory bf=new XmlBeanFactory(r);
		BookStore b=(BookStore)bf.getBean("s1");
		
		System.out.println(b.getBook_id());
		System.out.println(b.getBook_name());
		System.out.println(b.getAuthor());
		System.out.println(b.getYear());
	}
	
}
