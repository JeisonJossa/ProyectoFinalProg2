package co.edu.unbosque.logica;

import java.util.List;

import co.edu.unbosque.dao.IOfertaDAO;
import co.edu.unbosque.dao.impl.OfertaDAO;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Empresa;
import co.edu.unbosque.model.Estudio;
import co.edu.unbosque.model.Oferta;

 

public class OfertaLogica {

	private IOfertaDAO ofertaDao;
	
	public OfertaLogica() {
		ofertaDao = new OfertaDAO();
	}

	public List<Oferta> listarOferta() {
		return ofertaDao.readOferta();
	}
	
	public List<Oferta> listarOferta(Empresa empresa){
		return ofertaDao.listarOferta(empresa);
	}
	
	public boolean createOferta(Oferta ofertaACrear) {
		boolean resultado = ofertaDao.createOferta(ofertaACrear);
		return resultado;
	}
	
	public Oferta readOferta(Oferta leerOferta) {
		return ofertaDao.leerOferta(leerOferta);
	}
	
	public boolean updateOferta(Oferta ofertaAModificar) {
		boolean resultado = ofertaDao.updateOferta(ofertaAModificar);
		return resultado;
	}
	
	public boolean deleteOferta(Oferta ofertaAEliminar) {
		boolean resultado = ofertaDao.deleteOferta(ofertaAEliminar);
		return resultado;
	}
	
	public Oferta traerOferta(Oferta oferta) {
		return ofertaDao.traerOferta(oferta);
	}

}
