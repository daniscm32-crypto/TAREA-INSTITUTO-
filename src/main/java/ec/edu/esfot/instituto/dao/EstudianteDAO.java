package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.ConexionMySQL;
import ec.edu.esfot.instituto.modelos.Estudiante;
import java.sql.*;import java.util.*;

public class EstudianteDAO {
    public List<Estudiante> consultarTodos() throws SQLException {
        List<Estudiante> lista=new ArrayList<>();
        String sql="SELECT id,nombre,apellido,carrera,edad,promedio FROM estudiantes ORDER BY apellido,nombre";
        try(Connection c=ConexionMySQL.conectar();PreparedStatement ps=c.prepareStatement(sql);ResultSet rs=ps.executeQuery()){
            while(rs.next())lista.add(new Estudiante(rs.getInt("id"),rs.getString("nombre"),rs.getString("apellido"),rs.getString("carrera"),rs.getInt("edad"),rs.getDouble("promedio")));
        }return lista;
    }
}