/*
ULTIMA MODIFICACION 21 DE MAYO 2024
AUTORIA DE LOS AUSTRIAS
*/
package Vista;

import Modelo.Cliente;
import Modelo.ClienteDao;
import Modelo.Combo;
import Modelo.Config;
import Modelo.Detalle;
import Modelo.Eventos;
import Modelo.LoginDAO;
import Modelo.Productos;
import Modelo.ProductosDao;
import Modelo.Proveedor;
import Modelo.ProveedorDao;
import Modelo.Venta;
import Modelo.VentaDao;
import Modelo.login;
import Reportes.Grafico;
import com.itextpdf.text.Image;
import com.itextpdf.text.Rectangle;
import java.awt.Color;
import java.awt.Component;
import java.awt.HeadlessException;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.text.JTextComponent;

public final class Sistema extends javax.swing.JFrame {

    Date fechaVenta = new Date();
    String fechaActual = new SimpleDateFormat("dd/MM/yyyy").format(fechaVenta);
    Cliente cl = new Cliente();
    ClienteDao client = new ClienteDao();
    Proveedor pr = new Proveedor();
    ProveedorDao PrDao = new ProveedorDao();
    Productos pro = new Productos();
    ProductosDao proDao = new ProductosDao();
    Venta v = new Venta();
    VentaDao Vdao = new VentaDao();
    Detalle Dv = new Detalle();
    Config conf = new Config();
    Eventos event = new Eventos();
    login lg = new login();
    LoginDAO login = new LoginDAO();
    DefaultTableModel modelo = new DefaultTableModel();
    DefaultTableModel tmp = new DefaultTableModel();
    int item;
    double Totalpagar = 0.00;

    public Sistema() {
        
        initComponents();
                txtRucVenta.setText("0");
                txtRucVenta.setVisible(false);
                //txtNombreCliente.setText("publico general");
                txtIdPro.setVisible(false);
                txtIdCV.setVisible(false);
                txtIdProveedor.setVisible(false);
                txtIdUs.setVisible(false);

                
                
    }
    private LocalDate ultimaFechaMostrada;

    public Sistema(login priv) {
        
        initComponents();
        this.setLocationRelativeTo(null);
        Midate.setDate(fechaVenta);
        
        //txtIdCliente.setVisible(false);
        txtIdVenta.setVisible(false);
        txtIdPro.setVisible(false);
        txtIdproducto.setVisible(false);
        txtIdProveedor.setVisible(false);
        txtIdConfig.setVisible(false);
        txtIdCV.setVisible(false);
        txtIdUs.setVisible(false);
        
        ListarConfig();
        
        if (priv.getRol().equals("Asistente")) {
            btnProductos.setEnabled(false);
            btnProveedor.setEnabled(false);            
            btnUsuarios.setEnabled(false);
            LabelVendedor.setText(priv.getNombre());

        } else {
            LabelVendedor.setText(priv.getNombre());
        }
        JTableHeader header = TableVenta.getTableHeader();
        header.setOpaque(false);
        header.setBackground(new Color(0, 110, 255));
        header.setForeground(Color.white);
            configurarContadorCorteDeCaja();
        jTabbedPane1.setSelectedIndex(6);
       
    }
    
