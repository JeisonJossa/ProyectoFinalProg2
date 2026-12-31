package co.edu.unbosque.mb;

import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import co.edu.unbosque.logica.DependenciaLogica;
import co.edu.unbosque.model.Dependencia;

@ManagedBean
@SessionScoped
public class DependenciaMB {

	private DependenciaLogica aLogica;
	
	private Dependencia DependenciaACrear;
	private Dependencia DependenciaAModificar;
	private Dependencia DependenciaAEliminar;
	
	private List<Dependencia> listaDependencia;
	
	private EmpleadoMB cmb;
	
	public DependenciaMB() {
		aLogica = new DependenciaLogica();
		listaDependencia = aLogica.listarDependencia();
	}
	
	
	public String guardarDependencia() {
		aLogica.createDependencia(DependenciaACrear);
		listaDependencia = aLogica.listarDependencia();
		return "/pagUsr/pagPerfil";
	}
	
	public String actualizarDependencia() {
		aLogica.updateDependencia(DependenciaAModificar);
		listaDependencia = aLogica.listarDependencia();
		return "pagPerfil?faces-redirect=true";
	}
	
	public void borrarDependencia() {
		aLogica.deleteDependencia(DependenciaAEliminar);
		listaDependencia = aLogica.listarDependencia();
	}
	

	public Dependencia getDependenciaACrear() {
		return DependenciaACrear;
	}
	
	

	public void setDependenciaACrear(Dependencia DependenciaACrear) {
		this.DependenciaACrear = DependenciaACrear;
	}


	public List<Dependencia> getListaDependencia() {
		return listaDependencia;
	}


	public void setListaDependencia(List<Dependencia> listaDependencia) {
		this.listaDependencia = listaDependencia;
	}


	public EmpleadoMB getCmb() {
		return cmb;
	}


	public void setCmb(EmpleadoMB cmb) {
		this.cmb = cmb;
	}


	public Dependencia getDependenciaAModificar() {
		return DependenciaAModificar;
	}


	public void setDependenciaAModificar(Dependencia DependenciaAModificar) {
		this.DependenciaAModificar = DependenciaAModificar;
	}


	public Dependencia getDependenciaAEliminar() {
		return DependenciaAEliminar;
	}


	public void setDependenciaAEliminar(Dependencia DependenciaAEliminar) {
		this.DependenciaAEliminar = DependenciaAEliminar;
	}

	
	
}
