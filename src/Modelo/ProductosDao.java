///2 de mayo 2024
package Modelo;

import com.mysql.cj.conf.ConnectionUrlParser.Pair;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductosDao {
    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;

       
 public Object[] buscarProductos(String codigoProducto, String nombreProducto) {
    // Inicializar el resultado
    Object[] resultado = new Object[2];
    Productos productoEncontrado = null;
    int idProductoEncontrado = -1; // Supongo que el ID es un entero
  
        String consultaSQL = "SELECT * FROM productos WHERE codigo = ? OR Nombreproducto LIKE ?";

    try {
        con = cn.getConnection();
        ps = con.prepareStatement(consultaSQL);
        ps.setString(1, codigoProducto);
        ps.setString(2, nombreProducto);
        rs = ps.executeQuery();
        
        // Verificar si se encontró algún producto
        if (rs.next()) {
            // Crear un objeto Producto con los datos obtenidos de la consulta
            productoEncontrado = new Productos();
            productoEncontrado.setId(rs.getInt("IDP"));
            productoEncontrado.setCodigo(rs.getString("codigo"));
            productoEncontrado.setNombre(rs.getString("Nombreproducto"));
            productoEncontrado.setProveedor(rs.getInt("Claveprov"));
            productoEncontrado.setStock(rs.getInt("Existencias"));
            productoEncontrado.setPrecio(rs.getDouble("Precio_venta"));
            idProductoEncontrado = rs.getInt("IDP");
        }
        
        // Cerrar recursos
        rs.close();
        ps.close();
    } catch (SQLException e) {
        System.out.println(e.toString());
        // Manejar cualquier excepción que pueda ocurrir durante la consulta
    }
    
    // Asignar el resultado
    resultado[0] = productoEncontrado;
    resultado[1] = idProductoEncontrado;
    
    return resultado;
}

    
public boolean RegistrarProductos(Productos pro) {
    // Verificar si el código del producto ya existe
    if (existeCodigo(pro.getCodigo())) {
        System.out.println("El código ya existe en la base de datos.");
        return false;
    }

    // Verificar si el nombre del producto ya existe
    if (existeNombre(pro.getNombre())) {
        System.out.println("El nombre del producto ya existe en la base de datos.");
        return false;
    }

    String sql = "INSERT INTO productos (codigo, Nombreproducto, Claveprov, Existencias, Precio_venta) VALUES (?,?,?,?,?)";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, pro.getCodigo());
        ps.setString(2, pro.getNombre());
        ps.setInt(3, pro.getProveedor());
        ps.setInt(4, pro.getStock());
        ps.setDouble(5, pro.getPrecio());
        ps.executeUpdate(); // Use executeUpdate() for INSERT queries
        return true;
    } catch (SQLException e) {
        System.out.println(e.toString());
        return false;
    } finally {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
    }
}



    private boolean existeCodigo(String codigo) {
    String sql = "SELECT COUNT(*) AS count FROM productos WHERE codigo = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, codigo);
        rs = ps.executeQuery();
        if (rs.next()) {
            int count = rs.getInt("count");
            return count > 0;
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return false;
}
    public List<Productos> ListarProductos() {
    List<Productos> listaPro = new ArrayList<>();
    String sql = "SELECT p.IDP, p.codigo, p.Nombreproducto, p.Claveprov, pr.Nombreprov AS nombre_proveedor, p.Existencias, p.Precio_venta " +
                 "FROM productos p " +
                 "INNER JOIN proveedor pr ON p.Claveprov = pr.Claveprov " +
                 "ORDER BY p.IDP DESC";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        rs = ps.executeQuery();
        while (rs.next()) {               
            Productos pro = new Productos();
            pro.setId(rs.getInt("IDP"));
            pro.setCodigo(rs.getString("codigo"));
            pro.setNombre(rs.getString("Nombreproducto"));
            pro.setProveedor(rs.getInt("Claveprov"));
            //pro.setNombreProveedor(rs.getString("nombre_proveedor")); // Asumiendo que tienes un método setter para el nombre del proveedor en tu clase Productos
            pro.setStock(rs.getInt("Existencias"));
            pro.setPrecio(rs.getDouble("Precio_venta"));
           
            listaPro.add(pro);
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return listaPro;
}

    
   public boolean EliminarProductos(int idProducto) {
    String sql = "DELETE FROM productos WHERE IDP = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setInt(1, idProducto);
        int filasAfectadas = ps.executeUpdate();
        if (filasAfectadas > 0) {
            return true; // Producto eliminado correctamente
        } else {
            return false; // No se pudo eliminar el producto
        }
    } catch (SQLException e) {
        System.out.println("Error al eliminar el producto: " + e.toString());
        return false;
    } finally {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar la conexión: " + e.toString());
        }
    }
}

