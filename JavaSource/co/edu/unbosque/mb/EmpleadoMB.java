package co.edu.unbosque.mb;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.apache.commons.codec.digest.DigestUtils;

import co.edu.unbosque.logica.AplicacionLogica;
import co.edu.unbosque.logica.EmpleadoLogica;
import co.edu.unbosque.logica.OfertaLogica;
import co.edu.unbosque.model.Aplicacion;
import co.edu.unbosque.model.Arl;
import co.edu.unbosque.model.Cargo;
import co.edu.unbosque.model.Dependencia;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Eps;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Oferta;
import co.edu.unbosque.model.Pension;

@ManagedBean
@ViewScoped
public class EmpleadoMB {

	private List<Empleado> listaEmpleados;
	private EmpleadoLogica cLogica;
	private Empleado EmpleadoACrear;
	private Empleado EmpleadoAModificar;
	private Empleado EmpleadoAEliminar;
	private String mensajeUsuario = "Tu perfil esta completo";
	private Empleado EmpleadoLogin;
	private String nombrePersona;
	private Arl arlACrear;
	private ArlMB amb;
	private Eps epsACrear;
	private EpsMB emb;
	private Pension PensionACrear;
	private PensionMB pmb;
	private Cargo CargoACrear;
	private CargoMB cmb;
	private Oferta ofertaAplicar;
	private AplicacionLogica aLogica;
	private Aplicacion aplicacion;

	public EmpleadoMB() {

		cLogica = new EmpleadoLogica();
		aLogica = new AplicacionLogica();
		this.amb = new ArlMB();
		this.emb = new EpsMB();
		this.pmb = new PensionMB();
		this.cmb = new CargoMB();
		EmpleadoACrear = new Empleado();
		/**EmpleadoACrear.setArl(iniciarArl());
		EmpleadoACrear.setEps(iniciarEps());
		EmpleadoACrear.setCargo(iniciarCargo());
		EmpleadoACrear.setPension(iniciarPension());**/
		nombrePersona = (String) FacesContext.getCurrentInstance().getExternalContext().getSessionMap()
				.get("nombrePersona");
		EmpleadoLogin = (Empleado) FacesContext.getCurrentInstance().getExternalContext().getSessionMap()
				.get("EmpleadoLogin");
		listaEmpleados = cLogica.listarEmpleado();
		

	}

	public String guardarEmpleado() {
		EmpleadoACrear.setArl(iniciarArl());
		EmpleadoACrear.setEps(iniciarEps());
		EmpleadoACrear.setPension(iniciarPension());
		EmpleadoACrear.setCargo(iniciarCargo());
		EmpleadoACrear.getCargo().setDependencia(cmb.iniciarDependencia());
		String encript = DigestUtils.sha1Hex(EmpleadoACrear.getContrasena());
		
		EmpleadoACrear.setContrasena(encript);
		cLogica.createEmpleado(EmpleadoACrear);
		return "/login/loginU?faces-redirect=true";
	}
	
	public Arl iniciarArl() {
		arlACrear = new Arl();
		for (int i = 0; i < amb.getListaArl().size()-1; i++) {
			if (arlACrear.getNombre().equals(amb.getListaArl().get(i).getNombre())){
				arlACrear.setId(amb.getListaArl().get(i).getId());
				arlACrear.setNombre(amb.getListaArl().get(i).getNombre());
				return arlACrear;
			}
		}
		arlACrear.setId(amb.getListaArl().get(amb.getListaArl().size()-1).getId()+1);
		arlACrear.setNombre(arlACrear.getNombre());
		return arlACrear;
	}
	
	public ArlMB getAmb() {
		return amb;
	}

	public void setAmb(ArlMB amb) {
		this.amb = amb;
	}

	public EpsMB getEmb() {
		return emb;
	}

	public void setEmb(EpsMB emb) {
		this.emb = emb;
	}

	public PensionMB getPmb() {
		return pmb;
	}

	public void setPmb(PensionMB pmb) {
		this.pmb = pmb;
	}

	public CargoMB getCmb() {
		return cmb;
	}

	public void setCmb(CargoMB cmb) {
		this.cmb = cmb;
	}

	public Eps iniciarEps() {
		epsACrear = new Eps();
		for (int i = 0; i < emb.getListaEps().size()-1; i++) {
			if (epsACrear.getNombre().equals(emb.getListaEps().get(i).getNombre())){
				epsACrear.setId(emb.getListaEps().get(i).getId());
				epsACrear.setNombre(emb.getListaEps().get(i).getNombre());
				return epsACrear;
			}
		}
		epsACrear.setId(emb.getListaEps().get(emb.getListaEps().size()-1).getId()+1);
		epsACrear.setNombre(epsACrear.getNombre());
		return epsACrear;
	}
	
