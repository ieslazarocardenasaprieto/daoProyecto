package tarea_15.vista;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import tarea_15.model.Alumnos;
import tarea_15.model.Grupo;

public class VistaConsola implements Vista {
	static Scanner sc = new Scanner(System.in);

	@Override
	public Alumnos leerAlumno() {
		// TODO Auto-generated method stub

		System.out.print("Introduce NIA: ");
		int nia = sc.nextInt();
		sc.nextLine();

		System.out.print("Introduce nombre: ");
		String nombre = sc.nextLine();

		System.out.print("Introduce apellidos: ");
		String apellidos = sc.nextLine();

		System.out.print("Introduce género: ");
		String genero = sc.nextLine();

		System.out.print("Introduce fecha de nacimiento (YYYY-MM-DD): ");
		String fechaStr = sc.nextLine();
		LocalDate fecha = LocalDate.parse(fechaStr);

		System.out.print("Introduce el id del grupo: ");
		int id_grupo = sc.nextInt();
		sc.nextLine();

		Alumnos a = new Alumnos(nia, nombre, apellidos, genero, fecha, id_grupo);

		return a;
	}

	@Override
	public void mensaje(String msg) {
		// TODO Auto-generated method stub
		System.out.println(msg);
	}

	@Override
	public void mostrar(List<Alumnos> alumnos) {
		// TODO Auto-generated method stub
		for (Alumnos al : alumnos) {
			System.out.println(al.getNombre());
		}
	}

	@Override
	public Grupo leerGrupo() {
		// TODO Auto-generated method stub

		System.out.println("\n Introduce Id: ");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.println("Introduce nombre del grupo : ");
		String nombre = sc.nextLine();

		System.out.println("Introduce ciclo: ");
		String ciclo = sc.nextLine();

		System.out.println("Introduce curso: ");
		String curso = sc.nextLine();

		Grupo g = new Grupo(id, nombre, ciclo, curso);

		return g;
	}

	@Override
	public String leerNombre() {
		// TODO Auto-generated method stub
		System.out.println("Introduce el nuevo nombre para el alumno: ");
		String nombre = sc.nextLine();
		return nombre;
	}

	@Override
	public int leerNia() {
		// TODO Auto-generated method stub
		System.out.println("Introduce el nia del alumno que quieres modificar");
		int nia = sc.nextInt();
		sc.nextLine();
		return nia;
	}

	@Override
	public int leerIdGrupo() {
		System.out.print("Introduce ID del grupo: ");
		int id = sc.nextInt();
		sc.nextLine();
		return id;
	}

	@Override
	public void mPG(List<Alumnos> alumnos) {
		// TODO Auto-generated method stub
		for (Alumnos al : alumnos) {
			System.out.println("Nombre: "+al.getNombre()+" Apellidos: "+al.getApellidos()+" id grupo: "+al.getGrupo());
		}
	}
	
	
	
	@Override
	public int menu() {

		System.out.println("\n--- MENÚ DE GESTIÓN DE ALUMNOS ---");
		System.out.println("1. Insertar un nuevo alumno");
		System.out.println("2. Insertar un nuevo grupo");
		System.out.println("3. Mostrar todos los alumnos");
		System.out.println("4. Guardar alumnos en fichero JSON");
		System.out.println("5. Leer alumnos de fichero JSON y guardarlos en la BD");
		System.out.println("6. Modificar el nombre de un alumno (por NIA)");
		System.out.println("7. Eliminar alumno por NIA");
		System.out.println("8. Eliminar alumnos de un grupo");
		System.out.println("9. Guardar todos los grupos en JSON");
		System.out.println("10. Leer grupos desde JSON y guardarlos en BD");
		System.out.println("11. Salir");
		System.out.print("Elige una opción: ");
		int opcion = sc.nextInt();
		sc.nextLine();

		return opcion;
	}

	
}
