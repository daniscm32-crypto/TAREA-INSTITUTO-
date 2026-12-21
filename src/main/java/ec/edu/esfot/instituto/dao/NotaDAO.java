package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.ConexionMySQL;
import ec.edu.esfot.instituto.modelos.*;
import java.sql.*;import java.util.*;

public class NotaDAO {
    public List<Nota> consultarPorEstudiante(int estudianteId) throws SQLException {
        List<Nota> lista=new ArrayList<>();
        String sql="SELECT n.id,n.estudiante_id,n.asignatura_id,n.profesor_id,n.calificacion,e.nombre,e.apellido,a.nombre AS asignatura FROM notas n JOIN estudiantes e ON e.id=n.estudiante_id JOIN asignaturas a ON a.id=n.asignatura_id WHERE n.estudiante_id=? ORDER BY a.nombre";
        try(Connection c=ConexionMySQL.conectar();PreparedStatement ps=c.prepareStatement(sql)){ps.setInt(1,estudianteId);try(ResultSet rs=ps.executeQuery()){while(rs.next())lista.add(mapear(rs));}}return lista;
    }
    public List<Nota> consultarTodas() throws SQLException {
        List<Nota> lista=new ArrayList<>();
        String sql="SELECT n.id,n.estudiante_id,n.asignatura_id,n.profesor_id,n.calificacion,e.nombre,e.apellido,a.nombre AS asignatura FROM notas n JOIN estudiantes e ON e.id=n.estudiante_id JOIN asignaturas a ON a.id=n.asignatura_id ORDER BY e.apellido,a.nombre";
        try(Connection c=ConexionMySQL.conectar();PreparedStatement ps=c.prepareStatement(sql);ResultSet rs=ps.executeQuery()){while(rs.next())lista.add(mapear(rs));}return lista;
    }
    private Nota mapear(ResultSet rs)throws SQLException{return new Nota(rs.getInt("id"),rs.getInt("estudiante_id"),rs.getInt("asignatura_id"),rs.getInt("profesor_id"),rs.getDouble("calificacion"),rs.getString("nombre")+" "+rs.getString("apellido"),rs.getString("asignatura"));}
    public void registrar(int estudianteId,int asignaturaId,int profesorId,double calificacion)throws SQLException{
        if(!Double.isFinite(calificacion)||calificacion<0||calificacion>10)throw new IllegalArgumentException("La calificación debe estar entre 0 y 10.");
        String permiso="SELECT perfil FROM usuarios WHERE id=?";
        try(Connection c=ConexionMySQL.conectar();PreparedStatement p=c.prepareStatement(permiso)){p.setInt(1,profesorId);try(ResultSet r=p.executeQuery()){if(!r.next()||!"PROFESOR".equals(r.getString(1)))throw new SecurityException("Solo un profesor puede registrar calificaciones.");}}
        String sql="INSERT INTO notas(estudiante_id,asignatura_id,profesor_id,calificacion) VALUES(?,?,?,?)";
        try(Connection c=ConexionMySQL.conectar();PreparedStatement ps=c.prepareStatement(sql)){ps.setInt(1,estudianteId);ps.setInt(2,asignaturaId);ps.setInt(3,profesorId);ps.setDouble(4,calificacion);ps.executeUpdate();}
    }
}