   private void configurarContadorCorteDeCaja() {
        // Intervalo de 1 segundo (1000 milisegundos)
        int intervalo = 1000;
        Timer timer = new Timer(intervalo, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                verificarHoraCorteDeCaja();
            }
        });
        timer.start();
    }

    private void verificarHoraCorteDeCaja() {
        // Obtener la hora actual
        LocalTime ahora = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String horaActual = ahora.format(formatter);

        // Obtener la fecha actual
        LocalDate fechaActual = LocalDate.now();

        // Comparar si la hora actual es las 20:00:00 (8 de la noche) y no se ha mostrado el mensaje hoy
        if (horaActual.compareTo("21:00:00") >= 0 && !fechaActual.equals(ultimaFechaMostrada)) {
            int respuesta = JOptionPane.showConfirmDialog(null, "        Ya es hora de cerrar \n"
                    + "¿Desea ir a imprimir corte de caja?", "Corte de Caja", JOptionPane.YES_NO_OPTION);
            if (respuesta == JOptionPane.YES_OPTION) {
                btnVentas.doClick();
            }
            // Actualizar la fecha del último mensaje mostrado
            ultimaFechaMostrada = fechaActual;
        }
    }

    /*public void ListarCliente() {
        List<Cliente> ListarCl = client.ListarCliente();
        modelo = (DefaultTableModel) TableCliente.getModel();
        Object[] ob = new Object[6];
        for (int i = 0; i < ListarCl.size(); i++) {
            ob[0] = ListarCl.get(i).getId();
            ob[1] = ListarCl.get(i).getDni();
            ob[2] = ListarCl.get(i).getNombre();
            ob[3] = ListarCl.get(i).getTelefono();
            ob[4] = ListarCl.get(i).getDireccion();
            modelo.addRow(ob);
        }
        TableCliente.setModel(modelo);
        JTableHeader header = TableCliente.getTableHeader();
        header.setOpaque(false);
        header.setBackground(new Color(0, 110, 255));
        header.setForeground(Color.white);
    }*/

    /*public void ListarProveedor() {
        List<Proveedor> ListarPr = PrDao.ListarProveedor();
        modelo = (DefaultTableModel) TableProveedor.getModel();
        Object[] ob = new Object[5];
        for (int i = 0; i < ListarPr.size(); i++) {
            ob[0] = ListarPr.get(i).getId();
            ob[1] = ListarPr.get(i).getRuc();
            ob[2] = ListarPr.get(i).getNombre();
            ob[3] = ListarPr.get(i).getTelefono();
            ob[4] = ListarPr.get(i).getDireccion();
            modelo.addRow(ob);
        }
        TableProveedor.setModel(modelo);
        JTableHeader header = TableProveedor.getTableHeader();
        header.setOpaque(false);
        header.setBackground(new Color(0, 110, 255));
        header.setForeground(Color.white);

    }*/
    public void ListarProveedor() {
    List<Proveedor> ListarPr = PrDao.ListarProveedor();
    modelo = (DefaultTableModel) TableProveedor.getModel();
    Object[] ob = new Object[5]; //
    for (int i = 0; i < ListarPr.size(); i++) {
        ob[0] = ListarPr.get(i).getId(); 
        ob[1] = ListarPr.get(i).getNombre();
        ob[2] = ListarPr.get(i).getTelefono(); 
        ob[3] = ListarPr.get(i).getDireccion(); 
        ob[4] = ListarPr.get(i).getcorreo(); 

        modelo.addRow(ob);
    }
    TableProveedor.setModel(modelo);
    JTableHeader header = TableProveedor.getTableHeader();
    header.setOpaque(false);
    header.setBackground(new Color(0, 110, 255));
    header.setForeground(Color.white);
}


    public void ListarUsuarios() {
        List<login> Listar = login.ListarUsuarios();
        modelo = (DefaultTableModel) TableUsuarios.getModel();
        Object[] ob = new Object[4];
        for (int i = 0; i < Listar.size(); i++) {
            ob[0] = Listar.get(i).getId();
            ob[1] = Listar.get(i).getNombre();
            ob[2] = Listar.get(i).getCorreo();
            ob[3] = Listar.get(i).getRol();
            modelo.addRow(ob);
        }
        
        TableUsuarios.setModel(modelo);
        JTableHeader header = TableUsuarios.getTableHeader();
        header.setOpaque(false);
        header.setBackground(new Color(0, 110, 255));
        header.setForeground(Color.white);
    }

    public void ListarProductos() {
        List<Productos> ListarPro = proDao.ListarProductos();
        modelo = (DefaultTableModel) TableProducto.getModel();
        Object[] ob = new Object[6];
        for (int i = 0; i < ListarPro.size(); i++) {
            ob[0] = ListarPro.get(i).getId();
            ob[1] = ListarPro.get(i).getCodigo();
            ob[2] = ListarPro.get(i).getNombre();
            ob[3] = ListarPro.get(i).getProveedor();
            ob[4] = ListarPro.get(i).getStock();
            ob[5] = ListarPro.get(i).getPrecio();
            modelo.addRow(ob);
        }
        TableProducto.setModel(modelo);
        JTableHeader header = TableProducto.getTableHeader();
        header.setOpaque(false);
        header.setBackground(new Color(0, 110, 255));
        header.setForeground(Color.white);
    }
    /*
    public void ListarProductos() {
    List<Productos> ListarPro = proDao.ListarProductos();
    modelo = (DefaultTableModel) TableProducto.getModel();
    Object[] ob = new Object[6]; // Modificado para incluir los nuevos campos
    for (int i = 0; i < ListarPro.size(); i++) {
        ob[0] = ListarPro.get(i).getId();
        ob[1] = ListarPro.get(i).getCodigo();
        ob[2] = ListarPro.get(i).getNombre();
        ob[3] = ListarPro.get(i).getProveedor();
        ob[4] = ListarPro.get(i).getStock();
        ob[5] = ListarPro.get(i).getPrecio();
        // Nuevos campos
        //ob[6] = ListarPro.get(i).getPrecioCompra();
        //ob[7] = ListarPro.get(i).getGanancia();
        //ob[8] = ListarPro.get(i).getCategoria();
        modelo.addRow(ob);
    }
    TableProducto.setModel(modelo);
    JTableHeader header = TableProducto.getTableHeader();
    header.setOpaque(false);
    header.setBackground(new Color(0, 110, 255));
    header.setForeground(Color.white);
}*/


    public void ListarConfig() {
        conf = proDao.BuscarDatos();
        txtIdConfig.setText("" + conf.getId());
        txtRucConfig.setText("" + conf.getRuc());
        txtNombreConfig.setText("" + conf.getNombre());
        txtTelefonoConfig.setText("" + conf.getTelefono());
        txtDireccionConfig.setText("" + conf.getDireccion());
        txtMensaje.setText("" + conf.getMensaje());
    }

    public void ListarVentas() {
        List<Venta> ListarVenta = Vdao.listarVentas();
        modelo = (DefaultTableModel) TableVentas.getModel();
        Object[] ob = new Object[3];
        for (int i = 0; i < ListarVenta.size(); i++) {
            ob[0] = ListarVenta.get(i).getId();
            ob[1] = ListarVenta.get(i).getVendedor();
            ob[2] = ListarVenta.get(i).getTotal();
            modelo.addRow(ob);
        }
        TableVentas.setModel(modelo);
        JTableHeader header = TableVentas.getTableHeader();
        header.setOpaque(false);
        header.setBackground(new Color(0, 110, 255));
        header.setForeground(Color.white);
    }

    public void LimpiarTable() {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            modelo.removeRow(i);
            i = i - 1;
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        txtNombreClienteventa = new javax.swing.JTextField();
        jPanel24 = new javax.swing.JPanel();
        jLabel38 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        txtRucProveedor = new javax.swing.JTextField();
        jPanel34 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        txtTelefonoProveedor = new javax.swing.JTextField();
        jPanel36 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        txtDireccionProveedor = new javax.swing.JTextField();
        jPanel37 = new javax.swing.JPanel();
        RucProveedor = new javax.swing.JTextField();
        Ruc = new javax.swing.JTextField();
        btnClientes = new javax.swing.JButton();
        jPanel51 = new javax.swing.JPanel();
        jPanel52 = new javax.swing.JPanel();
        jLabel46 = new javax.swing.JLabel();
        TXTID = new javax.swing.JTextField();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        txtpreciocompra = new javax.swing.JTextField();
        txtganancia = new javax.swing.JTextField();
        txtcategoria = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jToggleButton1 = new javax.swing.JToggleButton();
        jPanel48 = new javax.swing.JPanel();
        jPanel35 = new javax.swing.JPanel();
        jPanel47 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtCodigoVenta = new javax.swing.JTextField();
        txtDescripcionVenta = new javax.swing.JTextField();
        txtCantidadVenta = new javax.swing.JTextField();
        txtPrecioVenta = new javax.swing.JTextField();
        txtStockDisponible = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableVenta = new javax.swing.JTable();
        btnEliminarventa = new javax.swing.JButton();
        txtRucVenta = new javax.swing.JTextField();
        btnGenerarVenta = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        LabelTotal = new javax.swing.JLabel();
        txtIdCV = new javax.swing.JTextField();
        txtIdPro = new javax.swing.JTextField();
        btnGraficar = new javax.swing.JButton();
        Midate = new com.toedter.calendar.JDateChooser();
        jLabel11 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jPanel19 = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        jPanel22 = new javax.swing.JPanel();
        jPanel23 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel74 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        TableProveedor = new javax.swing.JTable();
        jPanel10 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        txtNombreproveedor = new javax.swing.JTextField();
        btnguardarProveedor = new javax.swing.JButton();
        btnEditarProveedor = new javax.swing.JButton();
        btnNuevoProveedor = new javax.swing.JButton();
        jPanel38 = new javax.swing.JPanel();
        jLabel33 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        txtBuscaProv = new javax.swing.JTextField();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        txtDir = new javax.swing.JTextField();
        jLabel51 = new javax.swing.JLabel();
        txtCorr = new javax.swing.JTextField();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        btnBUSCARPROVEEDOR = new javax.swing.JButton();
        btnEliminarProveedor = new javax.swing.JButton();
        jLabel61 = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        jLabel63 = new javax.swing.JLabel();
        jLabel64 = new javax.swing.JLabel();
        txtIdProveedor = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        TableProducto = new javax.swing.JTable();
        txtIdproducto = new javax.swing.JTextField();
        jPanel11 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        txtCodigoPro = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        txtDesPro = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        txtCantPro = new javax.swing.JTextField();
        txtPrecioPro = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        cbxProveedorPro = new javax.swing.JComboBox<>();
        btnGuardarpro = new javax.swing.JButton();
        btnEditarpro = new javax.swing.JButton();
        btnEliminarPro = new javax.swing.JButton();
        btnNuevoPro = new javax.swing.JButton();
        jPanel30 = new javax.swing.JPanel();
        jPanel46 = new javax.swing.JPanel();
        jPanel31 = new javax.swing.JPanel();
        jPanel32 = new javax.swing.JPanel();
        jPanel33 = new javax.swing.JPanel();
        jPanel39 = new javax.swing.JPanel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jPanel49 = new javax.swing.JPanel();
        jPanel50 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel47 = new javax.swing.JLabel();
        txtBuscaCode = new javax.swing.JTextField();
        jLabel48 = new javax.swing.JLabel();
        btbBUSCARPRO = new javax.swing.JButton();
        jLabel54 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jLabel65 = new javax.swing.JLabel();
        jLabel66 = new javax.swing.JLabel();
        jLabel67 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        TableVentas = new javax.swing.JTable();
        txtIdVenta = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel58 = new javax.swing.JLabel();
        jPanel28 = new javax.swing.JPanel();
        buscahistorial = new javax.swing.JTextField();
        btnPdfVentas = new javax.swing.JButton();
        jLabel59 = new javax.swing.JLabel();
        CortedelDia = new javax.swing.JButton();
        CorteMensual = new javax.swing.JButton();
        CorteSemanal = new javax.swing.JButton();
        jPanel12 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jLabel35 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        txtPass = new javax.swing.JPasswordField();
        btnNuevoUsuario = new javax.swing.JButton();
        jLabel36 = new javax.swing.JLabel();
        txtNameUs = new javax.swing.JTextField();
        jLabel37 = new javax.swing.JLabel();
        cbxRol = new javax.swing.JComboBox<>();
        jPanel15 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jLabel39 = new javax.swing.JLabel();
        btnIniciar1 = new javax.swing.JButton();
        btnEliminarUsuario = new javax.swing.JButton();
        btnEditarUsuario = new javax.swing.JButton();
        jLabel55 = new javax.swing.JLabel();
        txtIdUs = new javax.swing.JTextField();
        txtBuscaUsuario = new javax.swing.JTextField();
        btnBuscaUsuario = new javax.swing.JButton();
        jLabel56 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        jLabel68 = new javax.swing.JLabel();
        jLabel69 = new javax.swing.JLabel();
        jLabel70 = new javax.swing.JLabel();
        jLabel71 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        TableUsuarios = new javax.swing.JTable();
        jPanel7 = new javax.swing.JPanel();
        jLabel32 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        txtIdConfig = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        txtTelefonoConfig = new javax.swing.JTextField();
        txtDireccionConfig = new javax.swing.JTextField();
        txtMensaje = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        txtRucConfig = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        txtNombreConfig = new javax.swing.JTextField();
        jPanel41 = new javax.swing.JPanel();
        jPanel42 = new javax.swing.JPanel();
        jPanel43 = new javax.swing.JPanel();
        jPanel53 = new javax.swing.JPanel();
        jPanel44 = new javax.swing.JPanel();
        jPanel45 = new javax.swing.JPanel();
        jLabel60 = new javax.swing.JLabel();
        txtDireccionConfig2 = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        jPanel40 = new javax.swing.JPanel();
        btnActualizarConfig = new javax.swing.JButton();
        jPanel54 = new javax.swing.JPanel();
        jLabel72 = new javax.swing.JLabel();
        jLabel73 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        btnNuevaVenta = new javax.swing.JButton();
        jLabel42 = new javax.swing.JLabel();
        LabelVendedor = new javax.swing.JLabel();
        btnProveedor = new javax.swing.JButton();
        btnProductos = new javax.swing.JButton();
        btnVentas = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        btnConfig = new javax.swing.JButton();
        btnsalir = new javax.swing.JButton();
        jPanel26 = new javax.swing.JPanel();
        jPanel27 = new javax.swing.JPanel();

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/logo_pdf.png"))); // NOI18N

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/waves.png"))); // NOI18N

        jPanel25.setBackground(new java.awt.Color(0, 110, 255));

        txtNombreClienteventa.setEditable(false);
        txtNombreClienteventa.setBackground(new java.awt.Color(204, 204, 204));
        txtNombreClienteventa.setForeground(new java.awt.Color(204, 204, 204));
        txtNombreClienteventa.setText("publico general");
        txtNombreClienteventa.setBorder(null);
        txtNombreClienteventa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreClienteventaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel25Layout = new javax.swing.GroupLayout(jPanel25);
        jPanel25.setLayout(jPanel25Layout);
        jPanel25Layout.setHorizontalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel25Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtNombreClienteventa, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel25Layout.setVerticalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel25Layout.createSequentialGroup()
                .addComponent(txtNombreClienteventa, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 17, Short.MAX_VALUE))
        );

        jPanel24.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel24Layout = new javax.swing.GroupLayout(jPanel24);
        jPanel24.setLayout(jPanel24Layout);
        jPanel24Layout.setHorizontalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        jPanel24Layout.setVerticalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 60, Short.MAX_VALUE)
        );

        jLabel38.setFont(new java.awt.Font("Yu Gothic Light", 3, 36)); // NOI18N
        jLabel38.setText("Sistema de Venta");

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(204, 204, 204));
        jLabel8.setText("Dni/Ruc");

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(204, 204, 204));
        jLabel9.setText("Nombre:");

        jLabel17.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel17.setText("Ruc:");

        txtRucProveedor.setBackground(new java.awt.Color(204, 204, 204));
        txtRucProveedor.setBorder(null);

        jPanel34.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel34Layout = new javax.swing.GroupLayout(jPanel34);
        jPanel34.setLayout(jPanel34Layout);
        jPanel34Layout.setHorizontalGroup(
            jPanel34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 138, Short.MAX_VALUE)
        );
        jPanel34Layout.setVerticalGroup(
            jPanel34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        jLabel19.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel19.setText("Teléfono:");

        txtTelefonoProveedor.setBackground(new java.awt.Color(204, 204, 204));
        txtTelefonoProveedor.setBorder(null);
        txtTelefonoProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefonoProveedorActionPerformed(evt);
            }
        });

        jPanel36.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel36Layout = new javax.swing.GroupLayout(jPanel36);
        jPanel36.setLayout(jPanel36Layout);
        jPanel36Layout.setHorizontalGroup(
            jPanel36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 138, Short.MAX_VALUE)
        );
        jPanel36Layout.setVerticalGroup(
            jPanel36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        jLabel20.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel20.setText("Dirección:");

        txtDireccionProveedor.setBackground(new java.awt.Color(204, 204, 204));
        txtDireccionProveedor.setBorder(null);

        jPanel37.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel37Layout = new javax.swing.GroupLayout(jPanel37);
        jPanel37.setLayout(jPanel37Layout);
        jPanel37Layout.setHorizontalGroup(
            jPanel37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 138, Short.MAX_VALUE)
        );
        jPanel37Layout.setVerticalGroup(
            jPanel37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        RucProveedor.setBackground(new java.awt.Color(204, 204, 204));
        RucProveedor.setForeground(new java.awt.Color(0, 0, 0));
        RucProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RucProveedorActionPerformed(evt);
            }
        });

        btnClientes.setBackground(new java.awt.Color(255, 255, 255));
        btnClientes.setForeground(new java.awt.Color(0, 0, 0));
        btnClientes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/Clientes.png"))); // NOI18N
        btnClientes.setText("Clientes");
        btnClientes.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnClientes.setFocusable(false);
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });

        jPanel51.setBackground(new java.awt.Color(0, 110, 255));

        jPanel52.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel52Layout = new javax.swing.GroupLayout(jPanel52);
        jPanel52.setLayout(jPanel52Layout);
        jPanel52Layout.setHorizontalGroup(
            jPanel52Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 130, Short.MAX_VALUE)
        );
        jPanel52Layout.setVerticalGroup(
            jPanel52Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel51Layout = new javax.swing.GroupLayout(jPanel51);
        jPanel51.setLayout(jPanel51Layout);
        jPanel51Layout.setHorizontalGroup(
            jPanel51Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(jPanel51Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel51Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel52, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jPanel51Layout.setVerticalGroup(
            jPanel51Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(jPanel51Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel51Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel52, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        jLabel46.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(0, 0, 0));
        jLabel46.setText("Categoria:");

        TXTID.setText("jTextField2");

        jLabel44.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(0, 0, 0));
        jLabel44.setText("Precio_C:");

        jLabel45.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel45.setForeground(new java.awt.Color(0, 0, 0));
        jLabel45.setText("Ganancia:");

        jLabel25.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(0, 0, 0));
        jLabel25.setText("Categoria:");

        txtpreciocompra.setText("jTextField2");

        txtganancia.setText("jTextField3");

        txtcategoria.setText("jTextField4");

        jLabel14.setText("Buscar:");

        jToggleButton1.setText("Buscar:");
        jToggleButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton1ActionPerformed(evt);
            }
        });

        jPanel48.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel48Layout = new javax.swing.GroupLayout(jPanel48);
        jPanel48.setLayout(jPanel48Layout);
        jPanel48Layout.setHorizontalGroup(
            jPanel48Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 138, Short.MAX_VALUE)
        );
        jPanel48Layout.setVerticalGroup(
            jPanel48Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 28, Short.MAX_VALUE)
        );

        jPanel35.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel35Layout = new javax.swing.GroupLayout(jPanel35);
        jPanel35.setLayout(jPanel35Layout);
        jPanel35Layout.setHorizontalGroup(
            jPanel35Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 138, Short.MAX_VALUE)
        );
        jPanel35Layout.setVerticalGroup(
            jPanel35Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Panel de Adminstración");
        setBackground(new java.awt.Color(204, 204, 204));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel47.setBackground(new java.awt.Color(255, 255, 255));

        jTabbedPane1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Descripción");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 50, -1, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Cant");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 50, -1, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Precio");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 50, -1, -1));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 204));
        jLabel7.setText("Stock Disponible");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, -1, -1));

        txtCodigoVenta.setBackground(new java.awt.Color(255, 255, 255));
        txtCodigoVenta.setForeground(new java.awt.Color(0, 0, 0));
        txtCodigoVenta.setBorder(null);
        txtCodigoVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodigoVentaActionPerformed(evt);
            }
        });
        txtCodigoVenta.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodigoVentaKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCodigoVentaKeyTyped(evt);
            }
        });
        jPanel2.add(txtCodigoVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 102, 30));

        txtDescripcionVenta.setBackground(new java.awt.Color(255, 255, 255));
        txtDescripcionVenta.setForeground(new java.awt.Color(0, 0, 0));
        txtDescripcionVenta.setBorder(null);
        txtDescripcionVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDescripcionVentaActionPerformed(evt);
            }
        });
        txtDescripcionVenta.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtDescripcionVentaKeyTyped(evt);
            }
        });
        jPanel2.add(txtDescripcionVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 70, 191, 30));

        txtCantidadVenta.setBackground(new java.awt.Color(255, 255, 255));
        txtCantidadVenta.setForeground(new java.awt.Color(0, 0, 0));
        txtCantidadVenta.setBorder(null);
        txtCantidadVenta.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCantidadVentaKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCantidadVentaKeyTyped(evt);
            }
        });
        jPanel2.add(txtCantidadVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 70, 40, 30));

        txtPrecioVenta.setEditable(false);
        txtPrecioVenta.setBackground(new java.awt.Color(255, 255, 255));
        txtPrecioVenta.setForeground(new java.awt.Color(0, 0, 0));
        txtPrecioVenta.setBorder(null);
        jPanel2.add(txtPrecioVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 70, 80, 30));

        txtStockDisponible.setEditable(false);
        txtStockDisponible.setBackground(new java.awt.Color(255, 255, 255));
        txtStockDisponible.setForeground(new java.awt.Color(0, 0, 0));
        txtStockDisponible.setBorder(null);
        jPanel2.add(txtStockDisponible, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 110, 79, 30));

        TableVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "DESCRIPCIÓN", "CANTIDAD", "PRECIO U.", "PRECIO TOTAL"
            }
        ));
        jScrollPane1.setViewportView(TableVenta);
        if (TableVenta.getColumnModel().getColumnCount() > 0) {
            TableVenta.getColumnModel().getColumn(0).setPreferredWidth(60);
            TableVenta.getColumnModel().getColumn(1).setPreferredWidth(100);
            TableVenta.getColumnModel().getColumn(2).setPreferredWidth(40);
            TableVenta.getColumnModel().getColumn(3).setPreferredWidth(50);
            TableVenta.getColumnModel().getColumn(4).setPreferredWidth(60);
        }

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 160, 1020, 200));

        btnEliminarventa.setBackground(new java.awt.Color(255, 204, 204));
        btnEliminarventa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/eliminar.png"))); // NOI18N
        btnEliminarventa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarventaActionPerformed(evt);
            }
        });
        jPanel2.add(btnEliminarventa, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 80, 60, 40));

        txtRucVenta.setEditable(false);
        txtRucVenta.setBackground(new java.awt.Color(255, 255, 255));
        txtRucVenta.setForeground(new java.awt.Color(255, 255, 255));
        txtRucVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRucVentaActionPerformed(evt);
            }
        });
        txtRucVenta.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtRucVentaKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtRucVentaKeyTyped(evt);
            }
        });
        jPanel2.add(txtRucVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 570, 10, 0));

        btnGenerarVenta.setBackground(new java.awt.Color(51, 51, 51));
        btnGenerarVenta.setFont(new java.awt.Font("Helvetica Neue", 1, 18)); // NOI18N
        btnGenerarVenta.setForeground(new java.awt.Color(0, 0, 0));
        btnGenerarVenta.setText("PAGAR $");
        btnGenerarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarVentaActionPerformed(evt);
            }
        });
        jPanel2.add(btnGenerarVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 400, 130, 60));

        jLabel10.setFont(new java.awt.Font("Helvetica Neue", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/money.png"))); // NOI18N
        jLabel10.setText("Total a Pagar:");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 420, -1, -1));

        LabelTotal.setFont(new java.awt.Font("Helvetica Neue", 0, 18)); // NOI18N
        LabelTotal.setText("-----");
        jPanel2.add(LabelTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 420, 80, 30));

        txtIdCV.setBackground(new java.awt.Color(255, 255, 255));
        txtIdCV.setForeground(new java.awt.Color(255, 255, 255));
        txtIdCV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdCVActionPerformed(evt);
            }
        });
        jPanel2.add(txtIdCV, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 570, 10, 10));

        txtIdPro.setBackground(new java.awt.Color(255, 255, 255));
        txtIdPro.setForeground(new java.awt.Color(51, 51, 51));
        txtIdPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdProActionPerformed(evt);
            }
        });
        jPanel2.add(txtIdPro, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 567, 10, 10));

        btnGraficar.setBackground(new java.awt.Color(255, 255, 255));
        btnGraficar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/aaas (1).jpeg"))); // NOI18N
        btnGraficar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGraficarActionPerformed(evt);
            }
        });
        jPanel2.add(btnGraficar, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 80, 70, -1));

        Midate.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.add(Midate, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 80, 210, 40));

        jLabel11.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Cancelar la Venta:");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 50, -1, -1));

        jPanel14.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, -1, 2));

        jPanel19.setBackground(new java.awt.Color(0, 0, 204));

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, -1, 2));

        jPanel20.setBackground(new java.awt.Color(0, 0, 204));

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 190, Short.MAX_VALUE)
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 100, 190, 2));

        jPanel21.setBackground(new java.awt.Color(0, 0, 204));

        javax.swing.GroupLayout jPanel21Layout = new javax.swing.GroupLayout(jPanel21);
        jPanel21.setLayout(jPanel21Layout);
        jPanel21Layout.setHorizontalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );
        jPanel21Layout.setVerticalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 100, 40, 2));

        jPanel22.setBackground(new java.awt.Color(0, 0, 204));

        javax.swing.GroupLayout jPanel22Layout = new javax.swing.GroupLayout(jPanel22);
        jPanel22.setLayout(jPanel22Layout);
        jPanel22Layout.setHorizontalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );
        jPanel22Layout.setVerticalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 100, 80, 2));

        jPanel23.setBackground(new java.awt.Color(0, 0, 204));

        javax.swing.GroupLayout jPanel23Layout = new javax.swing.GroupLayout(jPanel23);
        jPanel23.setLayout(jPanel23Layout);
        jPanel23Layout.setHorizontalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 85, Short.MAX_VALUE)
        );
        jPanel23Layout.setVerticalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 140, 85, 2));

        jLabel15.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 0, 0));
        jLabel15.setText("Grafica de ventas:");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 50, -1, -1));

        jLabel34.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(0, 0, 0));
        jLabel34.setText("Seleccionar fecha:");
        jPanel2.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 50, -1, -1));

        jLabel74.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel74.setForeground(new java.awt.Color(0, 0, 0));
        jLabel74.setText("Código");
        jPanel2.add(jLabel74, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, -1, -1));

        jTabbedPane1.addTab("1", jPanel2);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TableProveedor.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        TableProveedor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "NOMBRE", "TELEFONO", "DIRECCION", "CORREO"
            }
        ));
        TableProveedor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableProveedorMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(TableProveedor);
        if (TableProveedor.getColumnModel().getColumnCount() > 0) {
            TableProveedor.getColumnModel().getColumn(0).setPreferredWidth(20);
        }

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 50, 760, 460));

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel18.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(0, 0, 0));
        jLabel18.setText("ID:");
        jPanel10.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 80, 40));

        txtNombreproveedor.setBackground(new java.awt.Color(255, 255, 255));
        txtNombreproveedor.setForeground(new java.awt.Color(0, 0, 0));
        txtNombreproveedor.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        txtNombreproveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreproveedorActionPerformed(evt);
            }
        });
        txtNombreproveedor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNombreproveedorKeyPressed(evt);
            }
        });
        jPanel10.add(txtNombreproveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, 138, 30));

        btnguardarProveedor.setBackground(new java.awt.Color(255, 255, 255));
        btnguardarProveedor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/aggg (1).png"))); // NOI18N
        btnguardarProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnguardarProveedorActionPerformed(evt);
            }
        });
        jPanel10.add(btnguardarProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 400, 50, 50));

        btnEditarProveedor.setBackground(new java.awt.Color(255, 255, 255));
        btnEditarProveedor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/ac (1).png"))); // NOI18N
        btnEditarProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarProveedorActionPerformed(evt);
            }
        });
        jPanel10.add(btnEditarProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 400, 50, 50));

        btnNuevoProveedor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/afff (1).jpeg"))); // NOI18N
        btnNuevoProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoProveedorActionPerformed(evt);
            }
        });
        jPanel10.add(btnNuevoProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 400, 50, 50));

        jPanel38.setBackground(new java.awt.Color(0, 204, 0));

        jLabel33.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(255, 255, 255));
        jLabel33.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel33.setText("Nuevo Proveedor");

        javax.swing.GroupLayout jPanel38Layout = new javax.swing.GroupLayout(jPanel38);
        jPanel38.setLayout(jPanel38Layout);
        jPanel38Layout.setHorizontalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel33, javax.swing.GroupLayout.DEFAULT_SIZE, 270, Short.MAX_VALUE)
        );
        jPanel38Layout.setVerticalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel38Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel33, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel10.add(jPanel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 50));

        jLabel43.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(0, 0, 0));
        jLabel43.setText("Nombre:");
        jPanel10.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, -1, -1));

        txtBuscaProv.setBackground(new java.awt.Color(255, 255, 255));
        txtBuscaProv.setForeground(new java.awt.Color(0, 0, 0));
        txtBuscaProv.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 255), 1, true));
        txtBuscaProv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscaProvActionPerformed(evt);
            }
        });
        txtBuscaProv.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtBuscaProvKeyPressed(evt);
            }
        });
        jPanel10.add(txtBuscaProv, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 300, 80, 30));

        jLabel49.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel49.setForeground(new java.awt.Color(0, 0, 0));
        jLabel49.setText("Telefono:");
        jPanel10.add(jLabel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        jLabel50.setBackground(new java.awt.Color(255, 255, 255));
        jLabel50.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel50.setForeground(new java.awt.Color(0, 0, 0));
        jLabel50.setText("Direccion:");
        jPanel10.add(jLabel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, -1, -1));

        txtTelefono.setBackground(new java.awt.Color(255, 255, 255));
        txtTelefono.setForeground(new java.awt.Color(0, 0, 0));
        txtTelefono.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        txtTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefonoActionPerformed(evt);
            }
        });
        txtTelefono.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtTelefonoKeyPressed(evt);
            }
        });
        jPanel10.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 90, 138, 30));

        txtDir.setBackground(new java.awt.Color(255, 255, 255));
        txtDir.setForeground(new java.awt.Color(0, 0, 0));
        txtDir.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        jPanel10.add(txtDir, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 170, 138, 30));

        jLabel51.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel51.setForeground(new java.awt.Color(0, 0, 0));
        jLabel51.setText("Correo:");
        jPanel10.add(jLabel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        txtCorr.setBackground(new java.awt.Color(255, 255, 255));
        txtCorr.setForeground(new java.awt.Color(0, 0, 0));
        txtCorr.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jPanel10.add(txtCorr, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 210, 138, 30));

        jLabel52.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel52.setForeground(new java.awt.Color(0, 0, 0));
        jLabel52.setText("Nuevo");
        jPanel10.add(jLabel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 370, -1, -1));

        jLabel53.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel53.setForeground(new java.awt.Color(0, 0, 0));
        jLabel53.setText("Nombre o");
        jPanel10.add(jLabel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 80, 40));

        btnBUSCARPROVEEDOR.setBackground(new java.awt.Color(204, 204, 204));
        btnBUSCARPROVEEDOR.setForeground(new java.awt.Color(0, 0, 0));
        btnBUSCARPROVEEDOR.setText("Buscar");
        btnBUSCARPROVEEDOR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBUSCARPROVEEDORActionPerformed(evt);
            }
        });
        jPanel10.add(btnBUSCARPROVEEDOR, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 300, 80, -1));

        btnEliminarProveedor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/ad (1).jpeg"))); // NOI18N
        btnEliminarProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarProveedorActionPerformed(evt);
            }
        });
        jPanel10.add(btnEliminarProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 400, 50, 50));

        jLabel61.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel61.setForeground(new java.awt.Color(0, 0, 0));
        jLabel61.setText("Buscar un Proveedor:");
        jPanel10.add(jLabel61, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 260, -1, -1));

        jLabel62.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel62.setForeground(new java.awt.Color(0, 0, 0));
        jLabel62.setText("Guardar");
        jPanel10.add(jLabel62, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, -1, -1));

        jLabel63.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel63.setForeground(new java.awt.Color(0, 0, 0));
        jLabel63.setText("Actualizar");
        jPanel10.add(jLabel63, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 370, -1, -1));

        jLabel64.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel64.setForeground(new java.awt.Color(0, 0, 0));
        jLabel64.setText("Eliminar");
        jPanel10.add(jLabel64, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 370, -1, -1));

        jPanel4.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 270, 510));

        txtIdProveedor.setBackground(new java.awt.Color(255, 255, 255));
        txtIdProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdProveedorActionPerformed(evt);
            }
        });
        jPanel4.add(txtIdProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 567, 10, 10));

        jTabbedPane1.addTab("2", jPanel4);

        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TableProducto.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        TableProducto.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "CODIGO", "NOM_PRODUCTO", "PROVEEDOR", "EXISTENCIA", "PRECIO_V"
            }
        ));
        TableProducto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableProductoMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(TableProducto);
        if (TableProducto.getColumnModel().getColumnCount() > 0) {
            TableProducto.getColumnModel().getColumn(0).setPreferredWidth(20);
            TableProducto.getColumnModel().getColumn(1).setPreferredWidth(50);
            TableProducto.getColumnModel().getColumn(2).setPreferredWidth(100);
            TableProducto.getColumnModel().getColumn(3).setPreferredWidth(60);
            TableProducto.getColumnModel().getColumn(4).setPreferredWidth(40);
        }

        jPanel5.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 50, 760, 500));

        txtIdproducto.setBackground(new java.awt.Color(0, 0, 153));
        jPanel5.add(txtIdproducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(223, 25, 20, -1));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setForeground(new java.awt.Color(0, 0, 153));
        jPanel11.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel22.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(0, 0, 0));
        jLabel22.setText("Código:");
        jPanel11.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, -1, -1));

        txtCodigoPro.setBackground(new java.awt.Color(255, 255, 255));
        txtCodigoPro.setForeground(new java.awt.Color(0, 0, 0));
        txtCodigoPro.setBorder(null);
        txtCodigoPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodigoProActionPerformed(evt);
            }
        });
        txtCodigoPro.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodigoProKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCodigoProKeyTyped(evt);
            }
        });
        jPanel11.add(txtCodigoPro, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 80, 130, 30));

        jLabel23.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(0, 0, 0));
        jLabel23.setText("Nom_pro");
        jPanel11.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 70, -1));

        txtDesPro.setBackground(new java.awt.Color(255, 255, 255));
        txtDesPro.setForeground(new java.awt.Color(0, 0, 0));
        txtDesPro.setBorder(null);
        txtDesPro.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtDesProKeyPressed(evt);
            }
        });
        jPanel11.add(txtDesPro, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, 130, 30));

        jLabel24.setFont(new java.awt.Font("Tahoma", 3, 10)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(0, 0, 0));
        jLabel24.setText("Eliminar");
        jPanel11.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 430, -1, -1));

        txtCantPro.setBackground(new java.awt.Color(255, 255, 255));
        txtCantPro.setForeground(new java.awt.Color(0, 0, 0));
        txtCantPro.setBorder(null);
        jPanel11.add(txtCantPro, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 180, 130, 30));

        txtPrecioPro.setBackground(new java.awt.Color(255, 255, 255));
        txtPrecioPro.setForeground(new java.awt.Color(0, 0, 0));
        txtPrecioPro.setBorder(null);
        txtPrecioPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPrecioProActionPerformed(evt);
            }
        });
        txtPrecioPro.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPrecioProKeyTyped(evt);
            }
        });
        jPanel11.add(txtPrecioPro, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 230, 130, 30));

        jLabel26.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(0, 0, 0));
        jLabel26.setText("Codigo o");
        jPanel11.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, -1, -1));

        cbxProveedorPro.setBackground(new java.awt.Color(255, 255, 255));
        cbxProveedorPro.setForeground(new java.awt.Color(0, 0, 0));
        cbxProveedorPro.setBorder(null);
        cbxProveedorPro.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbxProveedorProItemStateChanged(evt);
            }
        });
        cbxProveedorPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxProveedorProActionPerformed(evt);
            }
        });
        jPanel11.add(cbxProveedorPro, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 290, 130, 30));

        btnGuardarpro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/aggg (1).png"))); // NOI18N
        btnGuardarpro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarproActionPerformed(evt);
            }
        });
        jPanel11.add(btnGuardarpro, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 450, 50, 50));

        btnEditarpro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/ac (1).png"))); // NOI18N
        btnEditarpro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarproActionPerformed(evt);
            }
        });
        jPanel11.add(btnEditarpro, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 450, 50, 50));

        btnEliminarPro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/ad (1).jpeg"))); // NOI18N
        btnEliminarPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarProActionPerformed(evt);
            }
        });
        jPanel11.add(btnEliminarPro, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 450, 50, 50));

        btnNuevoPro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/afff (1).jpeg"))); // NOI18N
        btnNuevoPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoProActionPerformed(evt);
            }
        });
        jPanel11.add(btnNuevoPro, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 450, 50, 50));

        jPanel30.setBackground(new java.awt.Color(0, 110, 255));

        jPanel46.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel46Layout = new javax.swing.GroupLayout(jPanel46);
        jPanel46.setLayout(jPanel46Layout);
        jPanel46Layout.setHorizontalGroup(
            jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 130, Short.MAX_VALUE)
        );
        jPanel46Layout.setVerticalGroup(
            jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel30Layout = new javax.swing.GroupLayout(jPanel30);
        jPanel30.setLayout(jPanel30Layout);
        jPanel30Layout.setHorizontalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 142, Short.MAX_VALUE)
            .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel30Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel46, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jPanel30Layout.setVerticalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 12, Short.MAX_VALUE)
            .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel30Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel46, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        jPanel11.add(jPanel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 110, 130, 2));

        jPanel31.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel31Layout = new javax.swing.GroupLayout(jPanel31);
        jPanel31.setLayout(jPanel31Layout);
        jPanel31Layout.setHorizontalGroup(
            jPanel31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 130, Short.MAX_VALUE)
        );
        jPanel31Layout.setVerticalGroup(
            jPanel31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        jPanel11.add(jPanel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 160, 130, 2));

        jPanel32.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel32Layout = new javax.swing.GroupLayout(jPanel32);
        jPanel32.setLayout(jPanel32Layout);
        jPanel32Layout.setHorizontalGroup(
            jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 130, Short.MAX_VALUE)
        );
        jPanel32Layout.setVerticalGroup(
            jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel11.add(jPanel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 210, 130, -1));

        jPanel33.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel33Layout = new javax.swing.GroupLayout(jPanel33);
        jPanel33.setLayout(jPanel33Layout);
        jPanel33Layout.setHorizontalGroup(
            jPanel33Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 130, Short.MAX_VALUE)
        );
        jPanel33Layout.setVerticalGroup(
            jPanel33Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        jPanel11.add(jPanel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 260, 130, 2));

        jPanel39.setBackground(new java.awt.Color(0, 0, 153));

        jLabel40.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(255, 255, 255));
        jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel40.setText("Registro de Productos");

        javax.swing.GroupLayout jPanel39Layout = new javax.swing.GroupLayout(jPanel39);
        jPanel39.setLayout(jPanel39Layout);
        jPanel39Layout.setHorizontalGroup(
            jPanel39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel40, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
        );
        jPanel39Layout.setVerticalGroup(
            jPanel39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel39Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel40, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel11.add(jPanel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 50));

        jLabel41.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(0, 0, 0));
        jLabel41.setText("Precio_V:");
        jPanel11.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 240, -1, -1));

        jPanel49.setBackground(new java.awt.Color(0, 110, 255));
        jPanel49.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 1, new java.awt.Color(0, 102, 255)));

        jPanel50.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel50Layout = new javax.swing.GroupLayout(jPanel50);
        jPanel50.setLayout(jPanel50Layout);
        jPanel50Layout.setHorizontalGroup(
            jPanel50Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 130, Short.MAX_VALUE)
        );
        jPanel50Layout.setVerticalGroup(
            jPanel50Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel49Layout = new javax.swing.GroupLayout(jPanel49);
        jPanel49.setLayout(jPanel49Layout);
        jPanel49Layout.setHorizontalGroup(
            jPanel49Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel49Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel49Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel49Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel50, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jPanel49Layout.setVerticalGroup(
            jPanel49Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel12)
            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(jPanel49Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel49Layout.createSequentialGroup()
                    .addContainerGap(13, Short.MAX_VALUE)
                    .addComponent(jPanel50, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(14, Short.MAX_VALUE)))
        );

        jPanel11.add(jPanel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -28, 10, -1));

        jLabel47.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(0, 0, 0));
        jLabel47.setText("Proveedor:");
        jPanel11.add(jLabel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, -1, -1));

        txtBuscaCode.setBackground(new java.awt.Color(255, 255, 255));
        txtBuscaCode.setForeground(new java.awt.Color(0, 0, 0));
        txtBuscaCode.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        txtBuscaCode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscaCodeActionPerformed(evt);
            }
        });
        txtBuscaCode.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtBuscaCodeKeyPressed(evt);
            }
        });
        jPanel11.add(txtBuscaCode, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 380, 80, 30));

        jLabel48.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(0, 0, 0));
        jLabel48.setText("Buscar Producto:");
        jPanel11.add(jLabel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 350, -1, -1));

        btbBUSCARPRO.setText("Buscar");
        btbBUSCARPRO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btbBUSCARPROActionPerformed(evt);
            }
        });
        jPanel11.add(btbBUSCARPRO, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 380, -1, -1));

        jLabel54.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel54.setForeground(new java.awt.Color(0, 0, 0));
        jLabel54.setText("Nombre:");
        jPanel11.add(jLabel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, -1, 40));

        jPanel1.setBackground(new java.awt.Color(0, 0, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(130, 2));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 130, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel11.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 218, 130, -1));

        jLabel31.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(0, 0, 0));
        jLabel31.setText("Exist");
        jPanel11.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, -1, -1));

        jLabel65.setFont(new java.awt.Font("Tahoma", 3, 10)); // NOI18N
        jLabel65.setForeground(new java.awt.Color(0, 0, 0));
        jLabel65.setText("Guardar");
        jPanel11.add(jLabel65, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 430, -1, -1));

        jLabel66.setFont(new java.awt.Font("Tahoma", 3, 10)); // NOI18N
        jLabel66.setForeground(new java.awt.Color(0, 0, 0));
        jLabel66.setText("Actualizar");
        jPanel11.add(jLabel66, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 430, -1, 10));

        jLabel67.setFont(new java.awt.Font("Tahoma", 3, 10)); // NOI18N
        jLabel67.setForeground(new java.awt.Color(0, 0, 0));
        jLabel67.setText("Nuevo");
        jPanel11.add(jLabel67, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 430, -1, -1));

        jPanel5.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 250, 550));

        jTabbedPane1.addTab("3", jPanel5);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TableVentas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "VENDEDOR", "TOTAL"
            }
        ));
        TableVentas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableVentasMouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(TableVentas);
        if (TableVentas.getColumnModel().getColumnCount() > 0) {
            TableVentas.getColumnModel().getColumn(0).setPreferredWidth(20);
            TableVentas.getColumnModel().getColumn(1).setPreferredWidth(60);
            TableVentas.getColumnModel().getColumn(2).setPreferredWidth(60);
        }

        jPanel6.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 90, 630, 310));

        txtIdVenta.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.add(txtIdVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 577, 10, 0));

        jLabel16.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(0, 0, 0));
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("Historial Ventas");
        jPanel6.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 30, 280, -1));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel58.setFont(new java.awt.Font("Times New Roman", 2, 14)); // NOI18N
        jLabel58.setForeground(new java.awt.Color(0, 0, 0));
        jLabel58.setText("Buscar por id:");

        jPanel28.setBackground(new java.awt.Color(0, 0, 204));
        jPanel28.setPreferredSize(new java.awt.Dimension(130, 2));

        javax.swing.GroupLayout jPanel28Layout = new javax.swing.GroupLayout(jPanel28);
        jPanel28.setLayout(jPanel28Layout);
        jPanel28Layout.setHorizontalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 130, Short.MAX_VALUE)
        );
        jPanel28Layout.setVerticalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        buscahistorial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                buscahistorialKeyPressed(evt);
            }
        });

        btnPdfVentas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/pdf.png"))); // NOI18N
        btnPdfVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPdfVentasActionPerformed(evt);
            }
        });

        jLabel59.setFont(new java.awt.Font("Times New Roman", 2, 14)); // NOI18N
        jLabel59.setForeground(new java.awt.Color(0, 0, 0));
        jLabel59.setText("Imprimir:");

        CortedelDia.setText("Generar Corte de caja del dia");
        CortedelDia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CortedelDiaActionPerformed(evt);
            }
        });

        CorteMensual.setText("Generar Corte de caja Mensual");
        CorteMensual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CorteMensualActionPerformed(evt);
            }
        });

        CorteSemanal.setText("Generar Corte de caja de la semana");
        CorteSemanal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CorteSemanalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(57, 57, 57)
                                        .addComponent(jLabel58)
                                        .addGap(52, 52, 52))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(buscahistorial, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(26, 26, 26)))
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnPdfVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel59)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(35, 35, 35)
                                .addComponent(jPanel28, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 68, Short.MAX_VALUE))
                    .addComponent(CorteSemanal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(CortedelDia, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(CorteMensual, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel58)
                    .addComponent(jLabel59, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnPdfVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buscahistorial, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel28, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addComponent(CortedelDia)
                .addGap(18, 18, 18)
                .addComponent(CorteSemanal)
                .addGap(18, 18, 18)
                .addComponent(CorteMensual)
                .addContainerGap())
        );

        jPanel6.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 320, 280));

        jTabbedPane1.addTab("4", jPanel6);

        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel35.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(0, 0, 255));
        jLabel35.setText("Password");
        jPanel13.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 163, -1, -1));

        txtCorreo.setBackground(new java.awt.Color(255, 255, 255));
        txtCorreo.setForeground(new java.awt.Color(0, 0, 0));
        txtCorreo.setBorder(null);
        txtCorreo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCorreoActionPerformed(evt);
            }
        });
        txtCorreo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCorreoKeyPressed(evt);
            }
        });
        jPanel13.add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 226, 30));

        txtPass.setBackground(new java.awt.Color(255, 255, 255));
        txtPass.setForeground(new java.awt.Color(0, 0, 0));
        txtPass.setBorder(null);
        jPanel13.add(txtPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 182, 226, 30));

        btnNuevoUsuario.setBackground(new java.awt.Color(0, 0, 204));
        btnNuevoUsuario.setFont(new java.awt.Font("Times New Roman", 1, 13)); // NOI18N
        btnNuevoUsuario.setForeground(new java.awt.Color(0, 0, 0));
        btnNuevoUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/aggg (1).png"))); // NOI18N
        btnNuevoUsuario.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnNuevoUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoUsuarioActionPerformed(evt);
            }
        });
        jPanel13.add(btnNuevoUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, 50, 50));

        jLabel36.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(0, 0, 255));
        jLabel36.setText("Nombre:");
        jPanel13.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 219, -1, -1));

        txtNameUs.setBackground(new java.awt.Color(255, 255, 255));
        txtNameUs.setForeground(new java.awt.Color(0, 0, 0));
        txtNameUs.setBorder(null);
        txtNameUs.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNameUsKeyPressed(evt);
            }
        });
        jPanel13.add(txtNameUs, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 243, 226, 30));

        jLabel37.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(0, 0, 255));
        jLabel37.setText("Nombre:");
        jPanel13.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 370, -1, -1));

        cbxRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador", "Asistente" }));
        cbxRol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxRolActionPerformed(evt);
            }
        });
        jPanel13.add(cbxRol, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 304, 226, 30));

        jPanel15.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel13.add(jPanel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 156, 226, 2));

        jPanel16.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel13.add(jPanel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 212, 226, 2));

        jPanel17.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel13.add(jPanel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 273, 226, 2));

        jPanel18.setBackground(new java.awt.Color(0, 0, 204));

        jLabel39.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(255, 255, 255));
        jLabel39.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel39.setText("Nuevo Usuario");

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel39, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel39)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel13.add(jPanel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 280, 60));

        btnIniciar1.setBackground(new java.awt.Color(255, 255, 255));
        btnIniciar1.setFont(new java.awt.Font("Times New Roman", 1, 13)); // NOI18N
        btnIniciar1.setForeground(new java.awt.Color(0, 0, 0));
        btnIniciar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/afff (1).jpeg"))); // NOI18N
        btnIniciar1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnIniciar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciar1ActionPerformed(evt);
            }
        });
        jPanel13.add(btnIniciar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 440, 50, 50));

        btnEliminarUsuario.setBackground(new java.awt.Color(255, 255, 255));
        btnEliminarUsuario.setFont(new java.awt.Font("Times New Roman", 1, 13)); // NOI18N
        btnEliminarUsuario.setForeground(new java.awt.Color(0, 0, 0));
        btnEliminarUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/ad (1).jpeg"))); // NOI18N
        btnEliminarUsuario.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnEliminarUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarUsuarioActionPerformed(evt);
            }
        });
        jPanel13.add(btnEliminarUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 440, 50, 50));

        btnEditarUsuario.setBackground(new java.awt.Color(255, 255, 255));
        btnEditarUsuario.setFont(new java.awt.Font("Times New Roman", 1, 13)); // NOI18N
        btnEditarUsuario.setForeground(new java.awt.Color(0, 0, 0));
        btnEditarUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/ac (1).png"))); // NOI18N
        btnEditarUsuario.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnEditarUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarUsuarioActionPerformed(evt);
            }
        });
        jPanel13.add(btnEditarUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 440, 50, 50));

        jLabel55.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel55.setForeground(new java.awt.Color(0, 0, 255));
        jLabel55.setText("Correo Electrónico");
        jPanel13.add(jLabel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 102, -1, -1));

        txtIdUs.setBackground(new java.awt.Color(255, 255, 255));
        txtIdUs.setForeground(new java.awt.Color(0, 0, 0));
        txtIdUs.setBorder(null);
        txtIdUs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdUsActionPerformed(evt);
            }
        });
        jPanel13.add(txtIdUs, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 510, 10, 10));

        txtBuscaUsuario.setBackground(new java.awt.Color(255, 255, 255));
        txtBuscaUsuario.setForeground(new java.awt.Color(0, 0, 0));
        txtBuscaUsuario.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        txtBuscaUsuario.setCaretColor(new java.awt.Color(0, 0, 0));
        txtBuscaUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscaUsuarioActionPerformed(evt);
            }
        });
        txtBuscaUsuario.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtBuscaUsuarioKeyPressed(evt);
            }
        });
        jPanel13.add(txtBuscaUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 360, 80, 30));

        btnBuscaUsuario.setText("Buscar");
        btnBuscaUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaUsuarioActionPerformed(evt);
            }
        });
        jPanel13.add(btnBuscaUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 360, -1, -1));

        jLabel56.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel56.setForeground(new java.awt.Color(0, 0, 255));
        jLabel56.setText("Rol:");
        jPanel13.add(jLabel56, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, -1, -1));

        jLabel57.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel57.setForeground(new java.awt.Color(0, 0, 255));
        jLabel57.setText("ID o");
        jPanel13.add(jLabel57, new org.netbeans.lib.awtextra.AbsoluteConstraints(46, 350, 40, -1));

        jLabel68.setFont(new java.awt.Font("Tahoma", 3, 10)); // NOI18N
        jLabel68.setForeground(new java.awt.Color(0, 0, 0));
        jLabel68.setText("Eliminar");
        jPanel13.add(jLabel68, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 420, -1, -1));

        jLabel69.setFont(new java.awt.Font("Tahoma", 3, 10)); // NOI18N
        jLabel69.setForeground(new java.awt.Color(0, 0, 0));
        jLabel69.setText("Guardar");
        jPanel13.add(jLabel69, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 420, -1, -1));

        jLabel70.setFont(new java.awt.Font("Tahoma", 3, 10)); // NOI18N
        jLabel70.setForeground(new java.awt.Color(0, 0, 0));
        jLabel70.setText("Actualizar");
        jPanel13.add(jLabel70, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 420, -1, -1));

        jLabel71.setFont(new java.awt.Font("Tahoma", 3, 10)); // NOI18N
        jLabel71.setForeground(new java.awt.Color(0, 0, 0));
        jLabel71.setText("Nuevo");
        jPanel13.add(jLabel71, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 420, -1, -1));

        jPanel12.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 280, 520));

        TableUsuarios.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        TableUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "NOMBRE", "CORREO", "ROL"
            }
        ));
        TableUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableUsuariosMouseClicked(evt);
            }
        });
        jScrollPane6.setViewportView(TableUsuarios);

        jPanel12.add(jScrollPane6, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 40, 740, 480));

        jTabbedPane1.addTab("5", jPanel12);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel32.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(0, 0, 0));
        jLabel32.setText("Modelorama - Iguala ");
        jPanel7.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 20, -1, -1));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtIdConfig.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.add(txtIdConfig, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 290, 24, -1));

        jLabel30.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(0, 0, 0));
        jLabel30.setText("Dirección");
        jPanel8.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, -1));

        jLabel29.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(0, 0, 0));
        jLabel29.setText("Teléfono");
        jPanel8.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 120, -1, -1));

        txtTelefonoConfig.setBackground(new java.awt.Color(255, 255, 255));
        txtTelefonoConfig.setForeground(new java.awt.Color(0, 0, 0));
        txtTelefonoConfig.setBorder(null);
        jPanel8.add(txtTelefonoConfig, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 150, 218, 30));

        txtDireccionConfig.setBackground(new java.awt.Color(255, 255, 255));
        txtDireccionConfig.setForeground(new java.awt.Color(0, 0, 0));
        txtDireccionConfig.setBorder(null);
        txtDireccionConfig.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDireccionConfigActionPerformed(evt);
            }
        });
        jPanel8.add(txtDireccionConfig, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 147, 30));

        txtMensaje.setBackground(new java.awt.Color(255, 255, 255));
        txtMensaje.setForeground(new java.awt.Color(0, 0, 0));
        txtMensaje.setBorder(null);
        jPanel8.add(txtMensaje, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, 400, 30));

        jLabel27.setBackground(new java.awt.Color(255, 255, 255));
        jLabel27.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(0, 0, 0));
        jLabel27.setText("ID:");
        jPanel8.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, -1, -1));

        txtRucConfig.setBackground(new java.awt.Color(255, 255, 255));
        txtRucConfig.setForeground(new java.awt.Color(0, 0, 0));
        txtRucConfig.setBorder(null);
        jPanel8.add(txtRucConfig, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 147, 30));

        jLabel28.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(0, 0, 0));
        jLabel28.setText("Nombre");
        jPanel8.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 30, -1, -1));

        txtNombreConfig.setBackground(new java.awt.Color(255, 255, 255));
        txtNombreConfig.setForeground(new java.awt.Color(0, 0, 0));
        txtNombreConfig.setBorder(null);
        jPanel8.add(txtNombreConfig, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 60, 220, 30));

        jPanel41.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel41Layout = new javax.swing.GroupLayout(jPanel41);
        jPanel41.setLayout(jPanel41Layout);
        jPanel41Layout.setHorizontalGroup(
            jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel41Layout.setVerticalGroup(
            jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel8.add(jPanel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 147, 2));

        jPanel42.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel42Layout = new javax.swing.GroupLayout(jPanel42);
        jPanel42.setLayout(jPanel42Layout);
        jPanel42Layout.setHorizontalGroup(
            jPanel42Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel42Layout.setVerticalGroup(
            jPanel42Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel8.add(jPanel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 147, 2));

        jPanel43.setBackground(new java.awt.Color(0, 110, 255));

        jPanel53.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel53Layout = new javax.swing.GroupLayout(jPanel53);
        jPanel53.setLayout(jPanel53Layout);
        jPanel53Layout.setHorizontalGroup(
            jPanel53Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jPanel53Layout.setVerticalGroup(
            jPanel53Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel43Layout = new javax.swing.GroupLayout(jPanel43);
        jPanel43.setLayout(jPanel43Layout);
        jPanel43Layout.setHorizontalGroup(
            jPanel43Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 412, Short.MAX_VALUE)
            .addGroup(jPanel43Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel43Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel53, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jPanel43Layout.setVerticalGroup(
            jPanel43Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 8, Short.MAX_VALUE)
            .addGroup(jPanel43Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel43Layout.createSequentialGroup()
                    .addGap(2, 2, 2)
                    .addComponent(jPanel53, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        jPanel8.add(jPanel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 400, 2));

        jPanel44.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel44Layout = new javax.swing.GroupLayout(jPanel44);
        jPanel44.setLayout(jPanel44Layout);
        jPanel44Layout.setHorizontalGroup(
            jPanel44Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel44Layout.setVerticalGroup(
            jPanel44Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel8.add(jPanel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 90, 220, 2));

        jPanel45.setBackground(new java.awt.Color(0, 110, 255));

        javax.swing.GroupLayout jPanel45Layout = new javax.swing.GroupLayout(jPanel45);
        jPanel45.setLayout(jPanel45Layout);
        jPanel45Layout.setHorizontalGroup(
            jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel45Layout.setVerticalGroup(
            jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel8.add(jPanel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 180, 220, 2));

        jLabel60.setFont(new java.awt.Font("Times New Roman", 3, 14)); // NOI18N
        jLabel60.setForeground(new java.awt.Color(0, 0, 0));
        jLabel60.setText("Mensaje");
        jPanel8.add(jLabel60, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, -1, -1));

        txtDireccionConfig2.setBackground(new java.awt.Color(255, 255, 255));
        txtDireccionConfig2.setForeground(new java.awt.Color(0, 0, 0));
        txtDireccionConfig2.setBorder(null);
        txtDireccionConfig2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDireccionConfig2ActionPerformed(evt);
            }
        });
        jPanel8.add(txtDireccionConfig2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 147, 30));

        jPanel7.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 80, 420, 310));

        jLabel21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/Modelorama (2).jpeg"))); // NOI18N
        jPanel7.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 130, 440, 250));

        javax.swing.GroupLayout jPanel40Layout = new javax.swing.GroupLayout(jPanel40);
        jPanel40.setLayout(jPanel40Layout);
        jPanel40Layout.setHorizontalGroup(
            jPanel40Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel40Layout.setVerticalGroup(
            jPanel40Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        jPanel7.add(jPanel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 160, -1, 10));

        btnActualizarConfig.setBackground(new java.awt.Color(0, 0, 153));
        btnActualizarConfig.setFont(new java.awt.Font("Times New Roman", 1, 13)); // NOI18N
        btnActualizarConfig.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizarConfig.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/config.png"))); // NOI18N
        btnActualizarConfig.setText("ACTUALIZAR");
        btnActualizarConfig.setBorder(null);
        btnActualizarConfig.setFocusable(false);
        btnActualizarConfig.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarConfigActionPerformed(evt);
            }
        });
        jPanel7.add(btnActualizarConfig, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 420, 180, 35));

        jTabbedPane1.addTab("6", jPanel7);

        jPanel54.setBackground(new java.awt.Color(255, 255, 255));
        jPanel54.setForeground(new java.awt.Color(255, 255, 255));

        jLabel72.setBackground(new java.awt.Color(255, 255, 255));
        jLabel72.setForeground(new java.awt.Color(255, 255, 255));
        jLabel72.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/am (1).jpeg"))); // NOI18N

        jLabel73.setFont(new java.awt.Font("Apple Braille", 0, 48)); // NOI18N
        jLabel73.setForeground(new java.awt.Color(7, 27, 64));
        jLabel73.setText("Av. General Alvaro Obregon #69");

        javax.swing.GroupLayout jPanel54Layout = new javax.swing.GroupLayout(jPanel54);
        jPanel54.setLayout(jPanel54Layout);
        jPanel54Layout.setHorizontalGroup(
            jPanel54Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel54Layout.createSequentialGroup()
                .addContainerGap(219, Short.MAX_VALUE)
                .addGroup(jPanel54Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel54Layout.createSequentialGroup()
                        .addComponent(jLabel72)
                        .addGap(250, 250, 250))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel54Layout.createSequentialGroup()
                        .addComponent(jLabel73)
                        .addGap(194, 194, 194))))
        );
        jPanel54Layout.setVerticalGroup(
            jPanel54Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel54Layout.createSequentialGroup()
                .addGap(121, 121, 121)
                .addComponent(jLabel72)
                .addGap(18, 18, 18)
                .addComponent(jLabel73)
                .addContainerGap(397, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("7", jPanel54);

        javax.swing.GroupLayout jPanel47Layout = new javax.swing.GroupLayout(jPanel47);
        jPanel47.setLayout(jPanel47Layout);
        jPanel47Layout.setHorizontalGroup(
            jPanel47Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel47Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel47Layout.setVerticalGroup(
            jPanel47Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel47Layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 90, 1150, 610));

        jPanel9.setBackground(new java.awt.Color(0, 0, 153));

        jLabel13.setBackground(new java.awt.Color(0, 0, 204));
        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/Modelorama-Logo-Vector-Logo-Vector.svg-.png"))); // NOI18N

        btnNuevaVenta.setBackground(new java.awt.Color(255, 255, 255));
        btnNuevaVenta.setFont(new java.awt.Font("Kailasa", 1, 18)); // NOI18N
        btnNuevaVenta.setForeground(new java.awt.Color(0, 0, 0));
        btnNuevaVenta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/din (1) (1).png"))); // NOI18N
        btnNuevaVenta.setText("    Realizar Venta");
        btnNuevaVenta.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnNuevaVenta.setFocusable(false);
        btnNuevaVenta.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNuevaVenta.setVerifyInputWhenFocusTarget(false);
        btnNuevaVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevaVentaActionPerformed(evt);
            }
        });

        jLabel42.setFont(new java.awt.Font("Helvetica Neue", 1, 18)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(255, 255, 255));
        jLabel42.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel42.setText("Usuario");

        LabelVendedor.setBackground(new java.awt.Color(255, 204, 0));
        LabelVendedor.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        LabelVendedor.setForeground(new java.awt.Color(255, 255, 255));
        LabelVendedor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LabelVendedor.setText("Administrador");

        btnProveedor.setBackground(new java.awt.Color(255, 255, 255));
        btnProveedor.setFont(new java.awt.Font("Kailasa", 1, 18)); // NOI18N
        btnProveedor.setForeground(new java.awt.Color(0, 0, 0));
        btnProveedor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/4237554 (1).png"))); // NOI18N
        btnProveedor.setText("     Proveedor");
        btnProveedor.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnProveedor.setFocusable(false);
        btnProveedor.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnProveedor.setVerifyInputWhenFocusTarget(false);
        btnProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProveedorActionPerformed(evt);
            }
        });

        btnProductos.setBackground(new java.awt.Color(255, 255, 255));
        btnProductos.setFont(new java.awt.Font("Kailasa", 1, 18)); // NOI18N
        btnProductos.setForeground(new java.awt.Color(0, 0, 0));
        btnProductos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/cervezas (1).png"))); // NOI18N
        btnProductos.setText("      Productos");
        btnProductos.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnProductos.setFocusable(false);
        btnProductos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnProductos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnProductosMouseClicked(evt);
            }
        });
        btnProductos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProductosActionPerformed(evt);
            }
        });

        btnVentas.setBackground(new java.awt.Color(255, 255, 255));
        btnVentas.setFont(new java.awt.Font("Kailasa", 1, 18)); // NOI18N
        btnVentas.setForeground(new java.awt.Color(0, 0, 0));
        btnVentas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/cer (1).jpeg"))); // NOI18N
        btnVentas.setText(" Historial de ventas");
        btnVentas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnVentas.setFocusable(false);
        btnVentas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVentasActionPerformed(evt);
            }
        });

        btnUsuarios.setBackground(new java.awt.Color(255, 255, 255));
        btnUsuarios.setFont(new java.awt.Font("Kailasa", 1, 18)); // NOI18N
        btnUsuarios.setForeground(new java.awt.Color(0, 0, 0));
        btnUsuarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/admin (1).png"))); // NOI18N
        btnUsuarios.setText("      Usuarios");
        btnUsuarios.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnUsuarios.setFocusable(false);
        btnUsuarios.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuariosActionPerformed(evt);
            }
        });

        btnConfig.setBackground(new java.awt.Color(255, 255, 255));
        btnConfig.setFont(new java.awt.Font("Kailasa", 1, 18)); // NOI18N
        btnConfig.setForeground(new java.awt.Color(0, 0, 0));
        btnConfig.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Img/cof (1).png"))); // NOI18N
        btnConfig.setText("   Configuracion");
        btnConfig.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnConfig.setFocusable(false);
        btnConfig.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnConfig.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfigActionPerformed(evt);
            }
        });

        btnsalir.setBackground(new java.awt.Color(255, 255, 255));
        btnsalir.setFont(new java.awt.Font("Kailasa", 1, 18)); // NOI18N
        btnsalir.setForeground(new java.awt.Color(255, 0, 0));
        btnsalir.setText("SALIR");
        btnsalir.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnsalir.setFocusable(false);
        btnsalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsalirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addComponent(btnProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(LabelVendedor, javax.swing.GroupLayout.DEFAULT_SIZE, 257, Short.MAX_VALUE)
                                    .addComponent(jLabel42, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addGap(29, 29, 29)
                                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(btnsalir, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnVentas, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 273, Short.MAX_VALUE)
                                .addComponent(btnUsuarios, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 273, Short.MAX_VALUE)
                                .addComponent(btnConfig, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 273, Short.MAX_VALUE))
                            .addComponent(btnProductos, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnNuevaVenta, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel42)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(LabelVendedor)
                .addGap(18, 18, 18)
                .addComponent(btnProductos, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnNuevaVenta)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnUsuarios)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnConfig)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnsalir, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(102, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 760));

        jPanel26.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel26Layout = new javax.swing.GroupLayout(jPanel26);
        jPanel26.setLayout(jPanel26Layout);
        jPanel26Layout.setHorizontalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        jPanel26Layout.setVerticalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 610, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 90, 10, 610));

        jPanel27.setBackground(new java.awt.Color(255, 204, 0));

        javax.swing.GroupLayout jPanel27Layout = new javax.swing.GroupLayout(jPanel27);
        jPanel27.setLayout(jPanel27Layout);
        jPanel27Layout.setHorizontalGroup(
            jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1160, Short.MAX_VALUE)
        );
        jPanel27Layout.setVerticalGroup(
            jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 760, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 0, 1160, 760));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        // TODO add your handling code here:
        //LimpiarTable();
        //ListarCliente();
        //btnEditarCliente.setEnabled(false);
        //btnEliminarCliente.setEnabled(false);
        //LimpiarCliente();
        //jTabbedPane1.setSelectedIndex(1);
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProveedorActionPerformed
        // TODO add your handling code here:
        LimpiarTable();
        ListarProveedor();
        jTabbedPane1.setSelectedIndex(1);/////
        btnEditarProveedor.setEnabled(false);
        btnEliminarProveedor.setEnabled(false);
        LimpiarProveedor();
    }//GEN-LAST:event_btnProveedorActionPerformed

    private void btnProductosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProductosActionPerformed
        // TODO add your handling code here:
        LimpiarTable();
        ListarProductos();
        jTabbedPane1.setSelectedIndex(2);
        btnEditarpro.setEnabled(false);
        btnEliminarPro.setEnabled(false);
        btnGuardarpro.setEnabled(true);
        LimpiarProductos();
        //LabelVendedor.setVisible(false);
    }//GEN-LAST:event_btnProductosActionPerformed

    private void btnNuevaVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevaVentaActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(0);
    }//GEN-LAST:event_btnNuevaVentaActionPerformed

    private void btnConfigActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfigActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(5);
    }//GEN-LAST:event_btnConfigActionPerformed

    private void btnVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVentasActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(3);
        LimpiarTable();
        ListarVentas();
    }//GEN-LAST:event_btnVentasActionPerformed

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(4);
        btnNuevoUsuario.setEnabled(true);
        btnEliminarUsuario.setEnabled(false);
        btnEditarUsuario.setEnabled(false);

        LimpiarTable();
        ListarUsuarios();
    }//GEN-LAST:event_btnUsuariosActionPerformed

    private void btnProductosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnProductosMouseClicked
        // TODO add your handling code here:
        cbxProveedorPro.removeAllItems();
        llenarProveedor();

    }//GEN-LAST:event_btnProductosMouseClicked

    private void llenarDatosClienteVenta() {
    if (!"".equals(txtRucVenta.getText())) {
        int dni = Integer.parseInt(txtRucVenta.getText());
        cl = client.Buscarcliente(dni);
        if (cl.getNombre() != null) {
            txtNombreClienteventa.setText("" + cl.getNombre());
            txtIdCV.setText("" + cl.getId());
        } else {
            txtRucVenta.setText("");
            JOptionPane.showMessageDialog(null, "El cliente no existe");
        }
    }
}
    
    private void txtNombreClienteventaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreClienteventaActionPerformed

    }//GEN-LAST:event_txtNombreClienteventaActionPerformed

    private void txtTelefonoProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoProveedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoProveedorActionPerformed

    private void RucProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RucProveedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_RucProveedorActionPerformed

    private void btnsalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalirActionPerformed

        System.exit(0);
    }//GEN-LAST:event_btnsalirActionPerformed

    private void jToggleButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton1ActionPerformed
    
        // TODO add your handling code here:
    }//GEN-LAST:event_jToggleButton1ActionPerformed

    private void btnActualizarConfigActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarConfigActionPerformed
        // TODO add your handling code here:
        if (!"".equals(txtRucConfig.getText()) || !"".equals(txtNombreConfig.getText()) || !"".equals(txtTelefonoConfig.getText()) || !"".equals(txtDireccionConfig.getText())) {
            conf.setRuc(txtRucConfig.getText());
            conf.setNombre(txtNombreConfig.getText());
            conf.setTelefono(txtTelefonoConfig.getText());
            conf.setDireccion(txtDireccionConfig.getText());
            conf.setMensaje(txtMensaje.getText());
            conf.setId(Integer.parseInt(txtIdConfig.getText()));
            proDao.ModificarDatos(conf);
            JOptionPane.showMessageDialog(null, "Datos de la empresa modificado");
            ListarConfig();
        } else {
            JOptionPane.showMessageDialog(null, "Los campos estan vacios");
        }
    }//GEN-LAST:event_btnActualizarConfigActionPerformed

    private void txtDireccionConfig2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDireccionConfig2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDireccionConfig2ActionPerformed

    private void txtDireccionConfigActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDireccionConfigActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDireccionConfigActionPerformed

    private void TableUsuariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableUsuariosMouseClicked
        // Habilitar botones de editar y eliminar hacer que este metodo se haga publico y mandarlo a
        btnEditarUsuario.setEnabled(true);
        btnEliminarUsuario.setEnabled(true);
        btnNuevoUsuario.setEnabled(false); // Supongo que este botón es para guardar un nuevo usuario, deshabilitado durante la edición
        // Obtener la fila seleccionada
        int fila = TableUsuarios.rowAtPoint(evt.getPoint());
        //txtIdU.setText(TableUsuarios.getValueAt(fila, 0).toString());
        txtIdUs.setText(TableUsuarios.getValueAt(fila, 0).toString());
        txtNameUs.setText(TableUsuarios.getValueAt(fila, 1).toString());
        txtCorreo.setText(TableUsuarios.getValueAt(fila, 2).toString());
        cbxRol.setSelectedItem(TableUsuarios.getValueAt(fila, 3).toString());
    }//GEN-LAST:event_TableUsuariosMouseClicked

    private void btnBuscaUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaUsuarioActionPerformed
        // Verificar si se proporcionó algún criterio de búsqueda
        if (!txtBuscaUsuario.getText().trim().isEmpty() || !txtBuscaUsuario.getText().trim().isEmpty()) {
            // Obtener el texto ingresado por el usuario desde los campos de búsqueda dentro del bloque if
            String idUsuario = txtBuscaUsuario.getText().trim();
            String nombreUsuario = txtBuscaUsuario.getText().trim(); // Cambia txtNombreUsuario al nombre correcto del campo de texto

            // Llamar al método de búsqueda en el DAO de usuarios
            Object[] resultado = login.buscarUsuarios(idUsuario, nombreUsuario);
            login usuario = (login) resultado[0];
            int idUsuarioEncontrado = (int) resultado[1];

            if (usuario != null) {
                // Si se encontró el usuario, mostrarlo en la tabla y en los campos de texto
                //mostrarUsuarioEnTabla(usuario);
                mostrarInfoUsuarioEnCampos(usuario);
                btnEditarUsuario.setEnabled(true);
                btnEliminarUsuario.setEnabled(true);
                btnNuevoUsuario.setEnabled(true);
                seleccionarFilaEnTablaUS(idUsuarioEncontrado);
            } else {
                // Si no se encontraron resultados, mostrar un mensaje indicando esto
                JOptionPane.showMessageDialog(this, "No se encontraron usuarios con los criterios de búsqueda proporcionados.", "No se encontraron resultados", JOptionPane.INFORMATION_MESSAGE);
                // Limpiar la tabla de resultados (si es necesario)
                LimpiaUsuarios();
            }
        } else {
            // Si no se proporcionó ningún criterio de búsqueda, mostrar un mensaje de error
            JOptionPane.showMessageDialog(this, "Por favor, ingrese al menos un criterio de búsqueda.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBuscaUsuarioActionPerformed

    private void txtBuscaUsuarioKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscaUsuarioKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            String textoBusqueda = txtBuscaUsuario.getText().trim();
            if (!textoBusqueda.isEmpty()) {
                Object[] resultado = login.buscarUsuarios1(textoBusqueda); // Método de búsqueda por ID o nombre
                login usuario = (login) resultado[0];
                int idUsuarioEncontrado = (int) resultado[1];

                if (usuario != null) {
                    // Si se encontró el usuario, mostrarlo en la tabla
                    mostrarInfoUsuarioEnCampos(usuario);
                    btnEditarUsuario.setEnabled(true);
                    btnEliminarUsuario.setEnabled(true);
                    btnNuevoUsuario.setEnabled(true);
                    seleccionarFilaEnTablaUS(idUsuarioEncontrado);
                } else {
                    // Si no se encontraron resultados, mostrar un mensaje indicando esto
                    JOptionPane.showMessageDialog(this, "No se encontraron usuarios con los criterios de búsqueda proporcionados.", "No se encontraron resultados", JOptionPane.INFORMATION_MESSAGE);
                    LimparVenta();
                    txtBuscaUsuario.requestFocus();
                }
            } else {
                // Si no se proporcionó ningún criterio de búsqueda, mostrar un mensaje de error
                JOptionPane.showMessageDialog(this, "Por favor, ingrese al menos un criterio de búsqueda.", "Error", JOptionPane.ERROR_MESSAGE);
                txtBuscaUsuario.requestFocus();
            }
        }
    }//GEN-LAST:event_txtBuscaUsuarioKeyPressed

    private void txtBuscaUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscaUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscaUsuarioActionPerformed

    private void txtIdUsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdUsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdUsActionPerformed

    private void btnEditarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarUsuarioActionPerformed
        if ("".equals(txtIdUs.getText())) {
            JOptionPane.showMessageDialog(null, "Seleccione una fila");

        } else {String nuevoNombreUsuario = txtNameUs.getText();
            String nuevoCorreoUsuario = txtCorreo.getText();

            if (!"".equals(txtNameUs.getText()) && !"".equals(txtCorreo.getText()) && !"".equals(txtPass.getText())) {
                // Comprobar si el nombre de usuario ya existe

                /*if (login.existeNombreUsuario(nuevoNombreUsuario)) {
                    JOptionPane.showMessageDialog(null, "El nombre de usuario ya existe. Por favor, elija otro nombre "
                        + "y vuelve a intentarlo.");
                    // Limpiar la tabla y volver a cargar los usuarios
                    LimpiarTable();
                    ListarUsuarios();

                    // Limpiar los campos de texto
                    LimpiaUsuarios();

                    // Deshabilitar los botones de editar y eliminar, y habilitar el botón de nuevo usuario
                    btnEditarUsuario.setEnabled(false);
                    btnEliminarUsuario.setEnabled(false);
                    btnNuevoUsuario.setEnabled(true);
                    return;
                }

                //Comprobar si el correo electrónico ya existe
                if (login.existeCorreo(nuevoCorreoUsuario)) {
                    JOptionPane.showMessageDialog(null, "El correo electrónico del usuario ya existe. Por favor, elija otro correo electrónico "
                        + "y vuelve a interlo.");

                    // Limpiar la tabla y volver a cargar los usuarios
                    LimpiarTable();
                    ListarUsuarios();

                    // Limpiar los campos de texto
                    LimpiaUsuarios();

                    // Deshabilitar los botones de editar y eliminar, y habilitar el botón de nuevo usuario
                    btnEditarUsuario.setEnabled(false);
                    btnEliminarUsuario.setEnabled(false);
                    btnNuevoUsuario.setEnabled(true);
                    return;
                }*/
                // Crear un objeto Usuario para almacenar los datos del usuario a modificar
                // Configurar los datos del usuario a partir de los campos de texto
                lg.setId(Integer.parseInt(txtIdUs.getText()));
                lg.setNombre(nuevoNombreUsuario);
                lg.setCorreo(nuevoCorreoUsuario);
                lg.setPass(txtPass.getText());
                String selectedRol = (String) cbxRol.getSelectedItem();
                lg.setRol(selectedRol);

                // Llamar al método para modificar el usuario en la base de datos
                login.modificarUsuario(lg);

                // Mostrar un mensaje de éxito después de la modificación
                JOptionPane.showMessageDialog(null, "Usuario Modificado");

                // Limpiar la tabla y volver a cargar los usuarios
                LimpiarTable();
                ListarUsuarios();

                // Limpiar los campos de texto
                LimpiaUsuarios();

                // Deshabilitar los botones de editar y eliminar, y habilitar el botón de nuevo usuario
                btnEditarUsuario.setEnabled(false);
                btnEliminarUsuario.setEnabled(false);
                btnNuevoUsuario.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(null, "ERROR Por favor, complete todos los campos antes de editar el usuario.");
            }
        }
    }//GEN-LAST:event_btnEditarUsuarioActionPerformed

    private void btnEliminarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarUsuarioActionPerformed
        // TODO add your handling code here:
        if (!"".equals(txtIdUs.getText())) {
            int pregunta = JOptionPane.showConfirmDialog(null, "Esta seguro de eliminar");
            if (pregunta == 0) {
                int id = Integer.parseInt(txtIdUs.getText());
                login.eliminarUsuario(id);
                LimpiarTable();
                LimpiaUsuarios();
                ListarUsuarios();
                btnEditarpro.setEnabled(false);
                btnEliminarPro.setEnabled(false);
                btnGuardarpro.setEnabled(true);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Faltan Campos");
        }
    }//GEN-LAST:event_btnEliminarUsuarioActionPerformed

    private void btnIniciar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciar1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnIniciar1ActionPerformed

    private void cbxRolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxRolActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxRolActionPerformed

    private void txtNameUsKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNameUsKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!"".equals(txtNameUs.getText())) {
                String nombre = txtNameUs.getText();
                lg=login.BuscarName(nombre);
                if (lg.getCorreo() != null) {
                    txtCorreo.setText("" + lg.getCorreo());
                    txtPass.setText("" + lg.getPass());
                    txtNameUs.setText("" + lg.getNombre());
                    String selectedRol = (String) cbxRol.getSelectedItem();
                    lg.setRol(selectedRol);
                    JOptionPane.showMessageDialog(null, "Este Nombre de proveedor ya existe");

                } else {
                    JOptionPane.showMessageDialog(null, "Este Nombre No ha sido registrado");
                    LimparVenta();
                    txtTelefono.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese el Telefono del proveedor");
                txtTelefono.requestFocus();
            }
        }
    }//GEN-LAST:event_txtNameUsKeyPressed

    private void btnNuevoUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoUsuarioActionPerformed
        if (txtNameUs.getText().equals("") || txtCorreo.getText().equals("") || txtPass.getPassword().length == 0) {
            JOptionPane.showMessageDialog(null, "Todos los campos son requeridos");
        } else {
            String correo = txtCorreo.getText();
            String pass = String.valueOf(txtPass.getPassword());
            String nom = txtNameUs.getText();
            String rol = cbxRol.getSelectedItem().toString();

            // Verificar si el nombre de usuario ya existe
            if (login.existeNombreUsuario(nom)) {
                JOptionPane.showMessageDialog(null, "El nombre de usuario ya está registrado");
            } else {
                // Verificar si el correo electrónico ya existe
                if (login.existeCorreo(correo)) {
                    JOptionPane.showMessageDialog(null, "El correo electrónico ya está registrado");
                } else {
                    // Todos los campos están llenos y el nombre de usuario y correo no existen, proceder con el registro
                    lg.setNombre(nom);
                    lg.setCorreo(correo);
                    lg.setPass(pass);
                    lg.setRol(rol);

                    // Intentar registrar el usuario
                    if (login.Registrar(lg)) {
                        LimpiarTable();
                        ListarUsuarios();
                        JOptionPane.showMessageDialog(null, "Usuario Registrado");
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al registrar el usuario");
                    }
                }
            }
        }
    }//GEN-LAST:event_btnNuevoUsuarioActionPerformed

    private void txtCorreoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCorreoKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!"".equals(txtCorreo.getText())) {
                String correo = txtCorreo.getText();
                lg = login.BuscarCor(correo);
                if (lg.getCorreo() != null) {
                    txtCorreo.setText("" + lg.getCorreo());
                    txtPass.setText("" + lg.getPass());
                    txtNameUs.setText("" + lg.getNombre());
                    String selectedRol = (String) cbxRol.getSelectedItem();
                    lg.setRol(selectedRol);
                    JOptionPane.showMessageDialog(null, "Este Correo de proveedor ya existe");

                    // Updated code for searching and displaying user information
                    String textoBusqueda = txtCorreo.getText().trim();
                    if (!textoBusqueda.isEmpty()) {
                        Object[] resultado = login.buscaC(textoBusqueda); // Método de búsqueda actualizado
                        login usuario = (login) resultado[0];
                        int idUsuarioEncontrado = (int) resultado[1]; // Assuming this is the ID of the user found

                        if (usuario != null) {
                            // Si se encontró el usuario, mostrarlo en la tabla
                            mostrarInfoUsuarioEnCampos(usuario);
                            btnEditarUsuario.setEnabled(true);
                            btnEliminarUsuario.setEnabled(true);
                            btnNuevoUsuario.setEnabled(true);
                            seleccionarFilaEnTablaUS(idUsuarioEncontrado);
                        } else {
                            // Si no se encontraron resultados, mostrar un mensaje indicando esto
                            JOptionPane.showMessageDialog(this, "No se encontraron usuarios con los criterios de búsqueda proporcionados.", "No se encontraron resultados", JOptionPane.INFORMATION_MESSAGE);
                            LimparVenta();
                            txtCorreo.requestFocus();
                        }
                    } else {
                        // Si no se proporcionó ningún criterio de búsqueda, mostrar un mensaje de error
                        JOptionPane.showMessageDialog(this, "Por favor, ingrese al menos un criterio de búsqueda.", "Error", JOptionPane.ERROR_MESSAGE);
                        txtCorreo.requestFocus();
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Este Correo No ha sido registrado");
                    LimparVenta();
                    txtCorreo.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese el Correo del usuario");
                txtCorreo.requestFocus();
            }
        }
    }//GEN-LAST:event_txtCorreoKeyPressed

    private void txtCorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCorreoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCorreoActionPerformed

    private void CortedelDiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CortedelDiaActionPerformed
        String fechaReporte1 = new SimpleDateFormat("dd/MM/yyyy").format(Midate.getDate());

        Vdao.crearCorteDeCajaPDF( fechaReporte1, v.getVendedor());
    }//GEN-LAST:event_CortedelDiaActionPerformed

    private void btnPdfVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPdfVentasActionPerformed

        if (txtIdVenta.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Selecciona una fila");
        } else {
            v = Vdao.BuscarVenta(Integer.parseInt(txtIdVenta.getText()));
            Vdao.pdfV2(v.getId(), v.getTotal(), v.getVendedor());
        }
    }//GEN-LAST:event_btnPdfVentasActionPerformed

    private void buscahistorialKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_buscahistorialKeyPressed
        String textoBusqueda = buscahistorial.getText().trim();
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!textoBusqueda.isEmpty()) {
                Object[] resultado = Vdao.BuscarVentaD(textoBusqueda); // Método de búsqueda
                Venta venta = (Venta) resultado[0];
                int idVentaEncontrada = (int) resultado[1];

                if (venta != null) {
                    // Habilitar botones o realizar otras acciones si es necesario
                    // Ejemplo:
                    // btnEditarVenta.setEnabled(true);
                    // btnEliminarVenta.setEnabled(true);
                    // Seleccionar la fila en la tabla de ventas
                    seleccionarFilaEnTablaV(idVentaEncontrada);
                } else {
                    JOptionPane.showMessageDialog(null, "No se encontraron resultados para la búsqueda.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese el folio de la venta a buscar.");
            }
        }
    }//GEN-LAST:event_buscahistorialKeyPressed

    private void TableVentasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableVentasMouseClicked
        // TODO add your handling code here:
        int fila = TableVentas.rowAtPoint(evt.getPoint());
        txtIdVenta.setText(TableVentas.getValueAt(fila, 0).toString());
    }//GEN-LAST:event_TableVentasMouseClicked

    private void btbBUSCARPROActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btbBUSCARPROActionPerformed
        // Obtener el texto ingresado por el usuario desde los campos de búsqueda de productos
        String codigoProducto = txtBuscaCode.getText().trim();
        String nombreProducto = txtBuscaCode.getText().trim(); // Asumiendo que tienes un campo de texto llamado txtBuscaNombre
        LimpiarProductos();
        // Verificar si se proporcionó algún criterio de búsqueda
        if (!codigoProducto.isEmpty() || !nombreProducto.isEmpty()) {
            // Llamar al método de búsqueda en el DAO de productos
            Object[] resultado = proDao.buscarProductos(codigoProducto, nombreProducto);
            Productos producto = (Productos) resultado[0];
            int idProductoEncontrado = (int) resultado[1];
            ////vigilar lo de la impresion de los nomre
            if (producto != null) {
                btnEditarpro.setEnabled(true);
                btnEliminarPro.setEnabled(true);
                btnNuevoPro.setEnabled(true);
                btnGuardarpro.setEnabled(false);
                mostrarInfoProductoEnCampos(producto);
                //mostrarProductoEnTabla(producto);
                seleccionarFilaEnTablaP(idProductoEncontrado);
            } else {
                // Si no se encontraron resultados, mostrar un mensaje indicando esto
                JOptionPane.showMessageDialog(this, "No se encontraron productos con los criterios de búsqueda proporcionados.", "No se encontraron resultados", JOptionPane.INFORMATION_MESSAGE);
                // Limpiar la tabla de resultados
                LimpiarProductos();
            }
        } else {
            // Si no se proporcionó ningún criterio de búsqueda, mostrar un mensaje de error
            JOptionPane.showMessageDialog(this, "Por favor, ingrese al menos un criterio de búsqueda.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btbBUSCARPROActionPerformed

    private void txtBuscaCodeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscaCodeKeyPressed
        String textoBusqueda = txtBuscaCode.getText().trim();
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!textoBusqueda.isEmpty()) {
                Object[] resultado = proDao.buscarProductos(textoBusqueda); // Método de búsqueda actualizado
                Productos producto = (Productos) resultado[0];
                int idProductoEncontrado = (int) resultado[1];
                if (producto != null) {
                    btnEditarpro.setEnabled(true);
                    btnEliminarPro.setEnabled(true);
                    btnNuevoPro.setEnabled(true);
                    btnGuardarpro.setEnabled(false);
                    mostrarInfoProductoEnCampos(producto);
                    seleccionarFilaEnTablaP(idProductoEncontrado);
                } else {
                    JOptionPane.showMessageDialog(null, "No se encontraron resultados para la búsqueda.");
                    LimpiarProductos();
                    txtCodigoVenta.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese el código o nombre del producto a buscar.");
                txtCodigoPro.requestFocus();
            }
        }
    }//GEN-LAST:event_txtBuscaCodeKeyPressed

    private void txtBuscaCodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscaCodeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscaCodeActionPerformed

    private void btnNuevoProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoProActionPerformed
        btnGuardarpro.setEnabled(true);
        LimpiarProductos();
    }//GEN-LAST:event_btnNuevoProActionPerformed

    private void btnEliminarProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarProActionPerformed
        // TODO add your handling code here:
        if (!"".equals(txtIdproducto.getText())) {
            int pregunta = JOptionPane.showConfirmDialog(null, "Esta seguro de eliminar");
            if (pregunta == 0) {
                int id = Integer.parseInt(txtIdproducto.getText());
                proDao.EliminarProductos(id);
                LimpiarTable();
                LimpiarProductos();
                ListarProductos();
                btnEditarpro.setEnabled(false);
                btnEliminarPro.setEnabled(false);
                btnGuardarpro.setEnabled(true);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione un ID");
        }
    }//GEN-LAST:event_btnEliminarProActionPerformed

    private void btnEditarproActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarproActionPerformed
        if (TableProducto.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(null, "Por favor, seleccione una fila para editar.");
        } else if (cbxProveedorPro.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Por favor, seleccione un proveedor para el producto.");
        } else {
            // Verificar que todos los campos de texto estén completos
            if (!txtIdproducto.getText().isEmpty() && !txtCodigoPro.getText().isEmpty() && !txtDesPro.getText().isEmpty() && !txtCantPro.getText().isEmpty() && !txtPrecioPro.getText().isEmpty()) {
                // Crear un objeto Productos para almacenar los datos del producto a modificar

                // Configurar los datos del producto a partir de los campos de texto
                pro.setId(Integer.parseInt(txtIdproducto.getText()));
                pro.setCodigo(txtCodigoPro.getText());
                pro.setNombre(txtDesPro.getText());
                Combo itemP = (Combo) cbxProveedorPro.getSelectedItem();
                pro.setProveedor(itemP.getId());
                pro.setStock(Integer.parseInt(txtCantPro.getText()));
                pro.setPrecio(Double.parseDouble(txtPrecioPro.getText()));

                // Llamar al método para modificar el producto en la base de datos
                proDao.ModificarProductos(pro);

                // Mostrar un mensaje de éxito después de la modificación
                JOptionPane.showMessageDialog(null, "Producto Modificado");

                // Limpiar la tabla y volver a cargar los productos
                LimpiarTable();
                ListarProductos();

                // Limpiar los campos de texto y el combo box de proveedores
                LimpiarProductos();
                cbxProveedorPro.removeAllItems();

                // Llenar nuevamente el combo box de proveedores
                llenarProveedor();

                // Deshabilitar los botones de editar y eliminar, y habilitar el botón de guardar
                btnEditarpro.setEnabled(false);
                btnEliminarPro.setEnabled(false);
                btnGuardarpro.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos antes de editar el producto.");
            }
        }
    }//GEN-LAST:event_btnEditarproActionPerformed

    private void btnGuardarproActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarproActionPerformed
        // Verificar si al menos uno de los campos no está vacío
        if (!txtCodigoPro.getText().isEmpty() ||
            !txtDesPro.getText().isEmpty() ||
            cbxProveedorPro.getSelectedItem() != null ||
            !txtCantPro.getText().isEmpty() ||
            !txtPrecioPro.getText().isEmpty()) {

            if (!txtCodigoPro.getText().isEmpty() &&
                !txtDesPro.getText().isEmpty() &&
                cbxProveedorPro.getSelectedItem() != null &&
                !txtCantPro.getText().isEmpty() &&
                !txtPrecioPro.getText().isEmpty()) {

                // Todos los campos están completos, proceder con el registro del producto
                pro.setCodigo(txtCodigoPro.getText());
                pro.setNombre(txtDesPro.getText());

                Combo itemP = (Combo) cbxProveedorPro.getSelectedItem();
                pro.setProveedor(itemP.getId());

                pro.setStock(Integer.parseInt(txtCantPro.getText()));
                pro.setPrecio(Double.parseDouble(txtPrecioPro.getText()));

                // Verificar si el código del producto ya existe
                if (proDao.existeCodigoV(pro.getCodigo())) {
                    JOptionPane.showMessageDialog(null, "El código del producto ya existe");
                    LimpiarProductos();
                    return; // Salir del método, ya que no se puede registrar el producto
                }

                // Verificar si el nombre del producto ya existe
                if (proDao.existeNombre(pro.getNombre())) {
                    JOptionPane.showMessageDialog(null, "El nombre del producto ya existe");
                    LimpiarProductos();
                    return; // Salir del método, ya que no se puede registrar el producto
                }

                // Registrar el producto
                if (proDao.RegistrarProductos(pro)) {
                    JOptionPane.showMessageDialog(null, "Producto registrado exitosamente");

                    LimpiarTable();
                    ListarProductos();
                    LimpiarProductos();
                    cbxProveedorPro.removeAllItems();
                    llenarProveedor();
                    btnEditarpro.setEnabled(false);
                    btnEliminarPro.setEnabled(false);
                    btnGuardarpro.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Error al registrar el producto");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Por favor complete todos los campos");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Los campos están vacíos");
        }
    }//GEN-LAST:event_btnGuardarproActionPerformed

    private void cbxProveedorProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxProveedorProActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxProveedorProActionPerformed

    private void cbxProveedorProItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbxProveedorProItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxProveedorProItemStateChanged

    private void txtPrecioProKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPrecioProKeyTyped
        // TODO add your handling code here:
        event.numberDecimalKeyPress(evt, txtPrecioPro);
    }//GEN-LAST:event_txtPrecioProKeyTyped

    private void txtPrecioProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrecioProActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrecioProActionPerformed

    private void txtDesProKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDesProKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!"".equals(txtDesPro.getText())) {
                String des = txtDesPro.getText();
                pro = proDao.BuscarDes(des);///busca en el metodo de DAO
                if (pro.getNombre() != null) {
                    txtCodigoPro.setText("" + pro.getCodigo());
                    txtDesPro.setText("" + pro.getNombre());
                    txtCantPro.setText("" + pro.getStock());
                    cbxProveedorPro.setSelectedItem(pro.getProveedorPro()); // Asumiendo que cbxProveedorPro es un JComboBox que muestra los proveedores
                    txtPrecioPro.setText("" + pro.getPrecio());
                    //txtCantidadVenta.requestFocus();
                    JOptionPane.showMessageDialog(null, "Este Nombre de producto ya existe");

                } else {
                    JOptionPane.showMessageDialog(null, "Este Nombre aun no ha sido registrado");
                    LimpiarProductos();
                    txtDesPro.requestFocus();

                }
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese el codigo del producto");
                txtDesPro.requestFocus();
            }
        }
    }//GEN-LAST:event_txtDesProKeyPressed

    private void txtCodigoProKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodigoProKeyTyped
        // TODO add your handling code here:

    }//GEN-LAST:event_txtCodigoProKeyTyped

    private void txtCodigoProKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodigoProKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!"".equals(txtCodigoPro.getText())) {
                String cod = txtCodigoPro.getText();
                pro = proDao.BuscarPro(cod);///busca en el metodo de DAO
                if (pro.getCodigo() != null) {

                    txtCodigoPro.setText("" + pro.getCodigo());
                    txtDesPro.setText("" + pro.getNombre());
                    txtCantPro.setText("" + pro.getStock());
                    cbxProveedorPro.setSelectedItem(pro.getProveedorPro()); // Asumiendo que cbxProveedorPro es un JComboBox que muestra los proveedores

                    txtPrecioPro.setText("" + pro.getPrecio());
                    //txtCantidadVenta.requestFocus();
                    JOptionPane.showMessageDialog(null, "Este codigo de producto ya existe");
                    String codigoProducto = txtCodigoPro.getText().trim();
                    String nombreProducto = txtCodigoPro.getText().trim(); // Asumiendo que tienes un campo de texto llamado txtBuscaNombre
                    LimpiarProductos();
                    if (!codigoProducto.isEmpty() || !nombreProducto.isEmpty()) {
                        // Llamar al método de búsqueda en el DAO de productos
                        Object[] resultado = proDao.buscarProductos(codigoProducto, nombreProducto);
                        Productos producto = (Productos) resultado[0];
                        int idProductoEncontrado = (int) resultado[1];
                        ////vigilar lo de la impresion de los nomre
                        if (producto != null) {
                            btnEditarpro.setEnabled(true);
                            btnEliminarPro.setEnabled(true);
                            btnNuevoPro.setEnabled(true);
                            btnGuardarpro.setEnabled(false);
                            mostrarInfoProductoEnCampos(producto);
                            //mostrarProductoEnTabla(producto);
                            seleccionarFilaEnTablaP(idProductoEncontrado);

                        } else {
                            // Si no se encontraron resultados, mostrar un mensaje indicando esto
                            JOptionPane.showMessageDialog(this, "No se encontraron productos con los criterios de búsqueda proporcionados.", "No se encontraron resultados", JOptionPane.INFORMATION_MESSAGE);
                            // Limpiar la tabla de resultados
                            LimpiarProductos();
                        }
                    } else {
                        // Si no se proporcionó ningún criterio de búsqueda, mostrar un mensaje de error
                        JOptionPane.showMessageDialog(this, "Por favor, ingrese al menos un criterio de búsqueda.", "Error", JOptionPane.ERROR_MESSAGE);
                    }

                } else {
                    JOptionPane.showMessageDialog(null, "Este codigo aun no ha sido registrado");

                    LimpiarProductos();
                    txtCodigoVenta.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese el codigo del producto");
                txtCodigoPro.requestFocus();
            }
        }
    }//GEN-LAST:event_txtCodigoProKeyPressed

    private void txtCodigoProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoProActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoProActionPerformed

    private void TableProductoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableProductoMouseClicked
        // Habilitar botones de editar y eliminar
        btnEditarpro.setEnabled(true);
        btnEliminarPro.setEnabled(true);
        btnGuardarpro.setEnabled(true);
        // Obtener la fila seleccionada
        int fila = TableProducto.rowAtPoint(evt.getPoint());
        // Establecer valores en los campos de texto
        txtIdproducto.setText(TableProducto.getValueAt(fila, 0).toString());
        //pro = proDao.BuscarId(Integer.parseInt(txtIdproducto.getText()));
        txtCodigoPro.setText(TableProducto.getValueAt(fila, 1).toString());
        txtDesPro.setText(TableProducto.getValueAt(fila, 2).toString());
        txtCantPro.setText(TableProducto.getValueAt(fila, 4).toString());
        txtPrecioPro.setText(TableProducto.getValueAt(fila, 5).toString());
        cbxProveedorPro.setSelectedItem(TableProducto.getValueAt(fila, 3).toString());
        //int fila = TableUsuarios.rowAtPoint(evt.getPoint());
        //txtIdU.setText(TableUsuarios.getValueAt(fila, 0).toString());
        //txtIdUs.setText(TableUsuarios.getValueAt(fila, 0).toString());
        //txtNameUs.setText(TableUsuarios.getValueAt(fila, 1).toString());
        //txtCorreo.setText(TableUsuarios.getValueAt(fila, 2).toString());
        //cbxRol.setSelectedItem(TableUsuarios.getValueAt(fila, 3).toString());
    }//GEN-LAST:event_TableProductoMouseClicked

    private void btnEliminarProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarProveedorActionPerformed
        // TODO add your handling code here:
        if (!"".equals(txtIdProveedor.getText())) {
            int pregunta = JOptionPane.showConfirmDialog(null, "Esta seguro de eliminar");
            if (pregunta == 0) {
                int id = Integer.parseInt(txtIdProveedor.getText());
                PrDao.EliminarProveedor(id);
                LimpiarTable();
                ListarProveedor();
                LimpiarProveedor();
            }
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione una fila");
        }
    }//GEN-LAST:event_btnEliminarProveedorActionPerformed

    private void btnBUSCARPROVEEDORActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBUSCARPROVEEDORActionPerformed
        // Obtener el texto ingresado por el usuario desde los campos de búsqueda
        String idProveedor = txtBuscaProv.getText().trim();
        String nombreProveedor = txtBuscaProv.getText().trim();

        // Verificar si se proporcionó algún criterio de búsqueda
        if (!idProveedor.isEmpty() || !nombreProveedor.isEmpty()) {
            // Llamar al método de búsqueda en el DAO de proveedores
            Object[] resultado = PrDao.buscarProveedores(idProveedor, nombreProveedor);
            Proveedor proveedor = (Proveedor) resultado[0];
            int idProveedorEncontrado = (int) resultado[1];

            if (proveedor != null) {
                // Si se encontró el proveedor, mostrarlo en la tabla
                mostrarProveedorEnTabla(proveedor);
                // Seleccionar automáticamente la fila correspondiente en la tabla
                mostrarInfoProveedorEnCampos(proveedor);
                btnEditarProveedor.setEnabled(true);
                btnEliminarProveedor.setEnabled(true);
                btnNuevoProveedor.setEnabled(true);
                btnguardarProveedor.setEnabled(false);
                seleccionarFilaEnTabla(idProveedorEncontrado);

            } else {
                // Si no se encontraron resultados, mostrar un mensaje indicando esto
                JOptionPane.showMessageDialog(this, "No se encontraron proveedores con los criterios de búsqueda proporcionados.", "No se encontraron resultados", JOptionPane.INFORMATION_MESSAGE);
                // Limpiar la tabla de resultados
                //LimpiarTable();
            }
        } else {
            // Si no se proporcionó ningún criterio de búsqueda, mostrar un mensaje de error
            JOptionPane.showMessageDialog(this, "Por favor, ingrese al menos un criterio de búsqueda.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBUSCARPROVEEDORActionPerformed

    private void txtTelefonoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTelefonoKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!"".equals(txtTelefono.getText())) {
                String tel = txtTelefono.getText();
                pr=PrDao.BuscarTel(tel);
                if (pr.getTelefono() != null) {
                    txtTelefono.setText("" + pr.getTelefono());
                    txtNombreproveedor.setText("" + pr.getNombre());
                    txtDir.setText("" + pr.getDireccion());
                    txtCorr.setText("" + pr.getcorreo());

                    JOptionPane.showMessageDialog(null, "Este numero de proveedor ya existe");
                    String textoBusqueda = txtTelefono.getText().trim();
                    if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
                        if (!textoBusqueda.isEmpty()) {
                            Object[] resultado = PrDao.buscarProvTEL(textoBusqueda); // Método de búsqueda actualizado
                            Proveedor proveedor = (Proveedor) resultado[0];
                            int idProveedorEncontrado = (int) resultado[1];
                            if (proveedor != null) {
                                // Si se encontró el proveedor, mostrarlo en la tabla
                                mostrarProveedorEnTabla(proveedor);
                                // Seleccionar automáticamente la fila correspondiente en la tabla
                                mostrarInfoProveedorEnCampos(proveedor);
                                btnEditarProveedor.setEnabled(true);
                                btnEliminarProveedor.setEnabled(true);
                                btnNuevoProveedor.setEnabled(true);
                                btnguardarProveedor.setEnabled(false);
                                seleccionarFilaEnTabla(idProveedorEncontrado);
                            } else {
                                // Si no se encontraron resultados, mostrar un mensaje indicando esto
                                JOptionPane.showMessageDialog(this, "No se encontraron proveedores con los criterios de búsqueda proporcionados.", "No se encontraron resultados", JOptionPane.INFORMATION_MESSAGE);
                                LimpiarProveedor();
                                txtTelefono.requestFocus();
                            }
                        } else {
                            // Si no se proporcionó ningún criterio de búsqueda, mostrar un mensaje de error
                            JOptionPane.showMessageDialog(this, "Por favor, ingrese al menos un criterio de búsqueda.", "Error", JOptionPane.ERROR_MESSAGE);
                            txtTelefono.requestFocus();

                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Este numero No ha sido registrado");
                        LimpiarProveedor();
                        txtTelefono.requestFocus();
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Ingrese el Telefono del proveedor");
                    txtTelefono.requestFocus();
                }
            }
        }
    }//GEN-LAST:event_txtTelefonoKeyPressed

    private void txtTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoActionPerformed

    private void txtBuscaProvKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscaProvKeyPressed
        String textoBusqueda = txtBuscaProv.getText().trim();
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!textoBusqueda.isEmpty()) {
                Object[] resultado = PrDao.buscaP(textoBusqueda); // Método de búsqueda actualizado
                Proveedor proveedor = (Proveedor) resultado[0];
                int idProveedorEncontrado = (int) resultado[1];
                if (proveedor != null) {
                    btnEditarProveedor.setEnabled(true);
                    btnEliminarProveedor.setEnabled(true);
                    btnNuevoProveedor.setEnabled(true);
                    btnguardarProveedor.setEnabled(false);
                    mostrarInfoProveedorEnCampos(proveedor);
                    seleccionarFilaEnTabla(idProveedorEncontrado);
                    ///
                } else {
                    JOptionPane.showMessageDialog(null, "No se encontraron resultados para la búsqueda.");
                    // Realizar otras acciones si es necesario, como limpiar campos o establecer el foco
                }
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese la clave o nombre del proveedor a buscar.");
                // Realizar otras acciones si es necesario, como establecer el foco en el campo de búsqueda
            }
        }
    }//GEN-LAST:event_txtBuscaProvKeyPressed

    private void txtBuscaProvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscaProvActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscaProvActionPerformed

    private void btnNuevoProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoProveedorActionPerformed
        // TODO add your handling code here:
        LimpiarProveedor();
        btnEditarProveedor.setEnabled(false);
        btnEliminarProveedor.setEnabled(false);
        btnguardarProveedor.setEnabled(true);
    }//GEN-LAST:event_btnNuevoProveedorActionPerformed

    private void btnEditarProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarProveedorActionPerformed
        if ("".equals(txtIdProveedor.getText())) {
            JOptionPane.showMessageDialog(null, "Seleccione una fila");
        } else {
            if (!"".equals(TXTID.getText()) && !"".equals(txtNombreproveedor.getText()) && !"".equals(txtTelefono.getText()) && !"".equals(txtDir.getText())) {
                // Comprobar si el nombre del proveedor ya existe
                String nuevoNombre = txtNombreproveedor.getText();
                String nuevoTelefono = txtTelefono.getText();
                String nuevoCorreo = txtCorr.getText();

                if (PrDao.existeNombre(nuevoNombre)) {
                    JOptionPane.showMessageDialog(null, "El nombre del proveedor ya existe. Por favor, elija otro nombre.");
                    pr.setID(TXTID.getText());
                    //pr.setNombre(nuevoNombre);
                    pr.setTelefono(nuevoTelefono);
                    pr.setDireccion(txtDir.getText());
                    pr.setcorreo(nuevoCorreo);
                    pr.setId(Integer.parseInt(txtIdProveedor.getText()));
                    PrDao.ModificarProveedor(pr);
                    JOptionPane.showMessageDialog(null, "Se modificaron los otros datos");
                    LimpiarTable();
                    ListarProveedor();
                    LimpiarProveedor();
                    btnNuevoProveedor.setEnabled(true);
                    btnEditarProveedor.setEnabled(false);
                    btnEliminarProveedor.setEnabled(false);
                    return;
                }

                // Comprobar si el número de teléfono ya existe
                if (PrDao.existeTelefono(nuevoTelefono)) {
                    JOptionPane.showMessageDialog(null, "El número de teléfono del proveedor ya existe. Por favor, elija otro número.");
                    pr.setID(TXTID.getText());
                    pr.setNombre(nuevoNombre);
                    //pr.setTelefono(nuevoTelefono);
                    pr.setDireccion(txtDir.getText());
                    pr.setcorreo(nuevoCorreo);
                    pr.setId(Integer.parseInt(txtIdProveedor.getText()));
                    PrDao.ModificarProveedor(pr);
                    JOptionPane.showMessageDialog(null, "Se modificaron los otros datos");
                    LimpiarTable();
                    ListarProveedor();
                    LimpiarProveedor();
                    btnNuevoProveedor.setEnabled(true);
                    btnEditarProveedor.setEnabled(false);
                    btnEliminarProveedor.setEnabled(false);
                    return;
                }

                // Comprobar si el correo electrónico ya existe
                if (PrDao.existeCorreo(nuevoCorreo)) {
                    JOptionPane.showMessageDialog(null, "El correo electrónico del proveedor ya existe. Por favor, elija otro correo electrónico.");
                    pr.setID(TXTID.getText());
                    pr.setNombre(nuevoNombre);
                    pr.setTelefono(nuevoTelefono);
                    pr.setDireccion(txtDir.getText());
                    //pr.setcorreo(nuevoCorreo);
                    pr.setId(Integer.parseInt(txtIdProveedor.getText()));
                    PrDao.ModificarProveedor(pr);
                    JOptionPane.showMessageDialog(null, "Se modificaron los otros datos");
                    LimpiarTable();
                    ListarProveedor();
                    LimpiarProveedor();
                    btnNuevoProveedor.setEnabled(true);
                    btnEditarProveedor.setEnabled(false);
                    btnEliminarProveedor.setEnabled(false);
                    return;
                }

                pr.setID(TXTID.getText());
                pr.setNombre(nuevoNombre);
                pr.setTelefono(nuevoTelefono);
                pr.setDireccion(txtDir.getText());
                pr.setcorreo(nuevoCorreo);
                pr.setId(Integer.parseInt(txtIdProveedor.getText()));
                PrDao.ModificarProveedor(pr);
                JOptionPane.showMessageDialog(null, "Proveedor Modificado");
                LimpiarTable();
                ListarProveedor();
                LimpiarProveedor();
                btnNuevoProveedor.setEnabled(true);
                btnEditarProveedor.setEnabled(false);
                btnEliminarProveedor.setEnabled(false);
                return;
            } else {
                JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos antes de editar el proveedor.");
            }
        }
    }//GEN-LAST:event_btnEditarProveedorActionPerformed

    private void btnguardarProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnguardarProveedorActionPerformed
        // Verificar si al menos un campo está lleno
        if (!TXTID.getText().equals("") || !txtNombreproveedor.getText().equals("") ||
            !txtTelefono.getText().equals("") || !txtDir.getText().equals("") ||
            !txtCorr.getText().equals("") || !txtBuscaProv.getText().equals("")) {

            // Verificar si el teléfono ya existe
            if (PrDao.existeTelefono(txtTelefono.getText())) {
                JOptionPane.showMessageDialog(null, "El teléfono ya está registrado");
                LimpiarProveedor();

            } else {
                // Verificar si el nombre ya existe
                if (PrDao.existeNombre(txtNombreproveedor.getText())) {
                    JOptionPane.showMessageDialog(null, "El nombre ya está registrado");
                    LimpiarProveedor();

                } else {
                    // Verificar si el correo electrónico ya existe
                    if (PrDao.existeCorreo(txtCorr.getText())) {
                        JOptionPane.showMessageDialog(null, "El correo electrónico ya está registrado");
                        LimpiarProveedor();

                    } else {
                        // Todos los campos están llenos y el teléfono, nombre y correo no existen, proceder con el registro
                        pr.setNombre(txtNombreproveedor.getText());
                        pr.setTelefono(txtTelefono.getText());
                        pr.setDireccion(txtDir.getText());
                        pr.setcorreo(txtCorr.getText());

                        // Intentar registrar el proveedor
                        if (PrDao.RegistrarProveedor(pr)) {
                            JOptionPane.showMessageDialog(null, "Proveedor Registrado");
                            LimpiarTable();
                            ListarProveedor();
                            LimpiarProveedor();
                            btnEditarProveedor.setEnabled(false);
                            btnEliminarProveedor.setEnabled(false);
                            btnguardarProveedor.setEnabled(true);
                        } else {
                            JOptionPane.showMessageDialog(null, "Error al registrar el proveedor");
                        }
                    }
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Todos los campos deben estar llenos");
        }
    }//GEN-LAST:event_btnguardarProveedorActionPerformed

    private void txtNombreproveedorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreproveedorKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!"".equals(txtNombreproveedor.getText())) {
                String nom = txtNombreproveedor.getText();
                pr=PrDao.BuscarNomb(nom);
                if (pr.getNombre() != null) {
                    txtTelefono.setText("" + pr.getTelefono());
                    txtNombreproveedor.setText("" + pr.getNombre());
                    txtDir.setText("" + pr.getDireccion());
                    txtCorr.setText("" + pr.getcorreo());

                    JOptionPane.showMessageDialog(null, "Este Nombre de proveedor ya existe");

                } else {
                    JOptionPane.showMessageDialog(null, "Este Nombre No ha sido registrado");
                    LimparVenta();
                    txtTelefono.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese el Telefono del proveedor");
                txtTelefono.requestFocus();
            }
        }
    }//GEN-LAST:event_txtNombreproveedorKeyPressed

    private void txtNombreproveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreproveedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreproveedorActionPerformed

    private void TableProveedorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableProveedorMouseClicked
        // TODO add your handling code here:
        btnEditarProveedor.setEnabled(true);
        btnEliminarProveedor.setEnabled(true);
        btnguardarProveedor.setEnabled(false);
        int fila = TableProveedor.rowAtPoint(evt.getPoint());
        txtIdProveedor.setText(TableProveedor.getValueAt(fila, 0).toString());
        //txtRucProveedor.setText(TableProveedor.getValueAt(fila, 1).toString());
        txtNombreproveedor.setText(TableProveedor.getValueAt(fila, 1).toString());
        txtTelefono.setText(TableProveedor.getValueAt(fila, 2).toString());
        txtDir.setText(TableProveedor.getValueAt(fila, 3).toString());
        txtCorr.setText(TableProveedor.getValueAt(fila, 4).toString());
    }//GEN-LAST:event_TableProveedorMouseClicked

    private void btnGraficarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGraficarActionPerformed
        // TODO add your handling code here:

        String fechaReporte = new SimpleDateFormat("dd/MM/yyyy").format(Midate.getDate());
        Grafico.Graficar(fechaReporte);
    }//GEN-LAST:event_btnGraficarActionPerformed

    private void txtIdCVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdCVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdCVActionPerformed

    private void btnGenerarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarVentaActionPerformed
       if (TableVenta.getRowCount() > 0) {
        llenarDatosClienteVenta();

        if (!"".equals(txtNombreClienteventa.getText())) {
            // Obtener el total actual de la compra desde LabelTotal
            String totalTexto = LabelTotal.getText();
            try {
                // Convertir el total a un número
                double total = Double.parseDouble(totalTexto);

                // Solicitar el monto con el que pagará el cliente
                String montoPagoTexto = JOptionPane.showInputDialog(null, 
                        "Introduce el monto con el que pagará:",
                        "Pago",
                        JOptionPane.QUESTION_MESSAGE);

                if (montoPagoTexto != null && !montoPagoTexto.isEmpty()) {
                    double montoPago = Double.parseDouble(montoPagoTexto);

                    if (montoPago >= total) {
                        // Calcular el cambio
                        double cambio = montoPago - total;

                        // Mostrar el cambio en una ventana emergente
                        JOptionPane.showMessageDialog(null, 
                                "Pago exitoso.\nCambio: $" + String.format("%.2f", cambio),
                                "Cambio",
                                JOptionPane.INFORMATION_MESSAGE);

                        // Registrar la venta y realizar acciones relacionadas
                        RegistrarVenta();
                        RegistrarDetalle();
                        ActualizarStock();
                        LimpiarTableVenta();
                        LimpiarClienteventa();
                    } else {
                        // Mensaje de error si el pago no cubre el total
                        JOptionPane.showMessageDialog(null, 
                                "El monto ingresado no es suficiente para cubrir el total.\nTotal: $" + total, 
                                "Error de pago",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    // Mensaje de error si no se ingresa un monto válido
                    JOptionPane.showMessageDialog(null, 
                            "Debe ingresar un monto válido para realizar el pago.", 
                            "Error de pago",
                            JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, 
                        "Error: el valor ingresado no es numérico.\nVerifique los datos e intente nuevamente.", 
                        "Error de formato",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Debes buscar un cliente");
        }
    } else {
        JOptionPane.showMessageDialog(null, "No hay productos en la venta");
    }
    }//GEN-LAST:event_btnGenerarVentaActionPerformed

    private void txtRucVentaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRucVentaKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRucVentaKeyTyped

    private void txtRucVentaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRucVentaKeyPressed
        /* if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!"".equals(txtRucVenta.getText())) {
                int dni = Integer.parseInt(txtRucVenta.getText());
                cl = client.Buscarcliente(dni);
                if (cl.getNombre() != null) {
                    txtNombreClienteventa.setText("" + cl.getNombre());
                    txtIdCV.setText("" + cl.getId());
                } else {
                    txtRucVenta.setText("");
                    JOptionPane.showMessageDialog(null, "El cliente no existe");
                }
            }
        }*/
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            llenarDatosClienteVenta();
        }
    }//GEN-LAST:event_txtRucVentaKeyPressed

    private void txtRucVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRucVentaActionPerformed

    }//GEN-LAST:event_txtRucVentaActionPerformed

    private void btnEliminarventaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarventaActionPerformed
        // TODO add your handling code here:
        modelo = (DefaultTableModel) TableVenta.getModel();
        modelo.removeRow(TableVenta.getSelectedRow());
        TotalPagar();
        txtCodigoVenta.requestFocus();
    }//GEN-LAST:event_btnEliminarventaActionPerformed

    private void txtCantidadVentaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCantidadVentaKeyTyped
        // TODO add your handling code here:
        event.numberKeyPress(evt);
    }//GEN-LAST:event_txtCantidadVentaKeyTyped

    private void txtCantidadVentaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCantidadVentaKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

            ////////////////////////////////////////////////////////////////
            txtRucVenta.setText("0");
            //txtNombreCliente.setText("Publico general");

            if (!"".equals(txtCantidadVenta.getText())) {
                int id = Integer.parseInt(txtIdPro.getText());
                String descripcion = txtDescripcionVenta.getText();
                int cant = Integer.parseInt(txtCantidadVenta.getText());
                double precio = Double.parseDouble(txtPrecioVenta.getText());
                double total = cant * precio;
                int stock = Integer.parseInt(txtStockDisponible.getText());
                if (stock >= cant) {
                    item = item + 1;
                    tmp = (DefaultTableModel) TableVenta.getModel();
                    for (int i = 0; i < TableVenta.getRowCount(); i++) {
                        if (TableVenta.getValueAt(i, 1).equals(txtDescripcionVenta.getText())) {
                            JOptionPane.showMessageDialog(null, "El producto ya esta registrado");
                            return;
                        }
                    }
                    ArrayList lista = new ArrayList();
                    lista.add(item);
                    lista.add(id);
                    lista.add(descripcion);
                    lista.add(cant);
                    lista.add(precio);
                    lista.add(total);
                    Object[] O = new Object[5];
                    O[0] = lista.get(1);
                    O[1] = lista.get(2);
                    O[2] = lista.get(3);
                    O[3] = lista.get(4);
                    O[4] = lista.get(5);
                    tmp.addRow(O);
                    TableVenta.setModel(tmp);
                    TotalPagar();
                    LimparVenta();
                    txtCodigoVenta.requestFocus();

                } else {
                    JOptionPane.showMessageDialog(null, "Stock no disponible");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese Cantidad");
            }
        }
    }//GEN-LAST:event_txtCantidadVentaKeyPressed

    private void txtDescripcionVentaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDescripcionVentaKeyTyped
        // TODO add your handling code here:
        event.textKeyPress(evt);
    }//GEN-LAST:event_txtDescripcionVentaKeyTyped

    private void txtCodigoVentaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodigoVentaKeyTyped
        // TODO add your handling code here:
        event.numberKeyPress(evt);
    }//GEN-LAST:event_txtCodigoVentaKeyTyped

    private void txtCodigoVentaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodigoVentaKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!"".equals(txtCodigoVenta.getText())) {
                String cod = txtCodigoVenta.getText();
                pro = proDao.BuscarPro(cod);///busca en el metodo de DAO
                if (pro.getNombre() != null) {
                    txtIdPro.setText("" + pro.getId());
                    txtDescripcionVenta.setText("" + pro.getNombre());
                    txtPrecioVenta.setText("" + pro.getPrecio());
                    txtStockDisponible.setText("" + pro.getStock());
                    txtCantidadVenta.requestFocus();
                } else {
                    LimparVenta();
                    txtCodigoVenta.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese el codigo del productos");
                txtCodigoVenta.requestFocus();
            }
        }
    }//GEN-LAST:event_txtCodigoVentaKeyPressed

    private void txtCodigoVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoVentaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoVentaActionPerformed

    private void txtDescripcionVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDescripcionVentaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDescripcionVentaActionPerformed

    private void CorteMensualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CorteMensualActionPerformed
   // Obtener el mes y el año por separado
        String mes = new SimpleDateFormat("MM").format(Midate.getDate());
        String año = new SimpleDateFormat("yyyy").format(Midate.getDate());

        // Llamar al método para generar el corte mensual
        Vdao.crearReporteVentasPorMes(mes, año,v.getVendedor());
    }//GEN-LAST:event_CorteMensualActionPerformed

    private void txtIdProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdProActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdProActionPerformed

    private void txtIdProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdProveedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdProveedorActionPerformed

    private void CorteSemanalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CorteSemanalActionPerformed
 Date fechaSeleccionada = Midate.getDate();
    Calendar cal = Calendar.getInstance();
    cal.setTime(fechaSeleccionada);

    // Obtener el año y mes de la fecha seleccionada
    int año = cal.get(Calendar.YEAR);
    int mes = cal.get(Calendar.MONTH); // 0 = enero

    // Ir al primer día del mes
    cal.set(Calendar.DAY_OF_MONTH, 1);

    // Retroceder al lunes anterior o igual al día 1
    while (cal.get(Calendar.DAY_OF_WEEK) != Calendar.MONDAY) {
        cal.add(Calendar.DAY_OF_MONTH, -1);
    }

    SimpleDateFormat formatoLargo = new SimpleDateFormat("EEEE d 'de' MMMM 'de' yyyy", new Locale("es", "ES"));
    SimpleDateFormat formatoCorto = new SimpleDateFormat("yyyy-MM-dd");

    int numeroSemana = 1;
    boolean encontrada = false;
    Date inicioSemana = null;
    Date finSemana = null;

    while (!encontrada && numeroSemana <= 6) {
        Calendar inicio = (Calendar) cal.clone();
        Calendar fin = (Calendar) cal.clone();
        fin.add(Calendar.DAY_OF_MONTH, 6); // domingo

        Date d1 = inicio.getTime();
        Date d2 = fin.getTime();

        if (!fechaSeleccionada.before(d1) && !fechaSeleccionada.after(d2)) {
            inicioSemana = d1;
            finSemana = d2;
            encontrada = true;
        }

        cal.add(Calendar.DAY_OF_MONTH, 7);
        numeroSemana++;
    }

    if (encontrada) {
        String mensajeSemana = "Semana " + (numeroSemana - 1) + ": del " +
                formatoLargo.format(inicioSemana) + " al " + formatoLargo.format(finSemana);

        JOptionPane.showMessageDialog(null, mensajeSemana);

        String fechaInicio = formatoCorto.format(inicioSemana);
        String fechaFin = formatoCorto.format(finSemana);

        // Llamar al método DAO pasando el texto de la semana
        Vdao.crearReporteVentasPorSemana(fechaInicio, fechaFin, v.getVendedor(), mensajeSemana);
    } else {
        JOptionPane.showMessageDialog(null, "No se pudo determinar la semana.");
    }

    }//GEN-LAST:event_CorteSemanalActionPerformed

   
   
 private void mostrarInfoProductoEnCampos(Productos producto) {
    txtIdPro.setText(String.valueOf(producto.getId()));
    txtCodigoPro.setText(producto.getCodigo());
    txtDesPro.setText(producto.getNombre());
    txtPrecioPro.setText(String.valueOf(producto.getPrecio()));
    cbxProveedorPro.setSelectedItem(producto.getProveedor()); // Asumiendo que cbxProveedorPro es un JComboBox que muestra los proveedores
    txtCantPro.setText(String.valueOf(producto.getStock())); // Asumiendo que txtCantPro es un campo de texto para la cantidad
    // Concatenar el mensaje con el nombre del producto
    String mensaje = "Producto encontrado: " + producto.getNombre();
    // Mostrar el mensaje en un cuadro de diálogo
    JOptionPane.showMessageDialog(this, mensaje);
    return;
}

