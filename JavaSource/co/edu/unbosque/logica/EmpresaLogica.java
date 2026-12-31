package co.edu.unbosque.logica;

import co.edu.unbosque.dao.IEmpresaDAO;
import co.edu.unbosque.dao.impl.EmpresaDAO;
import co.edu.unbosque.model.Empresa;

public class EmpresaLogica {

	private IEmpresaDAO empresaDao;
	
	public EmpresaLogica() {
		empresaDao = new EmpresaDAO();
	}
	
	public boolean createEmpresa(Empresa empresaACrear) {
		boolean resultado = empresaDao.createEmpresa(empresaACrear);
		return resultado;
	}
	
	public Empresa readNit(Empresa leerEmpresa) {
		return empresaDao.readNit(leerEmpresa);
	}
	
	public Empresa readMail(Empresa leerEmpresa) {
		return empresaDao.readMail(leerEmpresa);
	}
	
	public boolean updateEmpresa(Empresa empresaAModificar) {
		boolean resultado = empresaDao.updateEmpresa(empresaAModificar);
		return resultado;
	}
	
	public boolean deleteEmpresa(Empresa ciudadanoAEliminar) {
		boolean resultado = empresaDao.deleteEmpresa(ciudadanoAEliminar);
		return resultado;
	}
	
	public Empresa readLogin(Empresa empresaLogin) {
		return empresaDao.readLogin(empresaLogin);
	}

}
