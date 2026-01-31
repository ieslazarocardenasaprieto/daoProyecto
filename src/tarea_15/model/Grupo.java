package tarea_15.model;

public class Grupo {
	private int id_grupo;
	private String nombre_grupo;
	private String ciclo;
	private String curso;

	public Grupo(int id_grupo, String nombre_grupo, String ciclo, String curso) {
		super();
		this.id_grupo = id_grupo;
		this.nombre_grupo = nombre_grupo;
		this.ciclo = ciclo;
		this.curso = curso;
	}

	public int getId_grupo() {
		return id_grupo;
	}

	public void setId_grupo(int id_grupo) {
		this.id_grupo = id_grupo;
	}

	public String getNombre_grupo() {
		return nombre_grupo;
	}

	public void setNombre_grupo(String nombre_grupo) {
		this.nombre_grupo = nombre_grupo;
	}

	public String getCiclo() {
		return ciclo;
	}

	public void setCiclo(String ciclo) {
		this.ciclo = ciclo;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

}
