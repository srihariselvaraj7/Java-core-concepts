package SubclassDiscriminator;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class MovieSeriesMain {
	
	public static void main(String args[]) {
		
		Movie m=new Movie();
		m.setCrime_thriller("Psycho");
		m.setEntertainment("Pk");
		m.setId("M-6");
		
//		
		Series s=new Series();
		s.setId("M-5");
		s.setDocumentary("MS Dhoni");
		s.setHorror("Aranmanai");
		s.setRomance("VTV");
		
		MovieSeries ms=new MovieSeries();
		ms.setId("M-4");
		
		Configuration con=new Configuration();
		con.configure("SubclassDiscriminator/Movie.cfg.xml");
		
		SessionFactory sf=con.buildSessionFactory();
		Session ses=sf.openSession();
		Transaction t=ses.beginTransaction();
		
		//ses.persist(s);
		ses.persist(ms);
		ses.persist(m);
		
		t.commit();
		
		sf.close();
		ses.close();
		
		System.out.println("Success");
				
	}

}
