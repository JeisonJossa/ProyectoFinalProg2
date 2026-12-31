package co.edu.unbosque.logica;

import java.util.List;



import co.edu.unbosque.dao.impl.EpsDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Eps;

public class EpsLogica {

	private EpsDAO EpsDao;
	
	public EpsLogica() {
		EpsDao = new EpsDAO();
	}
	
	public boolean createEps(Eps EpsACrear) {
		boolean resultado = EpsDao.createEps(EpsACrear);
		return resultado;
	}
	
	//public Eps readEps(Eps leerEps) {
		//return EpsDao.leerEps(leerEps);
	//}
	
	public List<Eps> listarEps(){
		return EpsDao.listarEps();
	}
	
	public boolean updateEps(Eps EpsAModificar) {
		boolean resultado = EpsDao.updateEps(EpsAModificar);
		return resultado;
	}
	
	public boolean deleteEps(Eps EpsAEliminar) {
		boolean resultado = EpsDao.deleteEps(EpsAEliminar);
		return resultado;
	}

}
