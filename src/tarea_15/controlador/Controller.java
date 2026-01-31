package tarea_15.controlador;

import java.sql.SQLException;

import tarea_15.dao.AlumnosDao;
import tarea_15.dao.GrupoDao;
import tarea_15.model.Alumnos;
import tarea_15.model.Grupo;
import tarea_15.vista.Vista;

public class Controller {

	private AlumnosDao daoA;
	private Vista vista;
	private GrupoDao daoG;
	
	public Controller(AlumnosDao daoA, Vista vista, GrupoDao daoG) {
		super();
		this.daoA = daoA;
		this.vista = vista;
		this.daoG = daoG;
	}
	
	public void ejecutar() throws SQLException {
		//insertarAlumno();
		//insertarGrupo();
		mostrarAlumnos();
		//modificarNombre();
		//mostrar();
		guardarAlumnosJson();

	}
	
	public void menu() throws SQLException {
		
		int opcion = 21;
		
		do{
			opcion = vista.menu();
			 
			switch(opcion) {
		    case 1:
		    	insertarAlumno();
		        break;
		    case 2:
		        insertarGrupo();
		        break;
		    case 3:
		        mostrarAlumnos();
		        break;
		    case 4:
		        guardarAlumnosJson();
		        break;
		    case 5:
		    	
		        break;
		    case 6:
		        modificarNombre();
		        break;
		    case 7:
		       
		        break;
		    case 8:
		       
		        break;
		    case 9:
		        //guardarJSON();
		        break;
		    case 10:
		        
		        break;
		    case 11:
		        System.out.println("Saliendo");
		        break;
                
             
            default:
                System.out.println("Opción no válida");
        }

		}while(opcion != 0 );
	}
		
	public void insertarAlumno() throws SQLException {
		Alumnos a = vista.leerAlumno();
		daoA.insertarAlumno(a);
		vista.mensaje("Se ha insertado correctamente");
	}
	
	public void mostrarAlumnos() throws SQLException {
		vista.mensaje("Lista alumnos: \n");
		vista.mostrar(daoA.mostrarAlumnos());
	}
	
	public void insertarGrupo() throws SQLException {
		Grupo g = vista.leerGrupo();
		daoG.insertarGrupo(g);
		vista.mensaje("Se ha creado el grupo de manera correcta");
	}
	
	public void modificarNombre() throws SQLException {
		int nia = vista.leerNia();
		String nombre = vista.leerNombre();		
		daoA.modificarNombre(nia, nombre);
		vista.mensaje("\n Se modifico el nombre correctamente");
	}
	
	public void guardarAlumnosJson() throws SQLException{
		daoA.guardarAlumnosJSON();
		vista.mensaje("\n Se guardaron los alumnos en un JSON");
	}
	
	public void leerAlumnosJson() throws SQLException{
		daoA.leerAlumnosJSON();
		vista.mensaje("\n Se leyo el JSON y se guardaron los resultados en la Base de Datos  ");
	}
	
	// 7. Eliminar alumno por NIA
	public void eliminarAlumno() throws SQLException {
	    int nia = vista.leerNia();
	    daoA.eliminarAlumno(nia);
	    vista.mensaje("Alumno eliminado correctamente");
	}

	// 8. Eliminar alumnos de un grupo
	public void eliminarAlumnosGrupo() throws SQLException {
	    int id = vista.leerIdGrupo();
	    daoA.eliminarAlumnosPorGrupo(id);
	    vista.mensaje("Alumnos del grupo eliminados");
	}

	// 9. Guardar grupos en JSON
	public void guardarGruposJson() throws SQLException {
	    daoG.guardarGruposJSON();
	    vista.mensaje("Grupos guardados en JSON");
	}

	// 10. Leer grupos desde JSON
	public void leerGruposJson() throws SQLException {
	    daoG.leerGruposJSON();
	    vista.mensaje("Grupos leídos desde JSON y guardados en BD");
	}
	
}
