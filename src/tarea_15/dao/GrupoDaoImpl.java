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

import org.json.JSONArray;
import org.json.JSONObject;

import tarea_15.model.Grupo;
import tarea_15.pool.MyDataSource;

public class GrupoDaoImpl implements GrupoDao{

	private static GrupoDaoImpl instance;
	
	static {
		instance = new GrupoDaoImpl();
	}
	
	private GrupoDaoImpl() {}
	
	public static GrupoDaoImpl getInstance() {
		return instance;
	}
	
	@Override
	public int insertarGrupo(Grupo gr) throws SQLException {
		// TODO Auto-generated method stub
		
		String sql = """		
					INSERT INTO grupos(id_grupo, nombre_grupo, ciclo, curso)
					VALUES(?,?,?,?)
				""";
		
		int result = 0;
		
		try (Connection conn = MyDataSource.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)){
			
			ps.setInt(1, gr.getId_grupo());
			ps.setString(2, gr.getNombre_grupo());
			ps.setString(3, gr.getCiclo());
			ps.setString(4, gr.getCurso());
			
			result = ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return result;
	}
	
	@Override
	public void guardarGruposJSON() {

	    String sql = "SELECT id, nombre FROM grupos";

	    try (Connection conn = MyDataSource.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        JSONArray gruposJSON = new JSONArray();

	        while (rs.next()) {
	            JSONObject gJ = new JSONObject();

	            gJ.put("id", rs.getInt("id"));
	            gJ.put("nombre", rs.getString("nombre"));

	            gruposJSON.put(gJ);
	        }

	        try (FileWriter fw = new FileWriter("grupos.json");
	             PrintWriter pw = new PrintWriter(fw)) {

	            pw.println(gruposJSON.toString(4));

	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	
	@Override
	public void leerGruposJSON() {

	    try {
	        String contenido = new String(
	            Files.readAllBytes(Paths.get("grupos.json")),
	            StandardCharsets.UTF_8
	        );

	        JSONArray gruposArray = new JSONArray(contenido);

	        String sql = "INSERT INTO grupos (id, nombre) VALUES (?, ?)";

	        try (Connection conn = MyDataSource.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            for (int i = 0; i < gruposArray.length(); i++) {

	                JSONObject g = gruposArray.getJSONObject(i);

	                ps.setInt(1, g.getInt("id"));
	                ps.setString(2, g.getString("nombre"));

	                ps.addBatch();
	            }

	            ps.executeBatch();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
		
}