public boolean ModificarProductos(Productos pro) {
    String sqlCheck = "SELECT COUNT(*) AS count FROM productos WHERE (codigo=? OR Nombreproducto=?) AND IDP != ?";
    String sqlUpdate = "UPDATE productos SET codigo=?, Nombreproducto=?, Claveprov=?, Existencias=?, Precio_venta=? WHERE IDP=?";
    try {
        // Verificar si ya existe un registro con el mismo código o nombre
        PreparedStatement psCheck = con.prepareStatement(sqlCheck);
        psCheck.setString(1, pro.getCodigo());
        psCheck.setString(2, pro.getNombre());
        psCheck.setInt(3, pro.getId());
        ResultSet rs = psCheck.executeQuery();
        rs.next();
        int count = rs.getInt("count");
        if (count > 0) {
            System.out.println("Ya existe un producto con el mismo código o nombre.");
            return false;
        }

        // Si no hay registros duplicados, proceder con la actualización
        PreparedStatement psUpdate = con.prepareStatement(sqlUpdate);
        psUpdate.setString(1, pro.getCodigo());
        psUpdate.setString(2, pro.getNombre());
        psUpdate.setInt(3, pro.getProveedor());
        psUpdate.setInt(4, pro.getStock());
        psUpdate.setDouble(5, pro.getPrecio());
        psUpdate.setInt(6, pro.getId());
        psUpdate.executeUpdate();
        return true;
    } catch (SQLException e) {
        System.out.println(e.toString());
        return false;
    } finally {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
    }
}
public Object[] buscarProductos(String textoBusqueda) {
    Productos producto = null;
    int idProductoEncontrado = -1;
    String sql = "SELECT * FROM productos WHERE codigo = ? OR Nombreproducto LIKE ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, textoBusqueda);
        ps.setString(2, "%" + textoBusqueda + "%");
        rs = ps.executeQuery();
        if (rs.next()) {
            producto = new Productos();
            producto.setId(rs.getInt("IDP"));
            producto.setCodigo(rs.getString("codigo"));
            producto.setNombre(rs.getString("Nombreproducto"));
            producto.setProveedor(rs.getInt("Claveprov"));
            producto.setStock(rs.getInt("Existencias"));
            producto.setPrecio(rs.getDouble("Precio_venta"));
            idProductoEncontrado = producto.getId();
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return new Object[] { producto, idProductoEncontrado };
}

    public Productos BuscarPro(String cod) {
    Productos producto = new Productos();
    String sql = "SELECT * FROM productos WHERE codigo = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, cod);
        rs = ps.executeQuery();
        if (rs.next()) {
            producto.setId(rs.getInt("IDP"));
            producto.setCodigo(rs.getString("codigo"));
            producto.setNombre(rs.getString("Nombreproducto"));
            producto.setProveedor(rs.getInt("Claveprov"));
            producto.setStock(rs.getInt("Existencias"));
            producto.setPrecio(rs.getDouble("Precio_venta"));
            
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return producto;
}
    
        public Productos BuscarDes(String des) {
    Productos producto = new Productos();
    String sql = "SELECT * FROM productos WHERE Nombreproducto = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, des);
        rs = ps.executeQuery();
        if (rs.next()) {
            producto.setId(rs.getInt("IDP"));
            producto.setCodigo(rs.getString("codigo"));
            producto.setNombre(rs.getString("Nombreproducto"));
            producto.setProveedor(rs.getInt("Claveprov"));
            producto.setStock(rs.getInt("Existencias"));
            producto.setPrecio(rs.getDouble("Precio_venta"));
            
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return producto;
}

public Productos BuscarId(int id) {
    Productos pro = new Productos();
    String sql = "SELECT p.IDP, p.codigo, p.Nombreproducto, p.Claveprov, pr.Nombreprov AS nombre_proveedor, p.Existencias, p.Precio_venta " +
                 "FROM productos p " +
                 "INNER JOIN proveedor pr ON p.Claveprov = pr.Claveprov " +
                 "WHERE p.IDP = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        rs = ps.executeQuery();
        if (rs.next()) {
            pro.setId(rs.getInt("IDP"));
            pro.setCodigo(rs.getString("codigo"));
            pro.setNombre(rs.getString("Nombreproducto"));
            pro.setProveedor(rs.getInt("Claveprov"));
            //pro.setNombreProveedor(rs.getString("nombre_proveedor")); // Asumiendo que tienes un método setter para el nombre del proveedor en tu clase Productos
            pro.setStock(rs.getInt("Existencias"));
            pro.setPrecio(rs.getDouble("Precio_venta"));
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return pro;
}


    

public Object[] BuscarProCode(String cod) {
    Productos producto = null;
    int idProducto = -1;
    String sql = "SELECT * FROM productos WHERE codigo = ? OR Nombreproducto = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, cod);
        ps.setString(2, cod); // Buscar por código o nombre
        rs = ps.executeQuery();
        if (rs.next()) {
            producto = new Productos();
            producto.setId(rs.getInt("IDP"));
            producto.setCodigo(rs.getString("codigo"));
            producto.setNombre(rs.getString("Nombreproducto"));
            producto.setProveedor(rs.getInt("Claveprov"));
            producto.setStock(rs.getInt("Existencias"));
            producto.setPrecio(rs.getDouble("Precio_venta"));
            idProducto = rs.getInt("IDP"); // Guardar el ID del producto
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
    return new Object[] { producto, idProducto }; // Devolver el producto encontrado y su ID
}



    
    
    public Proveedor BuscarProveedor(String nombre){
        Proveedor pr = new Proveedor();
        String sql = "SELECT * FROM proveedor WHERE Nombreprov = ?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            rs = ps.executeQuery();
            if (rs.next()) {
                pr.setId(rs.getInt("Claveprov"));
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return pr;
    }
    
    public Config BuscarDatos(){
        Config conf = new Config();
        String sql = "SELECT * FROM config";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                conf.setId(rs.getInt("id"));
                conf.setRuc(rs.getString("ruc"));
                conf.setNombre(rs.getString("nombre"));
                conf.setTelefono(rs.getString("telefono"));
                conf.setDireccion(rs.getString("direccion"));
                conf.setMensaje(rs.getString("mensaje"));
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return conf;
    }
    
    public boolean ModificarDatos(Config conf){
       String sql = "UPDATE config SET ruc=?, nombre=?, telefono=?, direccion=?, mensaje=? WHERE id=?";
       try {
           ps = con.prepareStatement(sql);
           ps.setString(1, conf.getRuc());
           ps.setString(2, conf.getNombre());
           ps.setString(3, conf.getTelefono());
           ps.setString(4, conf.getDireccion());
           ps.setString(5, conf.getMensaje());
           ps.setInt(6, conf.getId());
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
    ////////////////////////
    public boolean existeCodigoV(String codigo) {
    String sql = "SELECT COUNT(*) AS count FROM productos WHERE codigo = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, codigo);
        rs = ps.executeQuery();
        if (rs.next()) {
            int count = rs.getInt("count");
            return count > 0;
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
    return false;
}

public boolean existeNombre(String nombre) {
    String sql = "SELECT COUNT(*) AS count FROM productos WHERE Nombreproducto = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, nombre);
        rs = ps.executeQuery();
        if (rs.next()) {
            int count = rs.getInt("count");
            return count > 0;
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
    return false;
}

//////////////////////////////////////////////////////////////////////////////////
    /*public Productos BuscarPro(String cod){
        Productos producto = new Productos();
        String sql = "SELECT * FROM productos WHERE codigo = ?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, cod);
            rs = ps.executeQuery();
            if (rs.next()) {
                producto.setId(rs.getInt("id"));
                producto.setNombre(rs.getString("nombre"));
                producto.setPrecio(rs.getDouble("precio"));
                producto.setStock(rs.getInt("stock"));
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return producto;
    }
    public Productos BuscarId(int id){
        Productos pro = new Productos();
        String sql = "SELECT pr.id AS id_proveedor, pr.nombre AS nombre_proveedor, p.* FROM proveedor pr INNER JOIN productos p ON p.proveedor = pr.id WHERE p.id = ?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                pro.setId(rs.getInt("id"));
                pro.setCodigo(rs.getString("codigo"));
                pro.setNombre(rs.getString("nombre"));
                pro.setProveedor(rs.getInt("proveedor"));
                pro.setProveedorPro(rs.getString("nombre_proveedor"));
                pro.setStock(rs.getInt("stock"));
                pro.setPrecio(rs.getDouble("precio"));
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return pro;
    }*/
    /*public List ListarProductos(){
       List<Productos> Listapro = new ArrayList();
       String sql = "SELECT pr.id AS id_proveedor, pr.nombre AS nombre_proveedor, p.* FROM proveedor pr INNER JOIN productos p ON pr.id = p.proveedor ORDER BY p.id DESC";
       try {
           con = cn.getConnection();
           ps = con.prepareStatement(sql);
           rs = ps.executeQuery();
           while (rs.next()) {               
               Productos pro = new Productos();
               pro.setId(rs.getInt("id"));
               pro.setCodigo(rs.getString("codigo"));
               pro.setNombre(rs.getString("nombre"));
               pro.setProveedor(rs.getInt("id_proveedor"));
               pro.setProveedorPro(rs.getString("nombre_proveedor"));
               pro.setStock(rs.getInt("stock"));
               pro.setPrecio(rs.getDouble("precio"));
               Listapro.add(pro);
           }
       } catch (SQLException e) {
           System.out.println(e.toString());
       }
       return Listapro;
   }*/

}
