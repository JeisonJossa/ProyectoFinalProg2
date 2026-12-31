package co.edu.unbosque.dao;

import java.util.List;

import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Estudio;

public interface IEstudioDAO {

	public boolean createEstudio(Estudio estudioACrear);
	
	//public Estudio leerEstudio(Estudio leerEstudio);
	
	public List<Estudio> listarEstudio(Empleado Empleado);
	
	public boolean updateEstudio(Estudio estudioAModificar);
	
	public boolean deleteEstudio(Estudio estudioAEliminar);

}
