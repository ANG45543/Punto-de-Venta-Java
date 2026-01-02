
package Modelo;

public class Proveedor {
    private int id;
    private String ID;
    private String nombre;
    private String telefono;
    private String direccion;
        private String correo;

    
    public Proveedor(){
        
    }

    public Proveedor(int id, String ID, String nombre, String telefono, String direccion,String correo) {
        this.id = id;
        this.ID = ID;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
        this.correo = correo;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
   }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
       return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
       return direccion;
    }

   public void setDireccion(String direccion) {
      this.direccion = direccion;
    }
    
   public String getcorreo() {
       return correo;
    }

   public void setcorreo(String correo) {
      this.correo = correo;
    }

}
