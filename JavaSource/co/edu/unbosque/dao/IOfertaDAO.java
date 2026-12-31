package co.edu.unbosque.dao;

import java.util.List;

import co.edu.unbosque.model.Empresa;
import co.edu.unbosque.model.Oferta;

public interface IOfertaDAO {
	
	public List<Oferta> readOferta();
	
	

	public boolean createOferta(Oferta ofertaACrear);

	public List<Oferta> listarOferta(Empresa empresa);

	public Oferta leerOferta(Oferta leerOferta);

	public boolean updateOferta(Oferta ofertaAModificar);

	public boolean deleteOferta(Oferta ofertaAEliminar);
	
	public Oferta traerOferta(Oferta leerOferta);
}
