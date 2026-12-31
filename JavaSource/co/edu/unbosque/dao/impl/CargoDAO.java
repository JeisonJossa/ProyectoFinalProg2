package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Cargo;

public class CargoDAO {

	public CargoDAO() {
		// TODO Auto-generated constructor stub
	}

	
	public Cargo leerCargo(Cargo leerCargo) {
		String hql = "SELECT s FROM Cargo s WHERE s.id_Empleado = '" + leerCargo.getId()  + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Cargo e = (Cargo) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return e;
		} catch (Exception c) {
			session.close();
			return null;
		}
	}

	
	public boolean createCargo(Cargo CargoACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(CargoACrear);
		session.getTransaction().commit();
		return true;
	}
	
	
	public List<Cargo> listarCargo() {
		String hql = "SELECT s FROM Cargo s";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Cargo> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}
	
	
	public boolean updateCargo(Cargo CargoAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(CargoAModificar);
		session.getTransaction().commit();
		return true;
	}

	
	public boolean deleteCargo(Cargo CargoAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(CargoAEliminar);
		session.getTransaction().commit();
		return true;
	}

}
