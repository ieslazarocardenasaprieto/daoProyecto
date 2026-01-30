package tarea_15.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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
		
}
