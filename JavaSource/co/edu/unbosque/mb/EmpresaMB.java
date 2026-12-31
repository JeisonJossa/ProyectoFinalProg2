package co.edu.unbosque.mb;

import java.util.Date;

import java.util.List;
import java.util.Properties;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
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
import co.edu.unbosque.logica.EmpresaLogica;
import co.edu.unbosque.model.Aplicacion;
import co.edu.unbosque.model.Empleado;
import co.edu.unbosque.model.Empresa;

@ManagedBean
@ViewScoped
public class EmpresaMB {

	private List<Empresa> listaEmpresa;
	private EmpresaLogica eLogica;
	private Empresa empresaACrear;
	private Empresa empresaAModificar;
	private Empresa empresaAEliminar;
	private String mensajeUsuario = "";
	private Empresa empresaLogin;
	private String nombreEmpresa;

	private Empleado EmpleadoAElegir;

	public EmpresaMB() {

		eLogica = new EmpresaLogica();
		empresaACrear = new Empresa();
		nombreEmpresa = (String) FacesContext.getCurrentInstance().getExternalContext().getSessionMap()
				.get("nombreEmpresa");
		empresaLogin = (Empresa) FacesContext.getCurrentInstance().getExternalContext().getSessionMap()
				.get("empresaLogin");
	}

	public String guardarEmpresa() {
		enviarCorreo(empresaACrear.getCorreo(), empresaACrear.getId(), empresaACrear.getContrasenia());
		String encript = DigestUtils.sha1Hex(empresaACrear.getContrasenia());
		empresaACrear.setContrasenia(encript);
		eLogica.createEmpresa(empresaACrear);
		return "/login/loginE?faces-redirect=true";
	}

	public String borrarEmpresa() {
		empresaAEliminar = empresaLogin;
		eLogica.deleteEmpresa(empresaAEliminar);

		return cerrarSesion();
	}

	public String actualizarEmpresa() {
		eLogica.updateEmpresa(empresaLogin);
		empresaLogin = eLogica.readLogin(empresaLogin);
		FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("nombreEmpresa",
				empresaLogin.getNombre());
		return "/pagEmpresa/pagPerfil?faces-redirect=true";
	}

	public String buscarEmpresa() {
		if (eLogica.readMail(empresaACrear) == null) {
			if (eLogica.readNit(empresaACrear) == null) {
				return guardarEmpresa();
			} else {
				FacesContext context = FacesContext.getCurrentInstance();
				context.addMessage(null,
						new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "La empresa ya existe"));

			}
		} else {
			FacesContext context = FacesContext.getCurrentInstance();
			context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "El nombre ya existe"));

		}
		return "loginEmpresa";

	}

	public String empresaLogin() {
		String redir = "autenticacionFallida";
		try {

			String deencript = DigestUtils.sha1Hex(empresaACrear.getContrasenia());
			empresaACrear.setContrasenia(deencript);
			empresaLogin = eLogica.readLogin(empresaACrear);

			if (empresaLogin != null) {
				FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("nombreEmpresa",
						empresaLogin.getNombre());
				FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("empresaLogin",
						empresaLogin);

				nombreEmpresa = empresaLogin.getNombre();
				redir = "/pagEmpresa/pagFeed";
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

		if (FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get("empresaLogin") == null) {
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
		return "/login/loginE?faces-redirect=true";
	}

	public String crearUsuario() {
		return "/pagUsr/loginEmpleado?faces-redirect=true";
	}

	public String crearEmpresa() {
		return "/pagEmpresa/loginEmpresa?faces-redirect=true";
	}

	/**
	 * @return the empresaACrear
	 */
	public Empresa getEmpresaACrear() {
		return empresaACrear;
	}

	/**
	 * @param empresaACrear the empresaACrear to set
	 */
	public void setEmpresaACrear(Empresa empresaACrear) {
		this.empresaACrear = empresaACrear;
	}

	public List<Empresa> getListaEmpresas() {
		return listaEmpresa;
	}

	public void setListaEmpresas(List<Empresa> listaEmpresas) {
		this.listaEmpresa = listaEmpresas;
	}

	/**
	 * @return the empresaAModificar
	 */
	public Empresa getEmpresaAModificar() {
		return empresaAModificar;
	}

	/**
	 * @param empresaAModificar the empresaAModificar to set
	 */
	public void setEmpresaAModificar(Empresa empresaAModificar) {
		this.empresaAModificar = empresaAModificar;
	}

	/**
	 * @return the empresaAEliminar
	 */
	public Empresa getEmpresaAEliminar() {
		return empresaAEliminar;
	}

	/**
	 * @param empresaAEliminar the empresaAEliminar to set
	 */
	public void setEmpresaAEliminar(Empresa empresaAEliminar) {
		this.empresaAEliminar = empresaAEliminar;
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

	public Empresa getEmpresaLogin() {
		return empresaLogin;
	}

	public void setEmpresaLogin(Empresa empresaLogin) {
		this.empresaLogin = empresaLogin;
	}

	/**
	 * @return the nombreEmpresa
	 */
	public String getNombreEmpresa() {
		return nombreEmpresa;
	}

	/**
	 * @param nombreEmpresa the nombreEmpresa to set
	 */
	public void setNombreEmpresa(String nombreEmpresa) {
		this.nombreEmpresa = nombreEmpresa;
	}

	/**
	 * @return the cLogica
	 */
	public EmpresaLogica geteLogica() {
		return eLogica;
	}

	/**
	 * @param cLogica the cLogica to set
	 */
	public void setcLogica(EmpresaLogica eLogica) {
		this.eLogica = eLogica;
	}

	public Empleado getEmpleadoAElegir() {
		return EmpleadoAElegir;
	}

	public void setEmpleadoAElegir(Empleado EmpleadoAElegir) {
		this.EmpleadoAElegir = EmpleadoAElegir;
	}

}
