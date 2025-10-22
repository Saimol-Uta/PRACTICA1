/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cliente;

/**
 *
 * @author saimo
 */
public class Registro {
    
    private int ID;
    private String nombreProducto;
    private String Cedula;

    public Registro() {
    }

    public Registro(int id, String nombreProducto, String cedula) {
        this.ID = id;
        this.nombreProducto = nombreProducto;
        this.Cedula = cedula;
    }

    public int getId() {
        return ID;
    }

    public void setId(int id) {
        this.ID = id;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public String getCedula() {
        return Cedula;
    }

    public void setCedula(String cedula) {
        this.Cedula = cedula;
    }
}
