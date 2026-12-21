package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.ConexionMySQL;
import ec.edu.esfot.instituto.modelos.Asignatura;
import java.sql.*;import java.util.*;

public class AsignaturaDAO {
    public List<Asignatura> consultarTodas() throws SQLException {
        List<Asignatura> lista=new ArrayList<>();
        try(Connection c=ConexionMySQL.conectar();PreparedStatement ps=c.prepareStatement("SELECT id,nombre,creditos FROM asignaturas ORDER BY nombre");ResultSet rs=ps.executeQuery()){
            while(rs.next())lista.add(new Asignatura(rs.getInt("id"),rs.getString("nombre"),rs.getInt("creditos")));
        }return lista;
    }
}