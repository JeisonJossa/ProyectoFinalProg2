package co.edu.unbosque.mb;

import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.bean.ViewScoped;

import co.edu.unbosque.logica.AplicacionLogica;
import co.edu.unbosque.model.Aplicacion;

@ManagedBean
@ViewScoped
public class AplicacionMB {

	private AplicacionLogica aLogica;
	
	private EmpleadoMB cmb;
	
	private List<Aplicacion> aplicaciones;
	
	public AplicacionMB() {
		aLogica = new AplicacionLogica();
		this.cmb = new EmpleadoMB();
		aplicaciones = aLogica.listarAplicacion(cmb.getEmpleadoLogin());
		
	}

	public EmpleadoMB getCmb() {
		return cmb;
	}

	public void setCmb(EmpleadoMB cmb) {
		this.cmb = cmb;
	}

	public List<Aplicacion> getAplicaciones() {
		return aplicaciones;
	}

	public void setAplicaciones(List<Aplicacion> aplicaciones) {
		this.aplicaciones = aplicaciones;
	}

	


}
