package co.edu.unbosque.mb;

import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.bean.ViewScoped;

import co.edu.unbosque.logica.OfertaLogica;
import co.edu.unbosque.model.Empresa;
import co.edu.unbosque.model.Oferta;

@ManagedBean
@SessionScoped
public class OfertaMB {

	private OfertaLogica oLogica;
	private List<Oferta> listaOfertasU;
	private List<Oferta> listaOfertaE;
	private Oferta ofertaACrear;
	private Oferta ofertaAModificar;
	private Oferta ofertaAEliminar;
	private EmpleadoMB cmb;
	private EmpresaMB emb;

	public OfertaMB() {
		oLogica = new OfertaLogica();
		this.emb = new EmpresaMB();
		this.cmb = new EmpleadoMB();
		if (emb.verificarSesion()) {
			listaOfertaE = oLogica.listarOferta(emb.getEmpresaLogin());
		}
		listaOfertasU = oLogica.listarOferta();
	}

	public String guardarOferta() {
		oLogica.createOferta(ofertaACrear);
		listaOfertaE = oLogica.listarOferta(emb.getEmpresaLogin());
		return "/pagEmpresa/pagPerfil";
	}

	public String actualizarOferta() {
		oLogica.updateOferta(ofertaAModificar);
		listaOfertaE = oLogica.listarOferta(emb.getEmpresaLogin());
		return "/pagEmpresa/pagPerfil?faces-redirect=true";
	}

	public void borrarOferta() {
		oLogica.deleteOferta(ofertaAEliminar);
		listaOfertaE = oLogica.listarOferta(emb.getEmpresaLogin());
	}

	public String iniciarOferta() {
		int id = emb.getEmpresaLogin().getId();
		ofertaACrear = new Oferta();
		ofertaACrear.setEmpresa(emb.getEmpresaLogin());
		ofertaACrear.getEmpresa().setId(id);

		return "/pagEmpresa/crearOferta";
	}

	public List<Oferta> getListaOfertasU() {
		return listaOfertasU;
	}

	public void setListaOfertasU(List<Oferta> listaOfertas) {
		this.listaOfertasU = listaOfertas;
	}

	public Oferta getOfertaACrear() {
		return ofertaACrear;
	}

	public void setOfertaACrear(Oferta ofertaACrear) {
		this.ofertaACrear = ofertaACrear;
	}

	public Oferta getOfertaAModificar() {
		return ofertaAModificar;
	}

	public void setOfertaAModificar(Oferta ofertaAModificar) {
		this.ofertaAModificar = ofertaAModificar;
	}

	public Oferta getOfertaAEliminar() {
		return ofertaAEliminar;
	}

	public void setOfertaAEliminar(Oferta ofertaAEliminar) {
		this.ofertaAEliminar = ofertaAEliminar;
	}

	public EmpresaMB getEmb() {
		return emb;
	}

	public void setEmb(EmpresaMB emb) {
		this.emb = emb;
	}

	public List<Oferta> getListaOfertaE() {
		return listaOfertaE;
	}

	public void setListaOfertaE(List<Oferta> listaOfertaE) {
		this.listaOfertaE = listaOfertaE;
	}

}
