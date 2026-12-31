package co.edu.unbosque.mb;

import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import co.edu.unbosque.logica.EstudioLogica;
import co.edu.unbosque.model.Estudio;

@ManagedBean
@SessionScoped
public class EstudioMB {

	private EstudioLogica eLogica;
	
	private Estudio estudioACrear;
	private Estudio estudioAModificar;
	private Estudio estudioAEliminar;
	
	private List<Estudio> listaEstudio;
	
	private EmpleadoMB cmb;
	
	public EstudioMB() {
		eLogica = new EstudioLogica();
		this.cmb = new EmpleadoMB();
		listaEstudio = eLogica.listarEstudio(cmb.getEmpleadoLogin());
	}
	
	
	public String guardarEstudio() {
		eLogica.createEstudio(estudioACrear);
		listaEstudio = eLogica.listarEstudio(cmb.getEmpleadoLogin());
		return "/pagUsr/pagPerfil";
	}
	
	public String actualizarEstudio() {
		eLogica.updateEstudio(estudioAModificar);
		listaEstudio = eLogica.listarEstudio(cmb.getEmpleadoLogin());
		return "pagPerfil?faces-redirect=true";
	}
	
	public void borrarEstudio() {
		eLogica.deleteEstudio(estudioAEliminar);
		listaEstudio = eLogica.listarEstudio(cmb.getEmpleadoLogin());
	}
	

	public Estudio getEstudioACrear() {
		return estudioACrear;
	}
	
	/**public String iniciarEstudio() {
		double id = cmb.getEmpleadoLogin().getIdentificacion();
		estudioACrear = new Estudio();
		
		estudioACrear.setEmpleado(cmb.getEmpleadoLogin());
		estudioACrear.getEmpleado().setId(id);
		return "/pagUsr/crearEstudio";
	}**/

	public void setEstudioACrear(Estudio estudioACrear) {
		this.estudioACrear = estudioACrear;
	}


	public List<Estudio> getListaEstudio() {
		return listaEstudio;
	}


	public void setListaEstudio(List<Estudio> listaEstudio) {
		this.listaEstudio = listaEstudio;
	}


	public EmpleadoMB getCmb() {
		return cmb;
	}


	public void setCmb(EmpleadoMB cmb) {
		this.cmb = cmb;
	}


	public Estudio getEstudioAModificar() {
		return estudioAModificar;
	}


	public void setEstudioAModificar(Estudio estudioAModificar) {
		this.estudioAModificar = estudioAModificar;
	}


	public Estudio getEstudioAEliminar() {
		return estudioAEliminar;
	}


	public void setEstudioAEliminar(Estudio estudioAEliminar) {
		this.estudioAEliminar = estudioAEliminar;
	}

	
	
}
