package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.dao.UsuarioDAO;
import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.fxml.FXML;import javafx.scene.control.*;import java.sql.SQLException;

public class LoginController extends BaseController {
    @FXML private TextField txtUsuario; @FXML private PasswordField txtContrasena; @FXML private Label lblMensaje;
    private final UsuarioDAO dao=new UsuarioDAO();
    @FXML private void ingresar(){String usuario=txtUsuario.getText().trim();String clave=txtContrasena.getText();if(usuario.isEmpty()||clave.isEmpty()){lblMensaje.setText("Ingrese usuario y contraseña.");return;}try{Usuario u=dao.autenticar(usuario,clave);if(u==null){lblMensaje.setText("Credenciales incorrectas.");return;}if(esProfesor(u))MenuProfesorController.usuarioActual=u;else MenuEstudianteController.usuarioActual=u;navegar(esProfesor(u)?"profesor-menu-view.fxml":"estudiante-menu-view.fxml","Sistema académico");}catch(SQLException e){lblMensaje.setText("No se pudo conectar con la base de datos.");}}
    @FXML private void limpiar(){txtUsuario.clear();txtContrasena.clear();lblMensaje.setText("");}
}