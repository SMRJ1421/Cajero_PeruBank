/*
 * PROYECTO:   Cajero PeruBank
 * AUTOR:      SEGUIL MARTINEZ RAFAEL JEYSON
 * FECHA:      22/03/2026
 * MENSAJE:    Implementación de un cajero.
 * * ESTRUCTURA DEL CÓDIGO:
 * 1. Importaciones SQL.
 * 2. Clases de conexion Oracle.
 * 2.1. Datos de conexión para ORACLE.
 * 2.2. Metodo de conexion a la BD.
 * 2.3. Metodo de desconexion de la BD.
 * 2.4. Para trabajar con select (CUANDO HAY QUE DEVOLVER REGISTROS).
 * 2.5. Para trabajar con update, insert, delete (NO DEVUELVEN DATOS).
 */
package pe.nuevoperubank;

// ----------------------------
// --- 1. Importaciones SQL ---
// ----------------------------
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// -----------------------------------
// --- 2. Clases de conexion Oracle ---
// ------------------------------------
public class ConexionDB {
      
    // --- 2.1 Datos de conexión para ORACLE. ---
    private String url = "jdbc:oracle:thin:@localhost:1521:xe"; // 'xe' es el estándar en laboratorios
    private String driver = "oracle.jdbc.driver.OracleDriver";
    private String user = "system";
    private String password = "12345678"; 
    private Connection conn = null;
    private Statement stmt = null;
    
    // constructor
    public ConexionDB(){
    }
    
    // --- 2.2 Metodo de conexion a la BD. ---
    public Connection conectar() {
        try {
            Class.forName(driver); 
            conn = DriverManager.getConnection(url, user, password);
            conn.setAutoCommit(false); 
            System.out.println("Se realizó la conexión a Oracle");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el Driver de Oracle. ¿Añadiste el JAR?");
        } catch (SQLException e) {
            System.out.println("Error de SQL: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error general: " + e.getMessage());
        }
        return conn;
    }
    // --- 2.3 Metodo de desconexion de la BD. ---
    public void desconectar() {
        try {
            conn.close();
            System.out.println("Se cerro la conexion");
        } catch (Exception e) {
            System.out.println("Error cerrando la conexion, verifique: " + e.getMessage());
        }
    }  
    // --- 2.4 Para trabajar con select (CUANDO HAY QUE DEVOLVER REGISTROS). ---
    public ResultSet ejecutarConsulta(String sqlconsulta) {
        ResultSet resultado = null;
        try {
            stmt = conn.createStatement();
            resultado = stmt.executeQuery(sqlconsulta);
        } catch (Exception e) {
            System.out.println("Error ejecutando la consulta ejecutarConsulta, verifique: " + e.getMessage());
        }
        return resultado;
    }
    // --- 2.5 Para trabajar con update, insert, delete (NO DEVUELVEN DATOS). ---
    public boolean ejecutarConsultaRaw(String sqlconsulta) {
        boolean resultado = false;
        try {
            stmt = conn.createStatement();
            int registrosAfectados = stmt.executeUpdate(sqlconsulta);
            
            if (registrosAfectados > 0) {
                conn.commit();
                resultado = true;
            }
        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                System.out.println("Error en rollback: " + ex.getMessage());
            }
            System.out.println("Error ejecutando la consulta ejecutarConsultaRaw, verifique: " + e.getMessage());
        }
        return resultado;
    }
}
