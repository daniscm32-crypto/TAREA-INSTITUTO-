package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.modelos.Usuario;import javafx.fxml.FXML;

public class MenuProfesorController extends BaseController {
    public static Usuario usuarioActual;
    @FXML private void initialize(){if(!esProfesor(usuarioActual))cerrarSesion();}
    @FXML private void estudiantes(){navegar("estudiantes-view.fxml","Estudiantes");}
    @FXML private void asignaturas(){navegar("asignaturas-view.fxml","Asignaturas");}
    @FXML private void registrar(){navegar("registrar-nota-view.fxml","Registrar calificación");}
    @FXML private void notas(){NotasController.modoEstudiante=false;navegar("notas-view.fxml","Todas las calificaciones");}
    @FXML private void cerrarSesion(){usuarioActual=null;navegar("login-view.fxml","Inicio de sesión");}
}