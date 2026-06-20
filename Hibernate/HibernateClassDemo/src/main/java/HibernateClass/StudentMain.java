package HibernateClass;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.*;


public class StudentMain {
	
	public static void main(String args[]){

        StudentInfo st=new StudentInfo();
        st.setRegno("s1");
        st.setName("Srihari S");
        st.setDept("CSE");
        st.setContact(1234567890);

        Configuration con = new Configuration();
        con.configure("HibernateClass/student.cfg.xml");
        SessionFactory sf=con.buildSessionFactory();
        Session ses=sf.openSession();
        Transaction t=ses.beginTransaction();

        ses.persist(st);

        t.commit();
        ses.close();
        sf.close();

        System.out.println("Success");
    }

}
