package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.dao.IAplicacionDAO;
import co.edu.unbosque.model.Aplicacion;
import co.edu.unbosque.model.Empleado;

public class AplicacionDAO implements IAplicacionDAO {

	public AplicacionDAO() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean createAplicacion(Aplicacion aplicacion) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(aplicacion);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public List<Aplicacion> listarAplicaciones(Empleado empleado) {
		String hql = "SELECT s FROM Aplicacion s WHERE s.ciudadano.id = '" + empleado.getIdentificacion() + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Aplicacion> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}

}
