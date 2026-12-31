package co.edu.unbosque.logica;

import java.util.List;
import java.util.ResourceBundle;

import co.edu.unbosque.dao.ISectorDAO;
import co.edu.unbosque.dao.impl.SectorDAOMySQLHibernate;
import co.edu.unbosque.model.Sector;

public class SectorLogica {
	
	private ISectorDAO sectorDao;
	private ResourceBundle rs;

	public SectorLogica() {
	
	sectorDao = new SectorDAOMySQLHibernate();
	
	}
	
	public boolean createSector(Sector SectorACrear) {
		boolean resultado = sectorDao.createSector(SectorACrear);
		return resultado;
	}
	
	public List<Sector> readSector() {
		return sectorDao.readSector();
	}
	
	public boolean updateSector(Sector SectorAModificar) {
		boolean resultado = sectorDao.updateSector(SectorAModificar);
		return resultado;
	}
	
	public boolean deleteSector(Sector SectorAEliminar) {
		boolean resultado = sectorDao.deleteSector(SectorAEliminar);
		return resultado;
	}
}
