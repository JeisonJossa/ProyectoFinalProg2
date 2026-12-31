package co.edu.unbosque.dao;

import java.util.List;

import co.edu.unbosque.model.Aplicacion;
import co.edu.unbosque.model.Empleado;

public interface IAplicacionDAO {
	
	public boolean createAplicacion(Aplicacion aplicacion);
	
	public List<Aplicacion> listarAplicaciones(Empleado Empleado);
	
}
