package tarea_15.pool;

import java.sql.Connection;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class MyDataSource {
	
		private static HikariConfig config = new HikariConfig();
		private static HikariDataSource ds;
		
		static {
			
			config.setJdbcUrl("jdbc:mysql://localhost/alumnosalejandroprieto");
			config.setUsername("root");
			config.setPassword("1234");
			
			config.setMaximumPoolSize(10);
			config.addDataSourceProperty("cachePrepStmts", "true");
	        config.addDataSourceProperty("prepStmtCacheSize", "250");
	        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
			
			ds = new HikariDataSource(config);
			
			
		}
		
		public static Connection getConnection() throws SQLException {
			return ds.getConnection();
		}
		
		private MyDataSource(){}
}
