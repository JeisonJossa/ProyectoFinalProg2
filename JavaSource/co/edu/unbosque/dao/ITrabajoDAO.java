package co.edu.unbosque.dao;

import java.util.List;

import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Trabajo;

public interface ITrabajoDAO {

	public boolean createTrabajo(Trabajo trabajoACrear);
	
	//public Trabajo leerTrabajo(Trabajo leerTrabajo);
	
	public List<Trabajo> listarTrabajo(Empleado empleado);

	boolean updateTrabajo(Trabajo trabajoAModificar);

	boolean deleteTrabajo(Trabajo trabajoAEliminar);
	
}
