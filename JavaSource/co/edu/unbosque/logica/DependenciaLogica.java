package co.edu.unbosque.logica;

import java.util.List;


import co.edu.unbosque.dao.impl.DependenciaDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Dependencia;

public class DependenciaLogica {

	private DependenciaDAO DependenciaDao;
	
	public DependenciaLogica() {
		DependenciaDao = new DependenciaDAO();
	}
	
	public boolean createDependencia(Dependencia DependenciaACrear) {
		boolean resultado = DependenciaDao.createDependencia(DependenciaACrear);
		return resultado;
	}
	
	//public Dependencia readDependencia(Dependencia leerDependencia) {
		//return DependenciaDao.leerDependencia(leerDependencia);
	//}
	
	public List<Dependencia> listarDependencia(){
		return DependenciaDao.listarDependencia();
	}
	
	public boolean updateDependencia(Dependencia DependenciaAModificar) {
		boolean resultado = DependenciaDao.updateDependencia(DependenciaAModificar);
		return resultado;
	}
	
	public boolean deleteDependencia(Dependencia DependenciaAEliminar) {
		boolean resultado = DependenciaDao.deleteDependencia(DependenciaAEliminar);
		return resultado;
	}

}
