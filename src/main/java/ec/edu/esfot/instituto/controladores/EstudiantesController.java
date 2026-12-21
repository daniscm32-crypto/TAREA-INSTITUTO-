package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.dao.EstudianteDAO;import ec.edu.esfot.instituto.modelos.Estudiante;import javafx.collections.FXCollections;import javafx.fxml.FXML;import javafx.scene.control.*;import javafx.scene.control.cell.PropertyValueFactory;import java.sql.SQLException;

public class EstudiantesController extends BaseController {
    @FXML private TableView<Estudiante> tabla; @FXML private TableColumn<Estudiante,Integer> colId,colEdad; @FXML private TableColumn<Estudiante,String> colNombre,colApellido,colCarrera; @FXML private TableColumn<Estudiante,Double> colPromedio;
    @FXML private void initialize(){if(!esProfesor(MenuProfesorController.usuarioActual)){navegar("login-view.fxml","Inicio de sesión");return;}colId.setCellValueFactory(new PropertyValueFactory<>("id"));colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));colCarrera.setCellValueFactory(new PropertyValueFactory<>("carrera"));colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));colPromedio.setCellValueFactory(new PropertyValueFactory<>("promedio"));cargar();}
    private void cargar(){try{tabla.setItems(FXCollections.observableArrayList(new EstudianteDAO().consultarTodos()));}catch(SQLException e){alerta("No se pudieron consultar estudiantes.",Alert.AlertType.ERROR);}}
    @FXML private void volver(){navegar("profesor-menu-view.fxml","Menú profesor");}
}