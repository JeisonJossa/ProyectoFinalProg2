package co.edu.unbosque.mb;

import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import co.edu.unbosque.logica.EpsLogica;
import co.edu.unbosque.model.Eps;

@ManagedBean
@SessionScoped
public class EpsMB {

	private EpsLogica aLogica;
	
	private Eps EpsACrear;
	private Eps EpsAModificar;
	private Eps EpsAEliminar;
	
	private List<Eps> listaEps;
	
	private EmpleadoMB cmb;
	
	public EpsMB() {
		aLogica = new EpsLogica();
		listaEps = aLogica.listarEps();
	}
	
	
	public String guardarEps() {
		aLogica.createEps(EpsACrear);
		listaEps = aLogica.listarEps();
		return "/pagUsr/pagPerfil";
	}
	
	public String actualizarEps() {
		aLogica.updateEps(EpsAModificar);
		listaEps = aLogica.listarEps();
		return "pagPerfil?faces-redirect=true";
	}
	
	public void borrarEps() {
		aLogica.deleteEps(EpsAEliminar);
		listaEps = aLogica.listarEps();
	}
	

	public Eps getEpsACrear() {
		return EpsACrear;
	}
	
	

	public void setEpsACrear(Eps EpsACrear) {
		this.EpsACrear = EpsACrear;
	}


	public List<Eps> getListaEps() {
		return listaEps;
	}


	public void setListaEps(List<Eps> listaEps) {
		this.listaEps = listaEps;
	}


	public EmpleadoMB getCmb() {
		return cmb;
	}


	public void setCmb(EmpleadoMB cmb) {
		this.cmb = cmb;
	}


	public Eps getEpsAModificar() {
		return EpsAModificar;
	}


	public void setEpsAModificar(Eps EpsAModificar) {
		this.EpsAModificar = EpsAModificar;
	}


	public Eps getEpsAEliminar() {
		return EpsAEliminar;
	}


	public void setEpsAEliminar(Eps EpsAEliminar) {
		this.EpsAEliminar = EpsAEliminar;
	}

	
	
}
