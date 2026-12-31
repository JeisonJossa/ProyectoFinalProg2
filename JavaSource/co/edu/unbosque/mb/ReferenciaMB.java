package co.edu.unbosque.mb;

import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import co.edu.unbosque.logica.ReferenciaLogica;
import co.edu.unbosque.model.Referencia;

@ManagedBean
@SessionScoped
public class ReferenciaMB {

	private ReferenciaLogica rLogica;

	private Referencia referenciaACrear;
	private Referencia referenciaAModificar;
	private Referencia referenciaAEliminar;

	private List<Referencia> listaReferencia;

	private EmpleadoMB cmb;

	public ReferenciaMB() {
		rLogica = new ReferenciaLogica();
		this.cmb = new EmpleadoMB();
		listaReferencia = rLogica.listarReferencia(cmb.getEmpleadoLogin());
	}

	public String guardarReferencia() {
		rLogica.createReferencia(referenciaACrear);
		listaReferencia = rLogica.listarReferencia(cmb.getEmpleadoLogin());
		return "pagPerfil";
	}

	public Referencia getReferenciaACrear() {
		return referenciaACrear;
	}

	/**ublic String iniciarReferencia() {
		double id = cmb.getEmpleadoLogin().getIdentificacion();
		referenciaACrear = new Referencia();

		referenciaACrear.setEmpleado(cmb.getEmpleadoLogin());
		referenciaACrear.getEmpleado().setId(id);
		return "crearReferencia";
	}**/

	public String actualizarReferencia() {
		rLogica.updateReferencia(referenciaAModificar);
		listaReferencia = rLogica.listarReferencia(cmb.getEmpleadoLogin());
		return "pagPerfil?faces-redirect=true";
	}
	
	public void borrarReferencia() {
		rLogica.deleteReferencia(referenciaAEliminar);
		listaReferencia = rLogica.listarReferencia(cmb.getEmpleadoLogin());
	}
	
	public void setReferenciaACrear(Referencia referenciaACrear) {
		this.referenciaACrear = referenciaACrear;
	}

	public List<Referencia> getListaReferencia() {
		return listaReferencia;
	}

	public void setListaReferencia(List<Referencia> listaReferencia) {
		this.listaReferencia = listaReferencia;
	}

	public EmpleadoMB getCmb() {
		return cmb;
	}

	public void setCmb(EmpleadoMB cmb) {
		this.cmb = cmb;
	}

	public Referencia getReferenciaAModificar() {
		return referenciaAModificar;
	}

	public void setReferenciaAModificar(Referencia referenciaAModificar) {
		this.referenciaAModificar = referenciaAModificar;
	}

	public Referencia getReferenciaAEliminar() {
		return referenciaAEliminar;
	}

	public void setReferenciaAEliminar(Referencia referenciaAEliminar) {
		this.referenciaAEliminar = referenciaAEliminar;
	}

}
