package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.modelos.Usuario;import javafx.fxml.FXML;import javafx.scene.control.Label;

public class MenuEstudianteController extends BaseController {
    public static Usuario usuarioActual;
    @FXML private Label lblBienvenida;
    @FXML private void initialize(){if(usuarioActual==null||!"ESTUDIANTE".equals(usuarioActual.getPerfil())){cerrarSesion();return;}lblBienvenida.setText("Bienvenido/a, "+usuarioActual.getUsuario()+" | Perfil: ESTUDIANTE");}
    @FXML private void consultarNotas(){if(usuarioActual==null||usuarioActual.getEstudianteId()==null){alerta("Sesión no válida.",javafx.scene.control.Alert.AlertType.ERROR);return;}NotasController.estudianteId=usuarioActual.getEstudianteId();NotasController.modoEstudiante=true;navegar("notas-view.fxml","Mis calificaciones");}
    @FXML private void cerrarSesion(){usuarioActual=null;navegar("login-view.fxml","Inicio de sesión");}
}