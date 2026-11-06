package university.management.system;

import java.sql.*;

public class Conn {

    Connection c;
    Statement s;

    Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = requiredEnvironmentVariable("DB_URL");
            String user = requiredEnvironmentVariable("DB_USER");
            String password = requiredEnvironmentVariable("DB_PASSWORD");

            c = DriverManager.getConnection(url, user, password);
            s = c.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String requiredEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                "Set the " + name + " environment variable before starting the application."
            );
        }
        return value;
    }
}
