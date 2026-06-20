package SpringArrayList;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class QueAnsMain {
	
	public static void main(String args[]) {

	Resource r=new ClassPathResource("SpringArrayList/configuration.xml");
	BeanFactory bf=new XmlBeanFactory(r);
	QuestionAnswer qa=(QuestionAnswer)bf.getBean("a1");
	
	System.out.println(qa.getQid());
	System.out.println(qa.getQname());
	//System.out.println(qa.getAns());
	
	List<String> ans=qa.getAns();
	Iterator<String> it=ans.iterator();
	while(it.hasNext()) {
		System.out.println(it.next());
	}
	}
}