	public Pension iniciarPension() {
		PensionACrear = new Pension();
		for (int i = 0; i < pmb.getListaPension().size()-1; i++) {
			if (PensionACrear.getNombre().equals(pmb.getListaPension().get(i).getNombre())){
				PensionACrear.setId(pmb.getListaPension().get(i).getId());
				PensionACrear.setNombre(pmb.getListaPension().get(i).getNombre());
				return PensionACrear;
			}
		}
		PensionACrear.setId(pmb.getListaPension().get(pmb.getListaPension().size()-1).getId()+1);
		PensionACrear.setNombre(PensionACrear.getNombre());
		return PensionACrear;
	}
	
	public Cargo iniciarCargo() {
		CargoACrear = new Cargo();
		for (int i = 0; i < cmb.getListaCargo().size()-1; i++) {
			if (CargoACrear.getNombre().equals(cmb.getListaCargo().get(i).getNombre())){
				CargoACrear.setId(cmb.getListaCargo().get(i).getId());
				CargoACrear.setNombre(cmb.getListaCargo().get(i).getNombre());
				return CargoACrear;
			}
		}
		CargoACrear.setId(cmb.getListaCargo().get(cmb.getListaCargo().size()-1).getId()+1);
		CargoACrear.setNombre(CargoACrear.getNombre());
		return CargoACrear;
	}
	
	
	
	/**
	 * public void aplicar() { 
		 * aplicacion = new Aplicacion();
		 * aplicacion.setOferta(ofertaAplicar); aplicacion.setEmpleado(EmpleadoLogin);
		 * aLogica.createAplicacion(aplicacion); 
	 * }
	 **/

	public int calcularEdad() {
		LocalDate hoy = LocalDate.now();
		LocalDate ingreso = EmpleadoLogin.getFechaIngreso().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		int edad = (int) ChronoUnit.YEARS.between(ingreso, hoy);
		return edad;

	}

	public String borrarEmpleado() {
		EmpleadoAEliminar = EmpleadoLogin;
		cLogica.deleteEmpleado(EmpleadoAEliminar);

		return cerrarSesion();
	}

	public String actualizarEmpleado() {
		cLogica.updateEmpleado(EmpleadoLogin);
		EmpleadoLogin = cLogica.readLogin(EmpleadoLogin);
		FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("nombrePersona",
				EmpleadoLogin.getNombre());
		return "/pagUsr/pagPerfil?faces-redirect=true";
	}