private void mostrarProductoEnTabla(Productos producto) {
    DefaultTableModel model = (DefaultTableModel) TableProducto.getModel();
    int rowCount = model.getRowCount();
    int idProductos = producto.getId();
    boolean found = false;
    
    // Buscar si el producto ya está en la tabla
    for (int i = 0; i < rowCount; i++) {
        int id = (int) model.getValueAt(i, 0);
        if (id == idProductos) {
            // Si el producto ya está en la tabla, seleccionar esa fila y salir del bucle
            TableProducto.setRowSelectionInterval(i, i);
            TableProducto.scrollRectToVisible(TableProducto.getCellRect(i, 0, true)); // Scroll para mostrar la fila seleccionada
            found = true;
            break;
        }
    }
    if (!found) {
        // Si el producto no está en la tabla, añadirlo y seleccionar la última fila
        model.addRow(new Object[]{producto.getId(), producto.getCodigo(), producto.getNombre(), producto.getProveedor(), producto.getStock(), producto.getPrecio()});
        int lastIndex = model.getRowCount() - 1;
        TableProducto.setRowSelectionInterval(lastIndex, lastIndex);
        TableProducto.scrollRectToVisible(TableProducto.getCellRect(lastIndex, 0, true)); // Scroll para mostrar la fila seleccionada
    }
}

