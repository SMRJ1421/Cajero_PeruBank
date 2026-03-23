/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.nuevoperubank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author noedida
 */
public class RepartirDinero {

    private int billete100DeDb = 0;
    private int billete50DeDb = 0;
    private int billete20DeDb = 0;
    public int billete100Repartido = 0;
    public int billete50Repartido = 0;
    public int billete20Repartido = 0;

    //constructor
    public RepartirDinero() {
        ObtenerBilletes();
    }

    //Obtener billetes
    private void ObtenerBilletes() {
        ConexionDB conexiondb = new ConexionDB();
        Connection conn = conexiondb.conectar();
        ResultSet rs = null;
        if (conn != null) {
            String consultar = "SELECT * FROM billete";
            try {
                //Ejecutamos consulta
                rs = conexiondb.ejecutarConsulta(consultar);
                if (rs != null && rs.next()) {
                    //Asignamos variables  
                    billete100DeDb = rs.getInt("billete100");
                    billete50DeDb = rs.getInt("billete50");
                    billete20DeDb = rs.getInt("billete20");
                    /*System.out.println("100: " + billete100DeDb);
                    System.out.println("50: " + billete50DeDb);
                    System.out.println("20: " + billete20DeDb);*/
                } else {
                    System.out.println("Error al obtener billetes");
                }
            } catch (Exception e) {
                System.out.println("Error al conectar a la BD " + e.getMessage());
            } finally {
                conexiondb.desconectar();
            }
        }
    }

    public boolean RepartirDineroActualizar(Integer monto, Boolean actualizarDB) {
        boolean respuesta = false;
        int billetesDe100 = 0;
        int billetesDe50 = 0;
        int billetesDe20 = 0;
        int montoOriginal = monto;

        int billete100Temp = billete100DeDb;
        int billete50Temp = billete50DeDb;
        int billete20Temp = billete20DeDb;

        System.out.println("Monto a repartir: " + monto);
        System.out.println("Billetes disponibles (DB): 100=" + billete100DeDb + ", 50=" + billete50DeDb + ", 20=" + billete20DeDb);

        if (monto % 10 != 0 || monto < 20) {
            System.out.println("Monto no válido");
            respuesta = false;
        } else {
            // Se revisa el uso de billetes de 100
            billetesDe100 = Math.min(monto / 100, billete100Temp);
            monto -= billetesDe100 * 100;
            billete100Temp -= billetesDe100;

            // Se revisa el uso de billetes de 50
            billetesDe50 = Math.min(monto / 50, billete50Temp);
            monto -= billetesDe50 * 50;
            billete50Temp -= billetesDe50;

            // Se revisa el uso de billetes de 20
            billetesDe20 = Math.min(monto / 20, billete20Temp);
            monto -= billetesDe20 * 20;
            billete20Temp -= billetesDe20;

            // Comprobación de correcciones para cantidades exactas
            if (monto == 10 && billetesDe50 > 0 && billete20Temp >= 3) {
                billetesDe50--;
                billetesDe20 += 3;
                billete50Temp++;
                billete20Temp -= 3;
                monto = 0;
            } else if (monto == 10 && billetesDe100 > 0 && billete50Temp >= 1 && billete20Temp >= 3) {
                billetesDe100--;
                billetesDe50++;
                billetesDe20 += 3;
                billete100Temp++;
                billete50Temp--;
                billete20Temp -= 3;
                monto = 0;
            }

            System.out.println("Distribución calculada: 100=" + billetesDe100 + ", 50=" + billetesDe50 + ", 20=" + billetesDe20);
            System.out.println("Monto restante: " + monto);
            System.out.println("Billetes restantes (Temp): 100=" + billete100Temp + ", 50=" + billete50Temp + ", 20=" + billete20Temp);

            // Verificar si se distribuyó todo el monto
            if (monto != 0) {
                System.out.println("No se pudo distribuir completamente");
                respuesta = false;
            }else{
                respuesta = true;
            }

            //Parametro de metodo para actualizar tabla billete
            if (actualizarDB) {
                // Actualizar la base de datos
                ConexionDB conexiondb = new ConexionDB();
                Connection conn = conexiondb.conectar();
                if (conn != null) {
                    String actualizar = "UPDATE billete SET billete100 = ?, billete50 = ?, billete20 = ?";
                    try {
                        PreparedStatement pstmt = conn.prepareStatement(actualizar);
                        pstmt.setInt(1, billete100Temp);
                        pstmt.setInt(2, billete50Temp);
                        pstmt.setInt(3, billete20Temp);
                        pstmt.executeUpdate();
                         
                        conn.commit();
                        // Actualizar las propiedades públicas
                        billete100Repartido = billetesDe100;
                        billete50Repartido = billetesDe50;
                        billete20Repartido = billetesDe20;
                        System.out.println("Actualización exitosa: 100=" + billete100Temp + ", 50=" + billete50Temp + ", 20=" + billete20Temp);
                        respuesta = true;
                    } catch (Exception e) {
                    // SI HAY ERROR, DESHACER LO QUE SE INTENTÓ GUARDAR
                    if (conn != null) {
                        try { conn.rollback(); } catch (SQLException ex) { }
                    }
                    System.out.println("Error al actualizar la BD: " + e.getMessage());
                        respuesta = false;
                    } finally {
                        conexiondb.desconectar();
                    }
                }else{
                    System.out.println("Error al conectar a la BD");
                    respuesta = false;
                    
                }  
                
            }
        }
        return respuesta;
    }
}
