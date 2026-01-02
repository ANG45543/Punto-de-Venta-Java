//2 DE MAYO 2024
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDao {
    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;
   
    public boolean RegistrarProveedor(Proveedor pr){
    String sql = "INSERT INTO proveedor(Nombreprov,Telefono,Direccion,Correo) VALUES (?,?,?,?)";
    try {
       con = cn.getConnection();
       ps = con.prepareStatement(sql);
       ps.setString(1, pr.getNombre());
       ps.setString(2, pr.getTelefono());
       ps.setString(3, pr.getDireccion());
       ps.setString(4, pr.getcorreo());

       ps.execute();
       return true;
    } catch (SQLException e) {
        System.out.println(e.toString());
        return false;
    } finally {
        try {
            con.close();
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
    }
}
public boolean existeCorreo(String telefono) {
    String sql = "SELECT * FROM proveedor WHERE Correo = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, telefono);
        rs = ps.executeQuery();
        return rs.next(); // Si rs.next() es true, significa que el teléfono existe
    } catch (SQLException e) {
        System.out.println(e.toString());
        return false;
    } finally {
        try {
            con.close();
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
    }
}
public boolean existeTelefono(String telefono) {
    String sql = "SELECT * FROM proveedor WHERE Telefono = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, telefono);
        rs = ps.executeQuery();
        return rs.next(); // Si rs.next() es true, significa que el teléfono existe
    } catch (SQLException e) {
        System.out.println(e.toString());
        return false;
    } finally {
        try {
            con.close();
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
    }
}

public boolean existeNombre(String nombre) {
    String sql = "SELECT * FROM proveedor WHERE Nombreprov = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, nombre);
        rs = ps.executeQuery();
        return rs.next(); // Si rs.next() es true, significa que el nombre existe
    } catch (SQLException e) {
        System.out.println(e.toString());
        return false;
    } finally {
        try {
            con.close();
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
    }
}

public Object[] buscarProvTEL(String telefonoProveedor) {
    Proveedor proveedor = null;
    int idProveedorEncontrado = -1;
    String sql = "SELECT * FROM proveedor WHERE Telefono = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, telefonoProveedor);
        rs = ps.executeQuery();
        if (rs.next()) {
            proveedor = new Proveedor();
            proveedor.setId(rs.getInt("Claveprov"));
            proveedor.setNombre(rs.getString("Nombreprov"));
            proveedor.setTelefono(rs.getString("Telefono"));
            proveedor.setDireccion(rs.getString("Direccion"));
            proveedor.setcorreo(rs.getString("Correo"));
            idProveedorEncontrado = proveedor.getId();
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    } finally {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
    }
    return new Object[] { proveedor, idProveedorEncontrado };
}

public Object[] buscaP(String textoBusqueda) {
    Proveedor proveedor = null;
    int idProveedorEncontrado = -1;
    String sql = "SELECT * FROM proveedor WHERE Claveprov = ? OR Nombreprov LIKE ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, textoBusqueda);
        ps.setString(2, "%" + textoBusqueda + "%"); // Buscar por Claveprov o Nombreprov parcialmente
        rs = ps.executeQuery();
        if (rs.next()) {
            proveedor = new Proveedor();
            proveedor.setId(rs.getInt("Claveprov"));
            proveedor.setNombre(rs.getString("Nombreprov"));
            proveedor.setTelefono(rs.getString("Telefono"));
            proveedor.setDireccion(rs.getString("Direccion"));
            proveedor.setcorreo(rs.getString("Correo"));
            idProveedorEncontrado = proveedor.getId();
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    } finally {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
    }
    return new Object[] { proveedor, idProveedorEncontrado };
}

    
public Object[] buscarProveedores(String idProveedor, String nombreProveedor) {
    Proveedor proveedor = null;
    int id = -1;
    String sql = "SELECT * FROM proveedor WHERE Claveprov = ? OR Nombreprov LIKE ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, idProveedor);
        ps.setString(2, "%" +nombreProveedor + "%"); // Buscar por ID o nombre parcialmente
        rs = ps.executeQuery();
        if (rs.next()) {
            proveedor = new Proveedor();
            proveedor.setId(rs.getInt("Claveprov"));
            proveedor.setNombre(rs.getString("Nombreprov"));
            proveedor.setTelefono(rs.getString("Telefono"));
            proveedor.setDireccion(rs.getString("Direccion"));
            proveedor.setcorreo(rs.getString("Correo"));
            id = rs.getInt("Claveprov"); // Guardar el ID del proveedor
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    } finally {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
    }
    return new Object[] { proveedor, id }; // Devolver el proveedor encontrado y su ID
}
    
        
    
    public List ListarProveedor(){
        List<Proveedor> Listapr = new ArrayList();
        String sql = "SELECT * FROM proveedor";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {                
                Proveedor pr = new Proveedor();
                pr.setId(rs.getInt("Claveprov"));
                pr.setNombre(rs.getString("Nombreprov"));
                pr.setTelefono(rs.getString("Telefono"));
                pr.setDireccion(rs.getString("Direccion"));
                pr.setcorreo(rs.getString("Correo"));

                Listapr.add(pr);
            }
            
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return Listapr;
    }
    
    public boolean EliminarProveedor(int id){
        String sql = "DELETE FROM proveedor WHERE Claveprov = ? ";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.out.println(e.toString());
            return false;
        }finally{
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
        }
    }
    
public boolean ModificarProveedor(Proveedor pr){
    String sql = "UPDATE proveedor SET Nombreprov=?, Telefono=?, Direccion=?, Correo=? WHERE Claveprov=?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, pr.getNombre());
        ps.setString(2, pr.getTelefono());
        ps.setString(3, pr.getDireccion());
        ps.setString(4, pr.getcorreo());
        ps.setInt(5, pr.getId());
        ps.execute();
        return true;
    } catch (SQLException e) {
        System.out.println(e.toString());
        return false;
    } finally {
        try {
            con.close();
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
    }
}

public Proveedor BuscarTel(String tel) {
    Proveedor prove= new Proveedor();
    String sql = "SELECT * FROM proveedor WHERE Telefono = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, tel);
        rs = ps.executeQuery();
        if (rs.next()) {
            //prove.setId(rs.getInt("Claveprov"));
            prove.setNombre(rs.getString("Nombreprov"));
            prove.setTelefono(rs.getString("Telefono"));
            prove.setDireccion(rs.getString("Direccion"));
            prove.setcorreo(rs.getString("Correo"));            
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return prove;
}
public Proveedor BuscarNomb(String tel) {
    Proveedor prove= new Proveedor();
    String sql = "SELECT * FROM proveedor WHERE Nombreprov = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, tel);
        rs = ps.executeQuery();
        if (rs.next()) {
            //prove.setId(rs.getInt("Claveprov"));
            prove.setNombre(rs.getString("Nombreprov"));
            prove.setTelefono(rs.getString("Telefono"));
            prove.setDireccion(rs.getString("Direccion"));
            prove.setcorreo(rs.getString("Correo"));            
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return prove;
}


}
