package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.scene.control.Alert;

public class BaseController {
    protected void alerta(String mensaje,Alert.AlertType tipo){Alert a=new Alert(tipo);a.setHeaderText(null);a.setContentText(mensaje);a.showAndWait();}
    protected void navegar(String fxml,String titulo){try{HelloApplication.mostrar(fxml,titulo);}catch(Exception e){alerta("No se pudo abrir la pantalla: "+e.getMessage(),Alert.AlertType.ERROR);}}
    protected boolean esProfesor(Usuario u){return u!=null&&"PROFESOR".equals(u.getPerfil());}
}