package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.dao.ISectorDAO;
import co.edu.unbosque.model.Sector;



public class SectorDAOMySQLHibernate implements ISectorDAO {

	public SectorDAOMySQLHibernate() {
		// TODO Auto-generated constructor stub
	}
	
	

	@Override
	public boolean createSector(Sector sectorACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(sectorACrear);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public List<Sector> readSector() {
		String hql = "SELECT s FROM Sector s";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		
		Query query = session.createQuery(hql);
		List<Sector> lista = query.list();
		
		session.getTransaction().commit();
		session.close();
		
		return lista;
		
	}

	@Override
	public boolean updateSector(Sector sectorAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(sectorAModificar);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public boolean deleteSector(Sector sectorAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(sectorAEliminar);
		session.getTransaction().commit();
		return true;
	}

}
