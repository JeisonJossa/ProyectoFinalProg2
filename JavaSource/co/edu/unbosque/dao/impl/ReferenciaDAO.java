package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.dao.IReferenciaDAO;

import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Estudio;
import co.edu.unbosque.model.Referencia;

public class ReferenciaDAO implements IReferenciaDAO {

	public ReferenciaDAO() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean createReferencia(Referencia referenciaACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(referenciaACrear);
		session.getTransaction().commit();
		return true;
	}

	/**@Override
	public Referencia leerReferencia(Referencia leerReferencia) {
		String hql = "SELECT s FROM Referencia s WHERE s.id_Empleado = '" + leerReferencia.getEmpleado().getId()
				+ "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Referencia r = (Referencia) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return r;
		} catch (Exception c) {
			session.close();
			return null;
		}
	}**/

	@Override
	public List<Referencia> listarReferencia(Empleado Empleado) {
		String hql = "SELECT s FROM Referencia s WHERE s.Empleado = '" + Empleado.getIdentificacion() + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		Query query = session.createQuery(hql);
		List<Referencia> lista = query.list();

		session.getTransaction().commit();
		session.close();

		return lista;
	}
	
	@Override
	public boolean updateReferencia(Referencia referenciaAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(referenciaAModificar);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public boolean deleteReferencia(Referencia referenciaAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(referenciaAEliminar);
		session.getTransaction().commit();
		return true;
	}

}
