package co.edu.unbosque.logica;

import java.util.List;


import co.edu.unbosque.dao.IEstudioDAO;
import co.edu.unbosque.dao.impl.EstudioDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Estudio;

public class EstudioLogica {

	private IEstudioDAO estudioDao;
	
	public EstudioLogica() {
		estudioDao = new EstudioDAO();
	}
	
	public boolean createEstudio(Estudio estudioACrear) {
		boolean resultado = estudioDao.createEstudio(estudioACrear);
		return resultado;
	}
	
	//public Estudio readEstudio(Estudio leerEstudio) {
		//return estudioDao.leerEstudio(leerEstudio);
	//}
	
	public List<Estudio> listarEstudio(Empleado Empleado){
		return estudioDao.listarEstudio(Empleado);
	}
	
	public boolean updateEstudio(Estudio estudioAModificar) {
		boolean resultado = estudioDao.updateEstudio(estudioAModificar);
		return resultado;
	}
	
	public boolean deleteEstudio(Estudio estudioAEliminar) {
		boolean resultado = estudioDao.deleteEstudio(estudioAEliminar);
		return resultado;
	}

}
