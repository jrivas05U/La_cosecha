package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;


public class DatabaseConnection {
    private static DatabaseConnection instancia;

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/lacosecha_db";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "";

    private DatabaseConnection() {
        // Inicialización simple
    }

    public static synchronized DatabaseConnection getInstancia() {
        if (instancia == null) {
            instancia = new DatabaseConnection();
        }
        return instancia;
    }

    public Connection conexionBBDD() {
        Connection connection = null;
        try {
            Class.forName(DRIVER);
            connection = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("✅ Conexión a MySQL establecida correctamente");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Error en DRIVER: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar con la BBDD: " + e.getMessage());
        }
        return connection;
    }

    public void cerrarConexion(Connection connection) {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔌 Conexión MySQL cerrada");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error cerrando conexión: " + e.getMessage());
        }
    }
}

