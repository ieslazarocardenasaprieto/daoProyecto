package tarea_15.main;


import java.sql.SQLException;

import tarea_15.controlador.Controller;
import tarea_15.dao.AlumnosDao;
import tarea_15.dao.AlumnosDaoImpl;
import tarea_15.dao.GrupoDaoImpl;
import tarea_15.dao.GrupoDao;
import tarea_15.vista.Vista;
import tarea_15.vista.VistaConsola;

public class App {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		testDao();
	}
	
	public static void testDao() throws SQLException {
		
		AlumnosDao daoA = AlumnosDaoImpl.getInstance();
		GrupoDao daoG = GrupoDaoImpl.getInstance();
		Vista vista = new VistaConsola();
		Controller controlador = new Controller(daoA, vista, daoG);
		controlador.ejecutar();
		
	}
	
}
