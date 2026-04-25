package studentAttendanceSystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection connect() {
        try {
            String url = "jdbc:ucanaccess://StudentDatabase.accdb";
            Connection con = DriverManager.getConnection(url);
            return con;
        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
}

