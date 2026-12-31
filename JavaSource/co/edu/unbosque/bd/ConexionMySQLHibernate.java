package co.edu.unbosque.bd;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ConexionMySQLHibernate {

	private static final SessionFactory sf = buildSessionFactory();
			
	
	private static SessionFactory buildSessionFactory(){
		return new Configuration().configure().buildSessionFactory();
	}
	
	/**
	 * @return the sf
	 */
	public static SessionFactory getSf() {
		return sf;
	}


}
