package co.edu.unbosque.dao;

import java.util.List;

import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Referencia;

public interface IReferenciaDAO {

	public boolean createReferencia(Referencia referenciaACrear);
	
	//public Referencia leerReferencia(Referencia leerReferencia);
	
	public List<Referencia> listarReferencia(Empleado Empleado);

	boolean updateReferencia(Referencia referenciaAModificar);

	boolean deleteReferencia(Referencia referenciaAEliminar);
	
}
