package co.edu.unbosque.logica;

import java.util.List;


import co.edu.unbosque.dao.impl.CargoDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Cargo;

public class CargoLogica {

	private CargoDAO CargoDao;
	
	public CargoLogica() {
		CargoDao = new CargoDAO();
	}
	
	public boolean createCargo(Cargo CargoACrear) {
		boolean resultado = CargoDao.createCargo(CargoACrear);
		return resultado;
	}
	
	//public Cargo readCargo(Cargo leerCargo) {
		//return CargoDao.leerCargo(leerCargo);
	//}
	
	public List<Cargo> listarCargo(){
		return CargoDao.listarCargo();
	}
	
	public boolean updateCargo(Cargo CargoAModificar) {
		boolean resultado = CargoDao.updateCargo(CargoAModificar);
		return resultado;
	}
	
	public boolean deleteCargo(Cargo CargoAEliminar) {
		boolean resultado = CargoDao.deleteCargo(CargoAEliminar);
		return resultado;
	}

}
