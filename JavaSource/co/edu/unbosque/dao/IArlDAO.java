package co.edu.unbosque.dao;

import java.util.List;

import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Arl;

public interface IArlDAO {

	public boolean createArl(Arl ArlACrear);
	
	public Arl leerArl(Arl leerArl);
	
	public List<Arl> listarArl();
	
	public boolean updateArl(Arl ArlAModificar);
	
	public boolean deleteArl(Arl ArlAEliminar);

}
