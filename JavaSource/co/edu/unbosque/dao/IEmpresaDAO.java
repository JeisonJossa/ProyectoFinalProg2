package co.edu.unbosque.dao;

import co.edu.unbosque.model.Empresa;

public interface IEmpresaDAO {
	
	public boolean createEmpresa(Empresa empresaACrear);
	
	public Empresa readNit(Empresa leerEmpresa);
	
	public Empresa readMail(Empresa leerEmpresa);
	
	public Empresa readLogin(Empresa loginEmpresa);
	
	public boolean updateEmpresa(Empresa empresaAModificar);
	
	public boolean deleteEmpresa(Empresa empresaAEliminar);

}
