package tarea_15.vista;

import java.util.List;

import tarea_15.model.Alumnos;
import tarea_15.model.Grupo;

public interface Vista {
	Alumnos leerAlumno();

	void mostrar(List<Alumnos> alumnos);

	void mensaje(String msg);

	Grupo leerGrupo();

	int leerNia();

	String leerNombre();

	int menu();

	int leerIdGrupo();
	
	void mPG(List<Alumnos> alumnos);
	
}
