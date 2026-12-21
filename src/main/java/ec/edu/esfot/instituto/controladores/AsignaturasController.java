package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.dao.AsignaturaDAO;import ec.edu.esfot.instituto.modelos.Asignatura;import javafx.collections.FXCollections;import javafx.fxml.FXML;import javafx.scene.control.*;import javafx.scene.control.cell.PropertyValueFactory;import java.sql.SQLException;

public class AsignaturasController extends BaseController {
    @FXML private TableView<Asignatura> tabla; @FXML private TableColumn<Asignatura,Integer> colId,colCreditos; @FXML private TableColumn<Asignatura,String> colNombre;
    @FXML private void initialize(){if(!esProfesor(MenuProfesorController.usuarioActual)){navegar("login-view.fxml","Inicio de sesión");return;}colId.setCellValueFactory(new PropertyValueFactory<>("id"));colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));colCreditos.setCellValueFactory(new PropertyValueFactory<>("creditos"));try{tabla.setItems(FXCollections.observableArrayList(new AsignaturaDAO().consultarTodas()));}catch(SQLException e){alerta("No se pudieron consultar asignaturas.",Alert.AlertType.ERROR);}}
    @FXML private void volver(){navegar("profesor-menu-view.fxml","Menú profesor");}
}