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

    public Registro(int ID, String nombreProducto, String Cedula) {
        this.ID = ID;
        this.nombreProducto = nombreProducto;
        this.Cedula = Cedula;
    }

    public int getId() {
        return ID;
    }

    public void setId(int ID) {
        this.ID = ID;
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

    public void setCedula(String Cedula) {
        this.Cedula = Cedula;
    }
}
