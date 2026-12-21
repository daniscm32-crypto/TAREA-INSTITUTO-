package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.dao.NotaDAO;import ec.edu.esfot.instituto.modelos.Nota;import javafx.collections.FXCollections;import javafx.fxml.FXML;import javafx.scene.control.*;import javafx.scene.control.cell.PropertyValueFactory;import java.sql.SQLException;

public class NotasController extends BaseController {
    public static boolean modoEstudiante; public static Integer estudianteId;
    @FXML private TableView<Nota> tabla; @FXML private TableColumn<Nota,String> colEstudiante,colAsignatura; @FXML private TableColumn<Nota,Double> colCalificacion;
    @FXML private void initialize(){colEstudiante.setCellValueFactory(new PropertyValueFactory<>("estudiante"));colAsignatura.setCellValueFactory(new PropertyValueFactory<>("asignatura"));colCalificacion.setCellValueFactory(new PropertyValueFactory<>("calificacion"));try{NotaDAO dao=new NotaDAO();if(modoEstudiante){if(MenuEstudianteController.usuarioActual==null||estudianteId==null||!"ESTUDIANTE".equals(MenuEstudianteController.usuarioActual.getPerfil())){navegar("login-view.fxml","Inicio de sesión");return;}tabla.setItems(FXCollections.observableArrayList(dao.consultarPorEstudiante(estudianteId)));}else{if(!esProfesor(MenuProfesorController.usuarioActual)){navegar("login-view.fxml","Inicio de sesión");return;}tabla.setItems(FXCollections.observableArrayList(dao.consultarTodas()));}}catch(SQLException e){alerta("No se pudieron consultar las calificaciones.",Alert.AlertType.ERROR);}}
    @FXML private void volver(){if(modoEstudiante)navegar("estudiante-menu-view.fxml","Menú estudiante");else navegar("profesor-menu-view.fxml","Menú profesor");}
}