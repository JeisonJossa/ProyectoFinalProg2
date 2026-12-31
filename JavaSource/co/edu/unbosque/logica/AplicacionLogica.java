package co.edu.unbosque.logica;

import java.util.List;

import co.edu.unbosque.dao.IAplicacionDAO;
import co.edu.unbosque.dao.impl.AplicacionDAO;
import co.edu.unbosque.model.Aplicacion;
import co.edu.unbosque.model.Empleado;

public class AplicacionLogica {

	private IAplicacionDAO apliDao;
	
	public AplicacionLogica() {
		apliDao = new AplicacionDAO();
	}

	public boolean createAplicacion(Aplicacion aplicacion) {
		boolean resultado = apliDao.createAplicacion(aplicacion);
		return resultado;
	}
	
	public List<Aplicacion> listarAplicacion(Empleado Empleado){
		return apliDao.listarAplicaciones(Empleado);
	}

}
