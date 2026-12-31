package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.dao.ITrabajoDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Estudio;
import co.edu.unbosque.model.Trabajo;

public class TrabajoDAO implements ITrabajoDAO {

	public TrabajoDAO() {
		// TODO Auto-generated constructor stub
	}

	/**@Override
	public Trabajo leerTrabajo(Trabajo leerTrabajo) {
		String hql = "SELECT s FROM Trabajo s WHERE s.id_Empleado = '" + leerTrabajo.getEmpleado().getId()  + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Trabajo t = (Trabajo) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return t;
		} catch (Exception c) {
			session.close();
			return null;
		}
	}**/

	@Override
	public boolean createTrabajo(Trabajo trabajoACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(trabajoACrear);
		session.getTransaction().commit();
		return true;
	}
	
	@Override
	public List<Trabajo> listarTrabajo(Empleado Empleado) {
		String hql = "SELECT s FROM Trabajo s WHERE s.Empleado = '" + Empleado.getIdentificacion() + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Trabajo> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}
	
	@Override
	public boolean updateTrabajo(Trabajo trabajoAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(trabajoAModificar);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public boolean deleteTrabajo(Trabajo trabajoAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(trabajoAEliminar);
		session.getTransaction().commit();
		return true;
	}

}
