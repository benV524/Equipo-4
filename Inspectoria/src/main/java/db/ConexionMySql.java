package db;

import java.sql.Connection;
import java.sql.DriverManager;

public final class ConexionMySql extends ConexionGenericaDB {

    public ConexionMySql() throws Exception {
        this(
            "jdbc:mysql://",
            "com.mysql.cj.jdbc.Driver",  // DRIVER MODERNO
            "localhost",
            ":3306",
            "prgavz",               // <<< NOMBRE DE TU BASE REAL
            "?useUnicode=true&characterEncoding=UTF-8&serverTimezone=America/Santiago",
            "root",
            "1234"
        );
    }

    public ConexionMySql(String jdbc, String driverClass, String host, String port,
                         String database, String opciones, String username, String password)
            throws Exception {

        super(jdbc, driverClass, host, port, database, opciones, username, password);

        // conectar
        Class.forName(driverClass); // Carga del driver
        super.conexion = DriverManager.getConnection(super.url, username, password);

        // Metadatos
        super.databaseMetadata = conexion.getMetaData();
    }
@Override
    public Connection getConexion() {
        try {
            if (super.conexion == null || super.conexion.isClosed()) {
                String user = "root";
                String pass = "1234";
                
                super.conexion = DriverManager.getConnection(super.url, user, pass);
            }
        } catch (Exception e) {
        }
        return super.conexion;
    }
}
