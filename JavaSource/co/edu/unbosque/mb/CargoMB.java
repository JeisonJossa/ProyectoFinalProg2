package co.edu.unbosque.mb;

import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import co.edu.unbosque.logica.CargoLogica;
import co.edu.unbosque.model.Cargo;
import co.edu.unbosque.model.Dependencia;

@ManagedBean
@SessionScoped
public class CargoMB {

	private CargoLogica aLogica;
	
	private Cargo CargoACrear;
	private Cargo CargoAModificar;
	private Cargo CargoAEliminar;
	
	private List<Cargo> listaCargo;
	
	private EmpleadoMB cmb;
	
	private DependenciaMB dmb;
	private Dependencia DependenciaACrear;
	
	public CargoMB() {
		aLogica = new CargoLogica();
		this.dmb = new DependenciaMB();
		listaCargo = aLogica.listarCargo();
		
	}
	
	public Dependencia iniciarDependencia() {
		DependenciaACrear = new Dependencia();
		for (int i = 0; i < dmb.getListaDependencia().size()-1; i++) {
			if (DependenciaACrear.getNombre().equals(dmb.getListaDependencia().get(i).getNombre())){
				DependenciaACrear.setId(dmb.getListaDependencia().get(i).getId());
				DependenciaACrear.setNombre(dmb.getListaDependencia().get(i).getNombre());
				return DependenciaACrear;
			}
		}
		DependenciaACrear.setId(dmb.getListaDependencia().get(dmb.getListaDependencia().size()-1).getId()+1);
		DependenciaACrear.setNombre(DependenciaACrear.getNombre());
		return DependenciaACrear;
	}
	
	public String guardarCargo() {
		aLogica.createCargo(CargoACrear);
		listaCargo = aLogica.listarCargo();
		return "/pagUsr/pagPerfil";
	}
	
	public String actualizarCargo() {
		aLogica.updateCargo(CargoAModificar);
		listaCargo = aLogica.listarCargo();
		return "pagPerfil?faces-redirect=true";
	}
	
	public void borrarCargo() {
		aLogica.deleteCargo(CargoAEliminar);
		listaCargo = aLogica.listarCargo();
	}
	

	public Cargo getCargoACrear() {
		return CargoACrear;
	}
	
	

	public void setCargoACrear(Cargo CargoACrear) {
		this.CargoACrear = CargoACrear;
	}


	public List<Cargo> getListaCargo() {
		return listaCargo;
	}


	public void setListaCargo(List<Cargo> listaCargo) {
		this.listaCargo = listaCargo;
	}


	public EmpleadoMB getCmb() {
		return cmb;
	}


	public void setCmb(EmpleadoMB cmb) {
		this.cmb = cmb;
	}


	public Cargo getCargoAModificar() {
		return CargoAModificar;
	}


	public void setCargoAModificar(Cargo CargoAModificar) {
		this.CargoAModificar = CargoAModificar;
	}


	public Cargo getCargoAEliminar() {
		return CargoAEliminar;
	}


	public void setCargoAEliminar(Cargo CargoAEliminar) {
		this.CargoAEliminar = CargoAEliminar;
	}

	
	
}
