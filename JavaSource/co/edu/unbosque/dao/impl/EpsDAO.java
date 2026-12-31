package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Eps;

public class EpsDAO {

	public EpsDAO() {
		// TODO Auto-generated constructor stub
	}

	
	public Eps leerEps(Eps leerEps) {
		String hql = "SELECT s FROM Eps s WHERE s.id_Empleado = '" + leerEps.getId()  + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Eps e = (Eps) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return e;
		} catch (Exception c) {
			session.close();
			return null;
		}
	}

	
	public boolean createEps(Eps EpsACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(EpsACrear);
		session.getTransaction().commit();
		return true;
	}
	
	
	public List<Eps> listarEps() {
		String hql = "SELECT s FROM Eps s";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Eps> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}
	
	
	public boolean updateEps(Eps EpsAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(EpsAModificar);
		session.getTransaction().commit();
		return true;
	}

	
	public boolean deleteEps(Eps EpsAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(EpsAEliminar);
		session.getTransaction().commit();
		return true;
	}

}
