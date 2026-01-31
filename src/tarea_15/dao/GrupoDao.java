package tarea_15.dao;

import java.sql.SQLException;

import tarea_15.model.Grupo;

public interface GrupoDao {
	int insertarGrupo(Grupo gr) throws SQLException;

	void leerGruposJSON();

	void guardarGruposJSON();
	
}
