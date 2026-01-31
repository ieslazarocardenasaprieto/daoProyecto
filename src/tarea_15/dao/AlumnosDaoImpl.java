package tarea_15.dao;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

import tarea_15.model.Alumnos;
import tarea_15.pool.MyDataSource;

public class AlumnosDaoImpl implements AlumnosDao {

	static PrintWriter pw;
	static FileWriter fw;

	private static AlumnosDaoImpl instance;
	
	private static final Logger logger = LogManager.getLogger(AlumnosDaoImpl.class);
	
	static {
		instance = new AlumnosDaoImpl();
	}

	private AlumnosDaoImpl() {
	}

	public static AlumnosDaoImpl getInstance() {
		return instance;
	}

	@Override
	public int insertarAlumno(Alumnos al) throws SQLException {
		// TODO Auto-generated method stub

		String sql = """
					INSERT INTO alumnos2(nia, nombre, apellidos, genero, fecha_nacimiento, grupo_id)
					VALUES (?, ?, ?, ?, ?, ?)
				""";

		int result = 0;

		try (Connection conn = MyDataSource.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			// hola
			ps.setInt(1, al.getNia());
			ps.setString(2, al.getNombre());
			ps.setString(3, al.getApellidos());
			ps.setString(4, al.getGenero());
			ps.setDate(5, java.sql.Date.valueOf(al.getFechaNacimiento()));
			ps.setInt(6, al.getGrupo());

			result = ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public List<Alumnos> mostrarAlumnos() throws SQLException {
		// TODO Auto-generated method stub

		String sql = "SELECT nia, nombre, apellidos, genero, fecha_nacimiento, grupo_id FROM alumnos2;";

		List<Alumnos> result = new ArrayList<>();

		try (Connection conn = MyDataSource.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			Alumnos a;

			while (rs.next()) {
				a = new Alumnos(rs.getInt("nia"), rs.getString("nombre"), rs.getString("apellidos"),
						rs.getString("genero"), rs.getDate("fecha_nacimiento").toLocalDate(), rs.getInt("grupo_id"));

				result.add(a);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return result;

	}

	@Override
	public int modificarNombre(int nia, String nombre) throws SQLException {
		// TODO Auto-generated method stub

		String sql = "UPDATE alumnos2 SET nombre = ? WHERE nia = ?";

		int result = 0;

		try (Connection conn = MyDataSource.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, nombre);
			ps.setInt(2, nia);

			result = ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public void guardarAlumnosJSON() {
		// TODO Auto-generated method stub

		String sql = """
					SELECT nia, nombre, apellidos, genero, fecha_nacimiento, grupo_id from alumnos2
				""";

		try (Connection conn = MyDataSource.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			JSONArray AlumnosJSON = new JSONArray();

			while (rs.next()) {
				JSONObject aJ = new JSONObject();
				aJ.put("nia", rs.getString("nia"));
				aJ.put("nombre", rs.getString("nombre"));
				aJ.put("apellidos", rs.getString("apellidos"));
				aJ.put("genero", rs.getString("genero"));
				aJ.put("fecha_nacimiento", rs.getString("fecha_nacimiento"));
				aJ.put("grupo_id", rs.getString("grupo_id"));

				AlumnosJSON.put(aJ);
			}

			try {
				fw = new FileWriter("alumnos.json");
				pw = new PrintWriter(fw);
				pw.println(AlumnosJSON.toString(4));
				pw.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void leerAlumnosJSON() {
		// TODO Auto-generated method stub

		// SQL para insertar
		String sql = """
				INSERT INTO alumnos2 (nia, nombre, apellidos, genero, fecha_nacimiento, grupo_id)
				VALUES (?, ?, ?, ?, ?, ?)
				""";

		// Nombre del archivo JSON
		String archivoJSON = "alumnos.json";

		try {

			// Leer el archivo completo
			String contenido = new String(Files.readAllBytes(Paths.get(archivoJSON)), StandardCharsets.UTF_8);

			// Convertir a JSONArray
			JSONArray alumnosArray = new JSONArray(contenido);

			try (Connection conn = MyDataSource.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

				for (int i = 0; i < alumnosArray.length(); i++) {

					JSONObject aJ = alumnosArray.getJSONObject(i);
					ps.setString(1, aJ.getString("nia"));
					ps.setString(2, aJ.getString("nombre"));
					ps.setString(3, aJ.getString("apellidos"));
					ps.setString(4, aJ.getString("genero"));
					ps.setDate(5, java.sql.Date.valueOf(aJ.getString("fecha_nacimiento"))); // si es DATE en la BD,
																							// puede requerir conversión
					ps.setInt(6, aJ.getInt("grupo_id"));

					ps.addBatch();
				}
				ps.executeBatch();

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public int eliminarAlumno(int nia) throws SQLException {

		String sql = "DELETE FROM alumnos2 WHERE nia = ?";

		int result = 0;

		try (Connection conn = MyDataSource.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, nia);

			result = ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public int eliminarAlumnosPorGrupo(int idGrupo) throws SQLException {

		String sql = "DELETE FROM alumnos2 WHERE grupo_id = ?";

		int result = 0;

		try (Connection conn = MyDataSource.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, idGrupo);

			result = ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public List<Alumnos> mPG(int id) throws SQLException {
		// TODO Auto-generated method stub
		List<Alumnos> lista = new ArrayList<>();
		String sql = "SELECT * from alumnos2 WHERE grupo_id = ?";
		
		try (Connection conn = MyDataSource.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)){
			
			ps.setInt(1, id);
			
			
			
			try (ResultSet rs = ps.executeQuery();){
				
				while (rs.next()) {
					Alumnos	a = new Alumnos(rs.getInt("nia"), rs.getString("nombre"), rs.getString("apellidos"),
							rs.getString("genero"), rs.getDate("fecha_nacimiento").toLocalDate(), rs.getInt("grupo_id"));

					lista.add(a);
				}
				
				logger.info("LOGGER FUNCIONA");
				
			} catch (Exception e) {
				logger.error("no conecta con la base de adatos ", e);
				e.printStackTrace();
			}
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lista;
		
	}

}
