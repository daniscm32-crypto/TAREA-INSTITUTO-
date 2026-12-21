# Sistema académico ESFOT

Estudiante: Daniela Martínez

## Descripción
Aplicación de escritorio para autenticación de estudiantes y profesores, consulta de información académica y registro de calificaciones.

## Tecnologías
Java 21, JavaFX 21, FXML, Maven, JDBC, MySQL 8, Scene Builder y Git.

## Arquitectura
FXML → Controladores JavaFX → DAO → ConexionMySQL → MySQL. Los modelos representan estudiantes, asignaturas, usuarios y notas.

## Base de datos
Ejecutar `sql/instituto.sql` en phpMyAdmin sobre MySQL. El script crea la base `instituto`, cuatro tablas y datos ficticios de prueba.

## Configuración
La conexión predeterminada utiliza `localhost:3306`, usuario `root` y contraseña vacía. Se puede configurar sin modificar el código:

```bash
mvn javafx:run -Ddb.url="jdbc:mysql://localhost:3306/instituto?useSSL=false&serverTimezone=UTC" -Ddb.user="root" -Ddb.password="TU_CLAVE"
```

## Ejecución
Requiere JDK 21 y Maven. Desde la carpeta del proyecto ejecutar `mvn clean javafx:run`.

## Cuentas ficticias

| Perfil | Usuario | Contraseña |
|---|---|---|
| Estudiante | ana | ana123 |
| Estudiante | luis | luis123 |
| Estudiante | maria | maria123 |
| Estudiante | diego | diego123 |
| Estudiante | sofia | sofia123 |
| Estudiante | carlos | carlos123 |
| Estudiante | paula | paula123 |
| Estudiante | mateo | mateo123 |
| Profesor | profesor | profe123 |
| Profesor | profesor2 | profe456 |

## Pruebas
Verificar inicio de sesión de ambos perfiles, credenciales incorrectas, consultas, registro de notas entre 0 y 10, duplicados, cierre de sesión y persistencia al reiniciar. La base de datos impide duplicados mediante una restricción UNIQUE y limita calificaciones entre 0 y 10.

## Evidencias
Guardar capturas de ejecución y resultados de las pruebas en `capturas/`.
