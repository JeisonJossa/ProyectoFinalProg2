package co.edu.unbosque.dao;



import java.util.List;

import co.edu.unbosque.model.Empleado;

public interface IEmpleadoDAO {
	
	public boolean createEmpleado(Empleado EmpleadoACrear);
	
	public Empleado readCedula(Empleado leerEmpleado);
	
	public Empleado readLogin(Empleado loginEmpleado);
	
	public boolean updateEmpleado(Empleado EmpleadoAModificar);
	
	public boolean deleteEmpleado(Empleado EmpleadoAEliminar);
	
	public List<Empleado> listarEmpleado();

}
