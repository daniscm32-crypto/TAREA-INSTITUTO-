package ec.edu.esfot.instituto.modelos;

public class Nota {
    private int id; private int estudianteId; private int asignaturaId; private int profesorId; private double calificacion; private String estudiante; private String asignatura;
    public Nota(int id,int estudianteId,int asignaturaId,int profesorId,double calificacion,String estudiante,String asignatura){this.id=id;this.estudianteId=estudianteId;this.asignaturaId=asignaturaId;this.profesorId=profesorId;this.calificacion=calificacion;this.estudiante=estudiante;this.asignatura=asignatura;}
    public int getId(){return id;} public int getEstudianteId(){return estudianteId;} public int getAsignaturaId(){return asignaturaId;} public int getProfesorId(){return profesorId;} public double getCalificacion(){return calificacion;} public String getEstudiante(){return estudiante;} public String getAsignatura(){return asignatura;}
}