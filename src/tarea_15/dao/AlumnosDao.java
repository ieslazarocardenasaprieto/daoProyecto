package tarea_15.dao;

import java.sql.SQLException;
import java.util.List;
import tarea_15.model.Alumnos;

public interface AlumnosDao {

	int insertarAlumno(Alumnos al) throws SQLException;

	List<Alumnos> mostrarAlumnos() throws SQLException;

	int modificarNombre(int nia, String nombre) throws SQLException;

	void guardarAlumnosJSON();

	void leerAlumnosJSON();

	int eliminarAlumnosPorGrupo(int idGrupo) throws SQLException;

	int eliminarAlumno(int nia) throws SQLException;
	
	List<Alumnos> mPG(int nia)throws SQLException;
}