	public String buscarEmpleado() {
		
		if (cLogica.readCedula(EmpleadoACrear) == null) {
			return guardarEmpleado();
		} else {
			FacesContext context = FacesContext.getCurrentInstance();
			context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "El usuario ya existe"));
			return "loginEmpleado";
		}
	}
	

	public String EmpleadoLogin() {
		String redir = "autenticacionFallida";
		try {

			String deencript = DigestUtils.sha1Hex(EmpleadoACrear.getContrasena());
			EmpleadoACrear.setContrasena(deencript);
			EmpleadoLogin = cLogica.readLogin(EmpleadoACrear);

			if (EmpleadoLogin != null) {
				FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("nombrePersona",
						EmpleadoLogin.getNombre());
				FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("EmpleadoLogin",
						EmpleadoLogin);

				nombrePersona = EmpleadoLogin.getNombre();
				redir = "/pagUsr/pagFeed";
			} else {
				FacesContext.getCurrentInstance().addMessage(null,
						new FacesMessage(FacesMessage.SEVERITY_WARN, "Aviso", "Credenciales incorrectas"));
			}
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Contacte al administrador"));
		}
		return redir;
	}

	public void enviarCorreo(String correo, int usuario, String contrasenia) {

		String correoEnvia = System.getenv().getOrDefault("CORREO_USUARIO", "");
		String contrasena = System.getenv().getOrDefault("CORREO_CLAVE", "");

		String destinatario = correo;
		String asunto = "Bienvenido a onDemand";
		String mensaje = "Tu travesía por nuestro mundo laboral acaba de iniciar"
				+ "\nGracias por confiar en nosotros, aqui esta el usuario y la contraseña que has creado en nuestro sistema"
				+ "\nUsuario: " + usuario + "\nContraseña: " + contrasenia + "\nGracias por confiar en nosotros.";

		Properties propiedad = new Properties();
		propiedad.setProperty("mail.smtp.host", "smtp.gmail.com");
		propiedad.setProperty("mail.smtp.starttls.enable", "true");
		propiedad.setProperty("mail.smtp.port", "587");
		propiedad.setProperty("mail.smtp.user", correoEnvia);
		propiedad.setProperty("mail.smtp.auth", "true");
		propiedad.setProperty("mail.smtp.clave", contrasena);

		Session sesion = Session.getDefaultInstance(propiedad, null);
		sesion.setDebug(true);

		try {

			BodyPart mail = new MimeBodyPart();
			mail.setText(mensaje);

			MimeMultipart m = new MimeMultipart();
			m.addBodyPart(mail);

			MimeMessage mensa = new MimeMessage(sesion);

			mensa.setFrom(new InternetAddress(correoEnvia));
			mensa.addRecipient(Message.RecipientType.TO, new InternetAddress(destinatario));
			mensa.setSubject(asunto);
			mensa.setContent(m);

			Transport t = sesion.getTransport("smtp");
			t.connect(correoEnvia, contrasena);
			t.sendMessage(mensa, mensa.getAllRecipients());
			t.close();

		} catch (AddressException ex) {

		} catch (MessagingException ex) {

		} catch (Exception ex) {

			ex.getMessage();
		}

	}

	

	public boolean verificarSesion() {

		boolean estado;

		if (FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get("EmpleadoLogin") == null) {
			estado = false;
		} else {
			estado = true;
		}
		return estado;
	}

	public String cerrarSesion() {
		FacesContext.getCurrentInstance().getExternalContext().invalidateSession();

		return "/principal/principal?faces-redirect=true";
	}

	public String inicioSesion() {
		System.out.println("Hola");
		return "/login/loginU?faces-redirect=true";
	}

	public String principal() {
		return "/principal/principal?faces-redirect=true";
	}

	public String crearUsuario() {
		return "/pagUsr/loginEmpleado?faces-redirect=true";
	}

	public String crearEmpresa() {
		return "/pagEmpresa/loginEmpresa?faces-redirect=true";
	}

	/**
	 * @return the EmpleadoACrear
	 */
	public Empleado getEmpleadoACrear() {
		EmpleadoACrear.setIdentificacion(listaEmpleados.get(listaEmpleados.size()-1).getIdentificacion()+1);
		return EmpleadoACrear;
	}

	/**
	 * @param EmpleadoACrear the EmpleadoACrear to set
	 */
	public void setEmpleadoACrear(Empleado EmpleadoACrear) {
		this.EmpleadoACrear = EmpleadoACrear;
	}

	public List<Empleado> getListaEmpleados() {
		return listaEmpleados;
	}

	public void setListaEmpleados(List<Empleado> listaEmpleados) {
		this.listaEmpleados = listaEmpleados;
	}

	/**
	 * @return the EmpleadoAModificar
	 */
	public Empleado getEmpleadoAModificar() {
		return EmpleadoAModificar;
	}

	/**
	 * @param EmpleadoAModificar the EmpleadoAModificar to set
	 */
	public void setEmpleadoAModificar(Empleado EmpleadoAModificar) {
		this.EmpleadoAModificar = EmpleadoAModificar;
	}

	/**
	 * @return the EmpleadoAEliminar
	 */
	public Empleado getEmpleadoAEliminar() {
		return EmpleadoAEliminar;
	}

	/**
	 * @param EmpleadoAEliminar the EmpleadoAEliminar to set
	 */
	public void setEmpleadoAEliminar(Empleado EmpleadoAEliminar) {
		this.EmpleadoAEliminar = EmpleadoAEliminar;
	}

	public Date getHoy() {
		return new Date();
	}

	public String getMensajeUsuario() {
		return mensajeUsuario;
	}

	public void setMensajeUsuario(String mensajeUsuario) {
		this.mensajeUsuario = mensajeUsuario;
	}

	public Empleado getEmpleadoLogin() {
		return EmpleadoLogin;
	}

	public void setEmpleadoLogin(Empleado EmpleadoLogin) {
		this.EmpleadoLogin = EmpleadoLogin;
	}

	/**
	 * @return the nombrePersona
	 */
	public String getNombrePersona() {
		return nombrePersona;
	}

	/**
	 * @param nombrePersona the nombrePersona to set
	 */
	public void setNombrePersona(String nombrePersona) {
		this.nombrePersona = nombrePersona;
	}

	/**
	 * @return the cLogica
	 */
	public EmpleadoLogica getcLogica() {
		return cLogica;
	}

	/**
	 * @param cLogica the cLogica to set
	 */
	public void setcLogica(EmpleadoLogica cLogica) {
		this.cLogica = cLogica;
	}

	public Oferta getOfertaAplicar() {
		return ofertaAplicar;
	}

	public void setOfertaAplicar(Oferta ofertaAplicar) {
		this.ofertaAplicar = ofertaAplicar;
	}

	public Aplicacion getAplicacion() {
		return aplicacion;
	}

	public void setAplicacion(Aplicacion aplicacion) {
		this.aplicacion = aplicacion;
	}
}
