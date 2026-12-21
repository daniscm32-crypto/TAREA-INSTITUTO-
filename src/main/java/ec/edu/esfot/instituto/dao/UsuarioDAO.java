package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.ConexionMySQL;
import ec.edu.esfot.instituto.modelos.Usuario;
import java.sql.*;

public class UsuarioDAO {
    public Usuario autenticar(String usuario,String contrasena) throws SQLException {
        String sql="SELECT id, usuario, perfil, estudiante_id FROM usuarios WHERE usuario=? AND contrasena=SHA2(?,256)";
        try(Connection c=ConexionMySQL.conectar();PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,usuario);ps.setString(2,contrasena);
            try(ResultSet rs=ps.executeQuery()) { if(rs.next()){int estudiante=rs.getInt("estudiante_id");Integer eid=rs.wasNull()?null:estudiante;return new Usuario(rs.getInt("id"),rs.getString("usuario"),rs.getString("perfil"),eid);} }
        }
        return null;
    }
}