//metodo1
private void seleccionarFilaEnTablaP(int idProducto) {
    for (int i = 0; i < TableProducto.getRowCount(); i++) {
        if (Integer.parseInt(TableProducto.getValueAt(i, 0).toString()) == idProducto) {
            TableProducto.changeSelection(i, 0, false, false);

            // Emular un clic en la celda para seleccionar la fila
            int x = TableProducto.getCellRect(i, 0, true).x + 5; // Agregar un pequeño offset para simular el clic
            int y = TableProducto.getCellRect(i, 0, true).y + TableProducto.getCellRect(i, 0, true).height / 2;
            Point punto = new Point(x, y);

            // Obteniendo el componente que está en el punto de la celda
            Component componente = SwingUtilities.getDeepestComponentAt(TableProducto, punto.x, punto.y);
            MouseEvent evento = new MouseEvent(componente, MouseEvent.MOUSE_CLICKED, System.currentTimeMillis(), 0, punto.x, punto.y, 1, false);
            Toolkit.getDefaultToolkit().getSystemEventQueue().postEvent(evento);

            break;
        }
    }
}


    
    
    // Método para mostrar la información del proveedor en los campos de texto
private void mostrarInfoProveedorEnCampos(Proveedor proveedor) {
    txtIdProveedor.setText(String.valueOf(proveedor.getId()));
    txtNombreproveedor.setText(proveedor.getNombre());
    txtTelefono.setText(proveedor.getTelefono());
    txtDir.setText(proveedor.getDireccion());
    txtCorr.setText(proveedor.getcorreo());
    // Concatenar el mensaje con el nombre del proveedor
    String mensaje = "Proveedor encontrado: " + proveedor.getNombre();
    // Mostrar el mensaje en un cuadro de diálogo
    JOptionPane.showMessageDialog(this, mensaje);
    return;
}

    private void mostrarProveedorEnTabla(Proveedor proveedor) {
    DefaultTableModel model = (DefaultTableModel) TableProveedor.getModel();
    int rowCount = model.getRowCount();
    int idProveedor = proveedor.getId();
    boolean found = false;
    
    // Buscar si el proveedor ya está en la tabla
    for (int i = 0; i < rowCount; i++) {
        int id = (int) model.getValueAt(i, 0);
        if (id == idProveedor) {
            // Si el proveedor ya está en la tabla, seleccionar esa fila y salir del bucle
            TableProveedor.setRowSelectionInterval(i, i);
            found = true;
            break;
        }
    }
    
    if (!found) {
        // Si el proveedor no está en la tabla, añadirlo y seleccionar la última fila
        model.addRow(new Object[]{proveedor.getId(), proveedor.getNombre(), proveedor.getTelefono(), proveedor.getDireccion(), proveedor.getcorreo()});
        int lastIndex = model.getRowCount() - 1;
        TableProveedor.setRowSelectionInterval(lastIndex, lastIndex);
    }
}


