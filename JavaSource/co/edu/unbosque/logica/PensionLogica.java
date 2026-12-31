package co.edu.unbosque.logica;

import java.util.List;


import co.edu.unbosque.dao.impl.PensionDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Pension;

public class PensionLogica {

	private PensionDAO PensionDao;
	
	public PensionLogica() {
		PensionDao = new PensionDAO();
	}
	
	public boolean createPension(Pension PensionACrear) {
		boolean resultado = PensionDao.createPension(PensionACrear);
		return resultado;
	}
	
	//public Pension readPension(Pension leerPension) {
		//return PensionDao.leerPension(leerPension);
	//}
	
	public List<Pension> listarPension(){
		return PensionDao.listarPension();
	}
	
	public boolean updatePension(Pension PensionAModificar) {
		boolean resultado = PensionDao.updatePension(PensionAModificar);
		return resultado;
	}
	
	public boolean deletePension(Pension PensionAEliminar) {
		boolean resultado = PensionDao.deletePension(PensionAEliminar);
		return resultado;
	}

}
