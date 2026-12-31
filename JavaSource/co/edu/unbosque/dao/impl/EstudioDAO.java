package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.dao.IEstudioDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Estudio;

public class EstudioDAO implements IEstudioDAO {

	public EstudioDAO() {
		// TODO Auto-generated constructor stub
	}

	/**@Override
	public Estudio leerEstudio(Estudio leerEstudio) {
		String hql = "SELECT s FROM Estudio s WHERE s.id_Empleado = '" + leerEstudio.getEmpleado().getId()  + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Estudio e = (Estudio) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return e;
		} catch (Exception c) {
			session.close();
			return null;
		}
	}**/

	@Override
	public boolean createEstudio(Estudio estudioACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(estudioACrear);
		session.getTransaction().commit();
		return true;
	}
	
	@Override
	public List<Estudio> listarEstudio(Empleado Empleado) {
		String hql = "SELECT s FROM Estudio s WHERE s.Empleado = '" + Empleado.getIdentificacion() + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Estudio> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}
	
	@Override
	public boolean updateEstudio(Estudio estudioAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(estudioAModificar);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public boolean deleteEstudio(Estudio estudioAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(estudioAEliminar);
		session.getTransaction().commit();
		return true;
	}

}