// Método para seleccionar automáticamente la fila correspondiente en la tabla
private void seleccionarFilaEnTabla(int idProveedor) {
    for (int i = 0; i < TableProveedor.getRowCount(); i++) {
        if (Integer.parseInt(TableProveedor.getValueAt(i, 0).toString()) == idProveedor) {
            TableProveedor.setRowSelectionInterval(i, i);
            break;
        }
    }
}

        
    
private void seleccionarFilaEnTablaV(int idProducto) {
    for (int i = 0; i < TableVentas.getRowCount(); i++) {
        if (Integer.parseInt(TableVentas.getValueAt(i, 0).toString()) == idProducto) {
            // Seleccionar la fila
            TableVentas.setRowSelectionInterval(i, i);
            TableVentas.scrollRectToVisible(TableVentas.getCellRect(i, 0, true));
            
            // Emular un clic en la celda para seleccionar la fila
            int x = TableVentas.getCellRect(i, 0, true).x + 5; // Agregar un pequeño offset para simular el clic
            int y = TableVentas.getCellRect(i, 0, true).y + TableVentas.getCellRect(i, 0, true).height / 2;
            Point punto = new Point(x, y);
            
            Component componente = SwingUtilities.getDeepestComponentAt(TableVentas, punto.x, punto.y);
            if (componente != null) {
                MouseEvent evento = new MouseEvent(componente, MouseEvent.MOUSE_CLICKED, System.currentTimeMillis(), 0, punto.x, punto.y, 1, false);
                Toolkit.getDefaultToolkit().getSystemEventQueue().postEvent(evento);
            }
            break;
        }
    }
}

    
    /// Método para mostrar la información del usuario en los campos de texto
    private void mostrarInfoUsuarioEnCampos(login usuario) {
        txtIdUs.setText(String.valueOf(usuario.getId()));
        txtNameUs.setText(usuario.getNombre());
        txtCorreo.setText(usuario.getCorreo());
        txtPass.setText(usuario.getPass());
        cbxRol.setSelectedItem(usuario.getRol());//line 2639 
    // Concatenar el mensaje con el nombre del proveedor
    String mensaje = "Usuario encontrado: " + usuario.getNombre();
    // Mostrar el mensaje en un cuadro de diálogo
    JOptionPane.showMessageDialog(this, mensaje);

    }

    // Método para mostrar el usuario encontrado en la tabla
    private void mostrarUsuarioEnTabla(login usuario) {
        DefaultTableModel model = (DefaultTableModel) TableUsuarios.getModel();
        int rowCount = model.getRowCount();
        int idUsuario = usuario.getId();
        boolean found = false;

        // Buscar si el usuario ya está en la tabla
        for (int i = 0; i < rowCount; i++) {
            int id = (int) model.getValueAt(i, 0);
            if (id == idUsuario) {
                // Si el usuario ya está en la tabla, seleccionar esa fila y salir del bucle
                TableUsuarios.setRowSelectionInterval(i, i);
                found = true;
                break;
            }
        }
        
    if (!found) {
        // Si el usuario no está en la tabla, añadirlo y seleccionar la última fila
        model.addRow(new Object[]{usuario.getId(), usuario.getNombre(),usuario.getCorreo(),usuario.getPass(),usuario.getRol()});/////////////////////////////////////////////////
        int lastIndex = model.getRowCount() - 1;
        TableUsuarios.setRowSelectionInterval(lastIndex, lastIndex);
    }
}

