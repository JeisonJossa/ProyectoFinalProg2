package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Pension;

public class PensionDAO {

	public PensionDAO() {
		// TODO Auto-generated constructor stub
	}

	
	public Pension leerPension(Pension leerPension) {
		String hql = "SELECT s FROM Pension s WHERE s.id_Empleado = '" + leerPension.getId()  + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Pension e = (Pension) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return e;
		} catch (Exception c) {
			session.close();
			return null;
		}
	}

	
	public boolean createPension(Pension PensionACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(PensionACrear);
		session.getTransaction().commit();
		return true;
	}
	
	
	public List<Pension> listarPension() {
		String hql = "SELECT s FROM Pension s";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Pension> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}
	
	
	public boolean updatePension(Pension PensionAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(PensionAModificar);
		session.getTransaction().commit();
		return true;
	}

	
	public boolean deletePension(Pension PensionAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(PensionAEliminar);
		session.getTransaction().commit();
		return true;
	}

}
