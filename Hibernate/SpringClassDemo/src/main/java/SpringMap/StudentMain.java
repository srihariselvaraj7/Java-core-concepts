package SpringMap;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class StudentMain {

	public static void main(String args[]) {
		
		Resource r=new ClassPathResource("SpringMap/configuration.xml");
		BeanFactory bf=new XmlBeanFactory(r);
		
		StudentDemo sd=(StudentDemo)bf.getBean("x1");
		Map<String,String>det=sd.getStudent_detail();
		Set<String>keys=det.keySet();
		
		Iterator<String>it=keys.iterator();
		while(it.hasNext()) {
			String key=it.next();
			String value=det.get(key);
			System.out.println(key+" : "+value);
		}
	}
}