// Método para seleccionar automáticamente la fila correspondiente en la tabla
private void seleccionarFilaEnTablaUS(int idUsuario) {
    for (int i = 0; i < TableUsuarios.getRowCount(); i++) {
        if (Integer.parseInt(TableUsuarios.getValueAt(i, 0).toString()) == idUsuario) {
            TableUsuarios.setRowSelectionInterval(i, i);
            break;
        }
    }
}
    
    private int obtenerIndiceFilaPorID(int idProducto) {
    for (int i = 0; i < TableProducto.getRowCount(); i++) {
        int idEnTabla = (int) TableProducto.getValueAt(i, 0); // Suponiendo que la primera columna contiene el IDP
        if (idEnTabla == idProducto) {
            return i; // Devolver el índice de fila si se encuentra el ID del producto
        }
    }
    return -1; // Devolver -1 si no se encuentra el ID del producto en la tabla
}
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Sistema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Sistema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Sistema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Sistema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);///Sistema
                ///encender el servidor
                
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CorteMensual;
    private javax.swing.JButton CorteSemanal;
    private javax.swing.JButton CortedelDia;
    private javax.swing.JLabel LabelTotal;
    private javax.swing.JLabel LabelVendedor;
    private com.toedter.calendar.JDateChooser Midate;
    private javax.swing.JTextField Ruc;
    private javax.swing.JTextField RucProveedor;
    private javax.swing.JTextField TXTID;
    private javax.swing.JTable TableProducto;
    private javax.swing.JTable TableProveedor;
    private javax.swing.JTable TableUsuarios;
    private javax.swing.JTable TableVenta;
    private javax.swing.JTable TableVentas;
    private javax.swing.JButton btbBUSCARPRO;
    private javax.swing.JButton btnActualizarConfig;
    private javax.swing.JButton btnBUSCARPROVEEDOR;
    private javax.swing.JButton btnBuscaUsuario;
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnConfig;
    private javax.swing.JButton btnEditarProveedor;
    private javax.swing.JButton btnEditarUsuario;
    private javax.swing.JButton btnEditarpro;
    private javax.swing.JButton btnEliminarPro;
    private javax.swing.JButton btnEliminarProveedor;
    private javax.swing.JButton btnEliminarUsuario;
    private javax.swing.JButton btnEliminarventa;
    private javax.swing.JButton btnGenerarVenta;
    private javax.swing.JButton btnGraficar;
    private javax.swing.JButton btnGuardarpro;
    private javax.swing.JButton btnIniciar1;
    private javax.swing.JButton btnNuevaVenta;
    private javax.swing.JButton btnNuevoPro;
    private javax.swing.JButton btnNuevoProveedor;
    private javax.swing.JButton btnNuevoUsuario;
    private javax.swing.JButton btnPdfVentas;
    private javax.swing.JButton btnProductos;
    private javax.swing.JButton btnProveedor;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JButton btnVentas;
    private javax.swing.JButton btnguardarProveedor;
    private javax.swing.JButton btnsalir;
    private javax.swing.JTextField buscahistorial;
    private javax.swing.JComboBox<Object> cbxProveedorPro;
    private javax.swing.JComboBox<String> cbxRol;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JPanel jPanel33;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel37;
    private javax.swing.JPanel jPanel38;
    private javax.swing.JPanel jPanel39;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel40;
    private javax.swing.JPanel jPanel41;
    private javax.swing.JPanel jPanel42;
    private javax.swing.JPanel jPanel43;
    private javax.swing.JPanel jPanel44;
    private javax.swing.JPanel jPanel45;
    private javax.swing.JPanel jPanel46;
    private javax.swing.JPanel jPanel47;
    private javax.swing.JPanel jPanel48;
    private javax.swing.JPanel jPanel49;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel50;
    private javax.swing.JPanel jPanel51;
    private javax.swing.JPanel jPanel52;
    private javax.swing.JPanel jPanel53;
    private javax.swing.JPanel jPanel54;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JTextField txtBuscaCode;
    private javax.swing.JTextField txtBuscaProv;
    private javax.swing.JTextField txtBuscaUsuario;
    private javax.swing.JTextField txtCantPro;
    private javax.swing.JTextField txtCantidadVenta;
    private javax.swing.JTextField txtCodigoPro;
    private javax.swing.JTextField txtCodigoVenta;
    private javax.swing.JTextField txtCorr;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDesPro;
    private javax.swing.JTextField txtDescripcionVenta;
    private javax.swing.JTextField txtDir;
    private javax.swing.JTextField txtDireccionConfig;
    private javax.swing.JTextField txtDireccionConfig2;
    private javax.swing.JTextField txtDireccionProveedor;
    private javax.swing.JTextField txtIdCV;
    private javax.swing.JTextField txtIdConfig;
    private javax.swing.JTextField txtIdPro;
    private javax.swing.JTextField txtIdProveedor;
    private javax.swing.JTextField txtIdUs;
    private javax.swing.JTextField txtIdVenta;
    private javax.swing.JTextField txtIdproducto;
    private javax.swing.JTextField txtMensaje;
    private javax.swing.JTextField txtNameUs;
    private javax.swing.JTextField txtNombreClienteventa;
    private javax.swing.JTextField txtNombreConfig;
    private javax.swing.JTextField txtNombreproveedor;
    private javax.swing.JPasswordField txtPass;
    private javax.swing.JTextField txtPrecioPro;
    private javax.swing.JTextField txtPrecioVenta;
    private javax.swing.JTextField txtRucConfig;
    private javax.swing.JTextField txtRucProveedor;
    private javax.swing.JTextField txtRucVenta;
    private javax.swing.JTextField txtStockDisponible;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtTelefonoConfig;
    private javax.swing.JTextField txtTelefonoProveedor;
    private javax.swing.JTextField txtcategoria;
    private javax.swing.JTextField txtganancia;
    private javax.swing.JTextField txtpreciocompra;
    // End of variables declaration//GEN-END:variables
    private void LimpiarCliente() {
       // txtIdCliente.setText("");
       // txtDniCliente.setText("");
       // txtNombreCliente.setText("");
        //txtTelefonoCliente.setText("");
       // txtDirecionCliente.setText("");
    }

    private void LimpiarProveedor() {
        txtIdProveedor.setText("");
        txtNombreproveedor.setText("");
        txtTelefono.setText("");
        txtDir.setText("");
        txtCorr.setText("");
    }

 private void LimpiarProductos() {
    txtIdPro.setText("");
    txtCodigoPro.setText("");
    cbxProveedorPro.setSelectedItem(null);
    txtDesPro.setText("");
    txtCantPro.setText("");
    txtPrecioPro.setText("");
    txtpreciocompra.setText(""); // Limpiar campo txtpreciocompra
    txtganancia.setText("");     // Limpiar campo txtganancia
    txtcategoria.setText("");    // Limpiar campo txtcategoria
    txtBuscaCode.setText("");
}

    private void TotalPagar() {
        Totalpagar = 0.00;
        int numFila = TableVenta.getRowCount();
        for (int i = 0; i < numFila; i++) {
            double cal = Double.parseDouble(String.valueOf(TableVenta.getModel().getValueAt(i, 4)));
            Totalpagar = Totalpagar + cal;
        }
        LabelTotal.setText(String.format("%.2f", Totalpagar));
    }

    private void LimparVenta() {
        txtCodigoVenta.setText("");
        txtDescripcionVenta.setText("");
        txtCantidadVenta.setText("");
        txtStockDisponible.setText("");
        txtPrecioVenta.setText("");
        txtIdVenta.setText("");
    }

    private void RegistrarVenta() {
        int cliente = Integer.parseInt(txtIdCV.getText());
        String vendedor = LabelVendedor.getText();
        double monto = Totalpagar;
        //v.setCliente(cliente);
        v.setVendedor(vendedor);
        v.setTotal(monto);
        v.setFecha(fechaActual);
        Vdao.RegistrarVenta(v);
    }

    private void RegistrarDetalle() {
        int id = Vdao.IdVenta();
        for (int i = 0; i < TableVenta.getRowCount(); i++) {
            int id_pro = Integer.parseInt(TableVenta.getValueAt(i, 0).toString());
            int cant = Integer.parseInt(TableVenta.getValueAt(i, 2).toString());
            double precio = Double.parseDouble(TableVenta.getValueAt(i, 3).toString());
            Dv.setId_pro(id_pro);
            Dv.setCantidad(cant);
            Dv.setPrecio(precio);
            Dv.setId(id);
            Vdao.RegistrarDetalle(Dv);

        }
        int cliente = Integer.parseInt(txtIdCV.getText());
        Vdao.pdfV(id, Totalpagar, LabelVendedor.getText());
    }

    private void ActualizarStock() {
        for (int i = 0; i < TableVenta.getRowCount(); i++) {
            int id = Integer.parseInt(TableVenta.getValueAt(i, 0).toString());
            int cant = Integer.parseInt(TableVenta.getValueAt(i, 2).toString());
            pro = proDao.BuscarId(id);
            int StockActual = pro.getStock() - cant;
            Vdao.ActualizarStock(StockActual, id);

        }
    }

    private void LimpiarTableVenta() {
        tmp = (DefaultTableModel) TableVenta.getModel();
        int fila = TableVenta.getRowCount();
        for (int i = 0; i < fila; i++) {
            tmp.removeRow(0);
        }
    }

    private void LimpiarClienteventa() {
        txtRucVenta.setText("");
        txtNombreClienteventa.setText("");
        txtIdCV.setText("");
    }

    private void llenarProveedor() {
        List<Proveedor> lista = PrDao.ListarProveedor();
        for (int i = 0; i < lista.size(); i++) {
            int id = lista.get(i).getId();
            String nombre = lista.get(i).getNombre();
            cbxProveedorPro.addItem(new Combo(id, nombre));
        }
    }

    private void LimpiaUsuarios() {
    txtNameUs.setText(""); // Limpiar campo de nombre del usuario
    txtCorreo.setText(""); // Limpiar campo de correo del usuario
    txtPass.setText(""); 
    txtBuscaUsuario.setText("");
    }
}
