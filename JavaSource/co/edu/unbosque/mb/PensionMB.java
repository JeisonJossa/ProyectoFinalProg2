package co.edu.unbosque.mb;

import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import co.edu.unbosque.logica.PensionLogica;
import co.edu.unbosque.model.Pension;

@ManagedBean
@SessionScoped
public class PensionMB {

	private PensionLogica aLogica;
	
	private Pension PensionACrear;
	private Pension PensionAModificar;
	private Pension PensionAEliminar;
	
	private List<Pension> listaPension;
	
	private EmpleadoMB cmb;
	
	public PensionMB() {
		aLogica = new PensionLogica();
		listaPension = aLogica.listarPension();
	}
	
	
	public String guardarPension() {
		aLogica.createPension(PensionACrear);
		listaPension = aLogica.listarPension();
		return "/pagUsr/pagPerfil";
	}
	
	public String actualizarPension() {
		aLogica.updatePension(PensionAModificar);
		listaPension = aLogica.listarPension();
		return "pagPerfil?faces-redirect=true";
	}
	
	public void borrarPension() {
		aLogica.deletePension(PensionAEliminar);
		listaPension = aLogica.listarPension();
	}
	

	public Pension getPensionACrear() {
		return PensionACrear;
	}
	
	

	public void setPensionACrear(Pension PensionACrear) {
		this.PensionACrear = PensionACrear;
	}


	public List<Pension> getListaPension() {
		return listaPension;
	}


	public void setListaPension(List<Pension> listaPension) {
		this.listaPension = listaPension;
	}


	public EmpleadoMB getCmb() {
		return cmb;
	}


	public void setCmb(EmpleadoMB cmb) {
		this.cmb = cmb;
	}


	public Pension getPensionAModificar() {
		return PensionAModificar;
	}


	public void setPensionAModificar(Pension PensionAModificar) {
		this.PensionAModificar = PensionAModificar;
	}


	public Pension getPensionAEliminar() {
		return PensionAEliminar;
	}


	public void setPensionAEliminar(Pension PensionAEliminar) {
		this.PensionAEliminar = PensionAEliminar;
	}

	
	
}
