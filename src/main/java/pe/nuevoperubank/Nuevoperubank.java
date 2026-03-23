/*
 * PROYECTO:   Cajero PeruBank
 * AUTOR:      SEGUIL MARTINEZ RAFAEL JEYSON
 * FECHA:      22/03/2026
 * MENSAJE:    Implementación de un cajero.
 * * ESTRUCTURA DEL CÓDIGO:
 * 1. Importacion SQL.
 * 2. Clases de Nuevoperubank.
 * 2.1. Main principal de Perubank.
 * 2.2. Propiedades del cajero PeruBank.
 */
package pe.nuevoperubank;

// ---------------------------
// --- 1. Importacion SQL ---
// ---------------------------
import java.sql.Connection;
import java.sql.ResultSet;

// ----------------------------------
// --- 2. Clases de Nuevoperubank ---
// ----------------------------------
public class Nuevoperubank {
    // --- 2.1 Main principal de Perubank. ---
    public static void main(String[] args) {
        /*RepartirDinero repartirdinero = new RepartirDinero();
        if (repartirdinero.RepartirDineroActualizar(130,false)) {
            System.out.println("Distribución de billetes.");
            System.out.println("Billetes de 100 restantes: " + repartirdinero.billete100Repartido);
            System.out.println("Billetes de 50 restantes: " + repartirdinero.billete50Repartido);
            System.out.println("Billetes de 20 restantes: " + repartirdinero.billete20Repartido);
        } else {
            System.out.println("No se pudo distribuir.");
        }*/
        // --- 2.2 Propiedades. ---
        frmCajero frmcajero = new frmCajero();
        frmcajero.setSize(490, 510);
        frmcajero.setLocationRelativeTo(null);
        frmcajero.setResizable(false);
        frmcajero.setVisible(true);
 /*ConexionDB conexiondb = new ConexionDB();
        Connection conn = conexiondb.conectar();
        if(conn!=null){
            ResultSet resultado = conexiondb.ejecutarConsulta("SELECT * FROM persona");
            try {
                //recorrer una tabla
                while(resultado!=null && resultado.next()){
                    String nombres = resultado.getString("nombres");
                    String apellidos = resultado.getString("apellidos");
                    System.out.printf("NOMBRE: %s, APELLIDO: %s%n", nombres, apellidos);
                }
                //actualizar el saldo
                boolean actualizarsaldo = conexiondb.ejecutarConsultaRaw("UPDATE persona SET saldo = saldo-500 WHERE dni='49112484'");
                if(actualizarsaldo){
                    System.out.println("Se actualizado el saldo");
                }else{
                    System.out.println("No se actualizado el saldo");
                }
            } catch (Exception e) {
                System.out.println("Error al conectar a la BD "+e.getMessage());
            } finally {
                conexiondb.desconectar();
            }
        }*/
    }
}
