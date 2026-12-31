package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.dao.IOfertaDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Empresa;
import co.edu.unbosque.model.Estudio;
import co.edu.unbosque.model.Oferta;

public class OfertaDAO implements IOfertaDAO {

	public OfertaDAO() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public List<Oferta> readOferta() {
		String hql = "SELECT s FROM Oferta s";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Oferta> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}

	@Override
	public boolean createOferta(Oferta ofertaACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(ofertaACrear);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public boolean updateOferta(Oferta ofertaAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(ofertaAModificar);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public boolean deleteOferta(Oferta ofertaAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(ofertaAEliminar);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public List<Oferta> listarOferta(Empresa empresa) {
		String hql = "SELECT s FROM Oferta s WHERE s.empresa = '" + empresa.getId() + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Oferta> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
	}

	@Override
	public Oferta leerOferta(Oferta leerOferta) {
		String hql = "SELECT s FROM Oferta s WHERE s.id_empresa = '" + leerOferta.getId()  + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Oferta o = (Oferta) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return o;
		} catch (Exception c) {
			session.close();
			return null;
		}
	}
	
	public Oferta traerOferta(Oferta leerOferta) {
		String hql = "SELECT s FROM Oferta s WHERE s.id = '" + leerOferta.getId()  + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Oferta o = (Oferta) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return o;
		} catch (Exception c) {
			session.close();
			return null;
		}
	} 

	

}
