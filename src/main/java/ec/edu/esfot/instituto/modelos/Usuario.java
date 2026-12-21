package ec.edu.esfot.instituto.modelos;

public class Usuario {
    private int id; private String usuario; private String perfil; private Integer estudianteId;
    public Usuario(int id,String usuario,String perfil,Integer estudianteId){this.id=id;this.usuario=usuario;this.perfil=perfil;this.estudianteId=estudianteId;}
    public int getId(){return id;} public String getUsuario(){return usuario;} public String getPerfil(){return perfil;} public Integer getEstudianteId(){return estudianteId;}
}