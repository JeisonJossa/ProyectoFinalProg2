package co.edu.unbosque.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;



import co.edu.unbosque.bd.ConexionMySQLHibernate;
import co.edu.unbosque.dao.IEmpleadoDAO;
import co.edu.unbosque.dao.IEmpresaDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Empresa;

public class EmpresaDAO implements IEmpresaDAO {

	public EmpresaDAO() {
		
	}
	
	

	@Override
	public boolean createEmpresa(Empresa empresaACrear) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.persist(empresaACrear);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public Empresa readNit(Empresa leerEmpresa) {

		String hql = "SELECT s FROM Empresa s WHERE s.id = '" + leerEmpresa.getId() + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Empresa c = (Empresa) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return c;
		} catch (Exception e) {
			session.close();
			return null;
		}
	}
	
	@Override
	public Empresa readMail(Empresa leerEmpresa) {

		String hql = "SELECT s FROM Empresa s WHERE s.mail = '" + leerEmpresa.getCorreo() + "'";
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();

		try {

			Query query = session.createQuery(hql);
			Empresa c = (Empresa) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return c;
		} catch (Exception e) {
			session.close();
			return null;
		}
	}

	@Override
	public boolean updateEmpresa(Empresa empresaAModificar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.merge(empresaAModificar);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public boolean deleteEmpresa(Empresa empresaAEliminar) {
		Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
		session.beginTransaction();
		session.remove(empresaAEliminar);
		session.getTransaction().commit();
		return true;
	}

	@Override
	public Empresa readLogin(Empresa loginEmpresa) {
		try {
			String hql = "SELECT s FROM Empresa s WHERE s.id = '" + loginEmpresa.getId() + "' AND s.contrasenia = '"
					+ loginEmpresa.getContrasenia() + "'";

			Session session = ConexionMySQLHibernate.getSf().getCurrentSession();
			session.beginTransaction();

			Query query = session.createQuery(hql);
			Empresa e = (Empresa) query.getSingleResult();

			session.getTransaction().commit();
			session.close();

			return e;
		} catch (Exception e) {
			return null;
		}
	}

	

	

}
