package in.co.rays.proj04.util;

import java.sql.Connection;
import java.util.ResourceBundle;

import javax.swing.ComboBoxEditor;

import com.mchange.v2.c3p0.ComboPooledDataSource;

public final class JDBCDataSource {
	
	private static JDBCDataSource jdbc = null;
	private static ComboPooledDataSource cpds = null;
	private static ResourceBundle rb = ResourceBundle.getBundle("in.co.rays.proj04.bundle.System");
	
	
	private  JDBCDataSource() {
		// TODO Auto-generated constructor stub
		cpds = new ComboPooledDataSource();
		
		try {
			
			cpds.setDriverClass(rb.getString("driver"));
			cpds.setJdbcUrl(rb.getString("url"));
			cpds.setUser(rb.getString("username"));
			cpds.setPassword(rb.getString("password"));
			cpds.setMaxPoolSize(30);
			cpds.setMinPoolSize(5);
			cpds.setAcquireIncrement(5);
			cpds.setInitialPoolSize(5);
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	private static JDBCDataSource getInstance() {
		
		if (jdbc == null) {
			jdbc = new JDBCDataSource();
			return jdbc;
		}
		return null;
		
	}
	
	public static Connection getConnection() {
		
		try {
			
			return getInstance().cpds.getConnection();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return null;
		
	}
	
	
	public static void closeConnection(Connection conn) {
		
		if (conn != null) {
			try {
				conn.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	public static void trnRollBack(Connection conn) {
		if (conn != null) {
			try {
				conn.rollback();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	

}
