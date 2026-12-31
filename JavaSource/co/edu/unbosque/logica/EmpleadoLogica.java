package co.edu.unbosque.logica;

import java.util.List;

import co.edu.unbosque.dao.IEmpleadoDAO;

import co.edu.unbosque.dao.impl.EmpleadoDAO;
import co.edu.unbosque.model.Empleado;

public class EmpleadoLogica {

	private IEmpleadoDAO EmpleadoDao;
	
	public EmpleadoLogica() {
		EmpleadoDao = new EmpleadoDAO();
	}
	
	public List<Empleado> listarEmpleado(){
		return EmpleadoDao.listarEmpleado();
	}
	
	public boolean createEmpleado(Empleado EmpleadoACrear) {
		boolean resultado = EmpleadoDao.createEmpleado(EmpleadoACrear);
		return resultado;
	}
	
	public Empleado readCedula(Empleado leerEmpleado) {
		return EmpleadoDao.readCedula(leerEmpleado);
	}
	
	public boolean updateEmpleado(Empleado EmpleadoAModificar) {
		boolean resultado = EmpleadoDao.updateEmpleado(EmpleadoAModificar);
		return resultado;
	}
	
	public boolean deleteEmpleado(Empleado EmpleadoAEliminar) {
		boolean resultado = EmpleadoDao.deleteEmpleado(EmpleadoAEliminar);
		return resultado;
	}
	
	public Empleado readLogin(Empleado EmpleadoLogin) {
		return EmpleadoDao.readLogin(EmpleadoLogin);
	}

}
