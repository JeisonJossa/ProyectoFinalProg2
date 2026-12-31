package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.dao.IArlDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Arl;

public class ArlDAO implements IArlDAO {

	public ArlDAO() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public Arl leerArl(Arl leerArl) {
		String hql = "SELECT s FROM Arl s WHERE s.id_Empleado = '" + leerArl.getId()  + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Arl e = (Arl) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return e;
		} catch (Exception c) {
			session.close();
			return null;
		}
	}

	@Override
	public boolean createArl(Arl ArlACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(ArlACrear);
		session.getTransaction().commit();
		return true;
	}
	
	@Override
	public List<Arl> listarArl() {
		String hql = "SELECT s FROM Arl s";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Arl> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}
	
	@Override
	public boolean updateArl(Arl ArlAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(ArlAModificar);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public boolean deleteArl(Arl ArlAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(ArlAEliminar);
		session.getTransaction().commit();
		return true;
	}

}
