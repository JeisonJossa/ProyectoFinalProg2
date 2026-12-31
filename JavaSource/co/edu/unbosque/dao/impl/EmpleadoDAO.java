package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.dao.IEmpleadoDAO;
import co.edu.unbosque.model.Cargo;
import co.edu.unbosque.model.Dependencia;
import co.edu.unbosque.model.Empleado;

public class EmpleadoDAO implements IEmpleadoDAO {

	public EmpleadoDAO() {
		
	}

	@Override
	public boolean createEmpleado(Empleado EmpleadoACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(EmpleadoACrear);
		session.getTransaction().commit();
		return true;
	}
	

	@Override
	public Empleado readCedula(Empleado leerEmpleado) {

		String hql = "SELECT s FROM Empleado s WHERE s.identificacion = '" + leerEmpleado.getIdentificacion() + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Empleado c = (Empleado) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return c;
		} catch (Exception e) {
			session.close();
			return null;
		}
	}
	
	public List<Dependencia> readDependencia() {
		String hql = "SELECT s FROM Dependencia s'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Dependencia> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}
	
	
	@Override
	public boolean updateEmpleado(Empleado EmpleadoAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(EmpleadoAModificar);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public boolean deleteEmpleado(Empleado EmpleadoAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(EmpleadoAEliminar);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public Empleado readLogin(Empleado loginEmpleado) {
		try {
			String hql = "SELECT s FROM Empleado s WHERE s.identificacion = '" + loginEmpleado.getIdentificacion() + "' AND s.contrasena = '"
					+ loginEmpleado.getContrasena() + "'";

			Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
			session.beginTransaction();

			Query query = session.createQuery(hql);
			Empleado c = (Empleado) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return c;
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public List<Empleado> listarEmpleado() {
		String hql = "SELECT s FROM Empleado s";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Empleado> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}

	

}
