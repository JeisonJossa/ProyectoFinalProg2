package co.edu.unbosque.logica;

import java.util.List;

import co.edu.unbosque.dao.ITrabajoDAO;
import co.edu.unbosque.dao.impl.TrabajoDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Estudio;
import co.edu.unbosque.model.Trabajo;

public class TrabajoLogica {

	private ITrabajoDAO trabajoDao;
	
	public TrabajoLogica() {
		trabajoDao = new TrabajoDAO();
	}
	
	public boolean createTrabajo(Trabajo trabajoACrear) {
		boolean resultado = trabajoDao.createTrabajo(trabajoACrear);
		return resultado;
	}
	
	/**public Trabajo readTrabajo(Trabajo leerTrabajo) {
		return trabajoDao.leerTrabajo(leerTrabajo);
	}**/
	
	public List<Trabajo> listarTrabajo(Empleado Empleado){
		return trabajoDao.listarTrabajo(Empleado);
	}
	
	public boolean updateTrabajo(Trabajo trabajoAModificar) {
		boolean resultado = trabajoDao.updateTrabajo(trabajoAModificar);
		return resultado;
	}
	
	public boolean deleteTrabajo(Trabajo trabajoAEliminar) {
		boolean resultado = trabajoDao.deleteTrabajo(trabajoAEliminar);
		return resultado;
	}

}
