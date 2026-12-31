package co.edu.unbosque.logica;

import java.util.List;

import co.edu.unbosque.dao.IReferenciaDAO;
import co.edu.unbosque.dao.impl.ReferenciaDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Estudio;
import co.edu.unbosque.model.Referencia;

public class ReferenciaLogica {

	private IReferenciaDAO referenciaDao;
	
	public ReferenciaLogica() {
		referenciaDao = new ReferenciaDAO();
	}
	
	public boolean createReferencia(Referencia referenciaACrear) {
		boolean resultado = referenciaDao.createReferencia(referenciaACrear);
		return resultado;
	}
	
	/**public Referencia readTrabajo(Referencia leerReferencia) {
		return referenciaDao.leerReferencia(leerReferencia);
	}**/
	
	public List<Referencia> listarReferencia(Empleado Empleado){
		return referenciaDao.listarReferencia(Empleado);
	}

	public boolean updateReferencia(Referencia referenciaAModificar) {
		boolean resultado = referenciaDao.updateReferencia(referenciaAModificar);
		return resultado;
	}
	
	public boolean deleteReferencia(Referencia referenciaAEliminar) {
		boolean resultado = referenciaDao.deleteReferencia(referenciaAEliminar);
		return resultado;
	}
}
