package dbconfig;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

public class DBInitilize {
	protected Connection conn;
	protected PreparedStatement stmt;
	protected ResultSet rs;
	private FileInputStream fin;
	
	public DBInitilize() {
		try {
			File f =new File("");
			String rootpath = f.getAbsoluteFile()+"\\src\\main\\resources\\DBInitialize.properties";
            fin = new FileInputStream(rootpath);
            Properties p =new Properties();
            p.load(fin);
            Class.forName("com.mysql.cj.jdbc.Driver");
            String username = p.getProperty("username");
            String password =p.getProperty("password");
            String url =p.getProperty("url");
            String driver = p.getProperty("driver");
            
            conn = DriverManager.getConnection(url,username,password);
            
		}catch (Exception e) {
			System.out.println("Error is "+e);
		}
	}
	public static void main(String[] args) {
		new DBInitilize();
	}

}
