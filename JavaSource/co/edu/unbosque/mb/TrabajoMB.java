package co.edu.unbosque.mb;

import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import co.edu.unbosque.logica.TrabajoLogica;
import co.edu.unbosque.model.Trabajo;

@ManagedBean
@SessionScoped
public class TrabajoMB {

	private TrabajoLogica tLogica;
	
	private Trabajo trabajoACrear;
	private Trabajo trabajoAModificar;
	private Trabajo trabajoAEliminar;
	
	private List<Trabajo> listaTrabajo;
	
	private EmpleadoMB cmb;
	
	public TrabajoMB() {
		tLogica = new TrabajoLogica();
		this.cmb = new EmpleadoMB();
		listaTrabajo = tLogica.listarTrabajo(cmb.getEmpleadoLogin());
	}
	
	
	public String guardarTrabajo() {
		tLogica.createTrabajo(trabajoACrear);
		listaTrabajo = tLogica.listarTrabajo(cmb.getEmpleadoLogin());
		return "pagPerfil";
	}
	
	public String actualizarTrabajo() {
		tLogica.updateTrabajo(trabajoAModificar);
		listaTrabajo = tLogica.listarTrabajo(cmb.getEmpleadoLogin());
		return "pagPerfil?faces-redirect=true";
	}
	
	public void borrarEstudio() {
		tLogica.deleteTrabajo(trabajoAEliminar);
		listaTrabajo= tLogica.listarTrabajo(cmb.getEmpleadoLogin());
	}
	

	public Trabajo getTrabajoACrear() {
		return trabajoACrear;
	}
	
	/**public String iniciarTrabajo() {
		int id = cmb.getEmpleadoLogin().getId();
		trabajoACrear = new Trabajo();
		
		trabajoACrear.setEmpleado(cmb.getEmpleadoLogin());
		trabajoACrear.getEmpleado().setId(id);
		return "crearTrabajo";
	}**/

	public void setTrabajoACrear(Trabajo trabajoACrear) {
		this.trabajoACrear = trabajoACrear;
	}


	public List<Trabajo> getListaTrabajo() {
		return listaTrabajo;
	}


	public void setListaTrabajo(List<Trabajo> listaTrabajo) {
		this.listaTrabajo = listaTrabajo;
	}


	public EmpleadoMB getCmb() {
		return cmb;
	}


	public void setCmb(EmpleadoMB cmb) {
		this.cmb = cmb;
	}


	public Trabajo getTrabajoAModificar() {
		return trabajoAModificar;
	}


	public void setTrabajoAModificar(Trabajo trabajoAModificar) {
		this.trabajoAModificar = trabajoAModificar;
	}


	public Trabajo getTrabajoAEliminar() {
		return trabajoAEliminar;
	}


	public void setTrabajoAEliminar(Trabajo trabajoAEliminar) {
		this.trabajoAEliminar = trabajoAEliminar;
	}

	
	
}
