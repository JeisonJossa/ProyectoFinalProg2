package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Dependencia;

public class DependenciaDAO {

	public DependenciaDAO() {
		// TODO Auto-generated constructor stub
	}

	
	public Dependencia leerDependencia(Dependencia leerDependencia) {
		String hql = "SELECT s FROM Dependencia s WHERE s.id_Empleado = '" + leerDependencia.getId()  + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Dependencia e = (Dependencia) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return e;
		} catch (Exception c) {
			session.close();
			return null;
		}
	}

	
	public boolean createDependencia(Dependencia DependenciaACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(DependenciaACrear);
		session.getTransaction().commit();
		return true;
	}
	
	
	public List<Dependencia> listarDependencia() {
		String hql = "SELECT s FROM Dependencia s";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Dependencia> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}
	
	
	public boolean updateDependencia(Dependencia DependenciaAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(DependenciaAModificar);
		session.getTransaction().commit();
		return true;
	}

	
	public boolean deleteDependencia(Dependencia DependenciaAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(DependenciaAEliminar);
		session.getTransaction().commit();
		return true;
	}

}
