///2 de MAYO 2024
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LoginDAO {
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    Conexion cn = new Conexion();
    
    public login log(String correo, String pass){
        login l = new login();
        String sql = "SELECT * FROM usuarios WHERE correo = ? AND Password = ?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, correo);
            ps.setString(2, pass);
            rs= ps.executeQuery();
            if (rs.next()) {
                l.setId(rs.getInt("IDUSER"));
                l.setNombre(rs.getString("Nombreusuario"));
                l.setCorreo(rs.getString("correo"));
                l.setPass(rs.getString("Password"));
                l.setRol(rs.getString("rol"));
                
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return l;
    }
    
    public boolean Registrar(login reg){
        String sql = "INSERT INTO usuarios (Nombreusuario, correo, Password, rol) VALUES (?,?,?,?)";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, reg.getNombre());
            ps.setString(2, reg.getCorreo());
            ps.setString(3, reg.getPass());
            ps.setString(4, reg.getRol());
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.out.println(e.toString());
            return false;
        }
    }
    public boolean existeNombreUsuario(String nombreUsuario) {
    String sql = "SELECT * FROM usuarios WHERE Nombreusuario = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, nombreUsuario);
        rs = ps.executeQuery();
        return rs.next(); // Si rs.next() es true, significa que el nombre de usuario existe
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

    
public boolean existeCorreo(String correo) {
    String sql = "SELECT * FROM usuarios WHERE correo = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, correo);
        rs = ps.executeQuery();
        return rs.next(); // Si rs.next() es true, significa que el correo electrónico existe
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


public boolean modificarUsuario(login usuario) {
    String sql = "UPDATE usuarios SET Nombreusuario=?, correo=?, Password=?, rol=? WHERE IDUSER=?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, usuario.getNombre());
        ps.setString(2, usuario.getCorreo());
        ps.setString(3, usuario.getPass());
        ps.setString(4, usuario.getRol());
        ps.setInt(5, usuario.getId()); // Asignar el valor al parámetro IDUSER
        int filasActualizadas = ps.executeUpdate();
        return filasActualizadas > 0;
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

public boolean eliminarUsuario(int usuario) {
    String sql = "DELETE FROM usuarios WHERE IDUSER=?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setInt(1, usuario);
        int filasEliminadas = ps.executeUpdate();
        return filasEliminadas > 0;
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


public Object[] buscarUsuarios(String idUsuario, String nombreUsuario) {
    login usuario = null;
    int id = -1;
    String sql = "SELECT * FROM usuarios WHERE IDUSER = ? OR Nombreusuario LIKE ?";
    
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        // Configurar los parámetros del statement
        ps.setString(1, idUsuario);
        ps.setString(2, idUsuario ); // Búsqueda parcial por nombre
        
        // Ejecutar la consulta
        rs = ps.executeQuery();
        
        // Procesar los resultados y asignarlos al usuario encontrado
        if (rs.next()) {
            usuario = new login();
            usuario.setId(rs.getInt("IDUSER"));
            usuario.setNombre(rs.getString("Nombreusuario"));
            usuario.setCorreo(rs.getString("correo"));
            usuario.setPass(rs.getString("Password"));
            usuario.setRol(rs.getString("rol"));
            
            // Asignar el ID del usuario encontrado
            id = rs.getInt("IDUSER");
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
    }    // Devolver el usuario encontrado y su ID como un arreglo de objetos
    return new Object[] { usuario, id };
}
public Object[] buscarUsuarios1(String criterioBusqueda) {
    login usuario = null;
    int id = -1;
    String sql = "SELECT * FROM usuarios WHERE IDUSER = ? OR Nombreusuario LIKE ?";
    
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        // Configurar los parámetros del statement
        ps.setString(1, criterioBusqueda);
        ps.setString(2, "%" + criterioBusqueda + "%"); // Búsqueda parcial por nombre
        
        // Ejecutar la consulta
        rs = ps.executeQuery();
        
        // Procesar los resultados y asignarlos al usuario encontrado
        if (rs.next()) {
            usuario = new login();
            usuario.setId(rs.getInt("IDUSER"));
            usuario.setNombre(rs.getString("Nombreusuario"));
            usuario.setCorreo(rs.getString("correo"));
            usuario.setPass(rs.getString("Password"));
            usuario.setRol(rs.getString("rol"));
            
            // Asignar el ID del usuario encontrado
            id = rs.getInt("IDUSER");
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
    }    // Devolver el usuario encontrado y su ID como un arreglo de objetos
    return new Object[] { usuario, id };
}


public Object[] buscaC(String correo) {
    login usuario = null;
    int id = -1;
    String sql = "SELECT * FROM usuarios WHERE correo = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, correo);
        rs = ps.executeQuery();
        if (rs.next()) {
            usuario = new login();
            usuario.setId(rs.getInt("IDUSER"));
            usuario.setNombre(rs.getString("Nombreusuario"));
            usuario.setCorreo(rs.getString("correo"));
            usuario.setPass(rs.getString("Password"));
            usuario.setRol(rs.getString("rol"));
            usuario.setId(rs.getInt("Claveprov"));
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
    return new Object[] { usuario, id };
}




    public List ListarUsuarios(){
       List<login> Lista = new ArrayList();
       String sql = "SELECT * FROM usuarios";
       try {
           con = cn.getConnection();
           ps = con.prepareStatement(sql);
           rs = ps.executeQuery();
           while (rs.next()) {               
               login lg = new login();
               lg.setId(rs.getInt("IDUSER"));
               lg.setNombre(rs.getString("Nombreusuario"));
               lg.setCorreo(rs.getString("correo"));
               lg.setRol(rs.getString("rol"));
               Lista.add(lg);
           }
       } catch (SQLException e) {
           System.out.println(e.toString());
       }
       return Lista;
   }
    public login BuscarName(String cor) {
    login entrar= new login();
    String sql = "SELECT * FROM usuarios WHERE Nombreusuario = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, cor);
        rs = ps.executeQuery();
        if (rs.next()) {
            //prove.setId(rs.getInt("Claveprov"));
            entrar.setNombre(rs.getString("Nombreusuario"));
            entrar.setCorreo(rs.getString("correo"));
            entrar.setPass(rs.getString("Password"));
            entrar.setRol(rs.getString("rol"));            
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return entrar;
}  
    
    public login BuscarCor(String cor) {
    login entrar= new login();
    String sql = "SELECT * FROM usuarios WHERE correo = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, cor);
        rs = ps.executeQuery();
        if (rs.next()) {
            //prove.setId(rs.getInt("Claveprov"));
            entrar.setNombre(rs.getString("Nombreusuario"));
            entrar.setCorreo(rs.getString("correo"));
            entrar.setPass(rs.getString("Password"));
            entrar.setRol(rs.getString("rol"));            
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return entrar;
}
}
