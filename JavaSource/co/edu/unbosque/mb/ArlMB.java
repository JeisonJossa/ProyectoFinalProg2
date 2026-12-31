package co.edu.unbosque.mb;

import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import co.edu.unbosque.logica.ArlLogica;
import co.edu.unbosque.model.Arl;

@ManagedBean
@SessionScoped
public class ArlMB {

	private ArlLogica aLogica;
	
	private Arl ArlACrear;
	private Arl ArlAModificar;
	private Arl ArlAEliminar;
	
	private List<Arl> listaArl;
	
	private EmpleadoMB cmb;
	
	public ArlMB() {
		aLogica = new ArlLogica();
		listaArl = aLogica.listarArl();
	}
	
	
	public String guardarArl() {
		aLogica.createArl(ArlACrear);
		listaArl = aLogica.listarArl();
		return "/pagUsr/pagPerfil";
	}
	
	public String actualizarArl() {
		aLogica.updateArl(ArlAModificar);
		listaArl = aLogica.listarArl();
		return "pagPerfil?faces-redirect=true";
	}
	
	public void borrarArl() {
		aLogica.deleteArl(ArlAEliminar);
		listaArl = aLogica.listarArl();
	}
	

	public Arl getArlACrear() {
		return ArlACrear;
	}
	
	

	public void setArlACrear(Arl ArlACrear) {
		this.ArlACrear = ArlACrear;
	}


	public List<Arl> getListaArl() {
		return listaArl;
	}


	public void setListaArl(List<Arl> listaArl) {
		this.listaArl = listaArl;
	}


	public EmpleadoMB getCmb() {
		return cmb;
	}


	public void setCmb(EmpleadoMB cmb) {
		this.cmb = cmb;
	}


	public Arl getArlAModificar() {
		return ArlAModificar;
	}


	public void setArlAModificar(Arl ArlAModificar) {
		this.ArlAModificar = ArlAModificar;
	}


	public Arl getArlAEliminar() {
		return ArlAEliminar;
	}


	public void setArlAEliminar(Arl ArlAEliminar) {
		this.ArlAEliminar = ArlAEliminar;
	}

	
	
}
