package in.sp.main.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public record HibernateUtil() {
	 private static SessionFactory session;
	 
	 static {
		 try {
			 session=new Configuration().configure("/in/sp/main/config/hibernate.cfg.xml").buildSessionFactory();
		 }catch(Exception e) {
			 e.printStackTrace();			 
		 }
	 }
	 public  static SessionFactory getSessionFactory() {
		 return session;
	 }


}
