package co.edu.unbosque.logica;

import java.util.List;


import co.edu.unbosque.dao.IArlDAO;
import co.edu.unbosque.dao.impl.ArlDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Arl;

public class ArlLogica {

	private IArlDAO ArlDao;
	
	public ArlLogica() {
		ArlDao = new ArlDAO();
	}
	
	public boolean createArl(Arl ArlACrear) {
		boolean resultado = ArlDao.createArl(ArlACrear);
		return resultado;
	}
	
	//public Arl readArl(Arl leerArl) {
		//return ArlDao.leerArl(leerArl);
	//}
	
	public List<Arl> listarArl(){
		return ArlDao.listarArl();
	}
	
	public boolean updateArl(Arl ArlAModificar) {
		boolean resultado = ArlDao.updateArl(ArlAModificar);
		return resultado;
	}
	
	public boolean deleteArl(Arl ArlAEliminar) {
		boolean resultado = ArlDao.deleteArl(ArlAEliminar);
		return resultado;
	}

}
