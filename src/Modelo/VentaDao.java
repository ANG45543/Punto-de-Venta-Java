//2 de mayo
package Modelo;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfDocument;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.mysql.cj.xdevapi.Table;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.filechooser.FileSystemView;

public class VentaDao {
    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;
    int r;
    
    public int IdVenta(){
        int id = 0;
        String sql = "SELECT MAX(Folio) FROM ventas_detalle";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                id = rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return id;
    }
    
    public int RegistrarVenta(Venta v){//apartir de aqui se cambiara el nombre de la tabla
        String sql = "INSERT INTO ventas_detalle (vendedor, Total, Fecha) VALUES (?,?,?)";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            //ps.setInt(1, v.getCliente());
            ps.setString(1, v.getVendedor());
            ps.setDouble(2, v.getTotal());
            ps.setString(3, v.getFecha());
            ps.execute();
        } catch (SQLException e) {
            System.out.println(e.toString());
        }finally{
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
        }
        return r;
    }
    
    public int RegistrarDetalle(Detalle Dv){///cambiara el name de la tb y col
       String sql = "INSERT INTO ventas (IDP, cantidad, Precio, id_venta) VALUES (?,?,?,?)";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, Dv.getId_pro());
            ps.setInt(2, Dv.getCantidad());
            ps.setDouble(3, Dv.getPrecio());
            ps.setInt(4, Dv.getId());
            ps.execute();
        } catch (SQLException e) {
            System.out.println(e.toString());
        }finally{
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
        }
        return r;
    }
    
    public boolean ActualizarStock(int cant, int id){///cambiara el name de stok a exist
        String sql = "UPDATE productos SET Existencias = ? WHERE IDP = ?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1,cant);
            ps.setInt(2, id);
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.out.println(e.toString());
            return false;
        }
    }
    
    /*public List Listarventas(){
       List<Venta> ListaVenta = new ArrayList();
       //String sql = "SELECT c.id AS id_cli, c.nombre, v.* FROM clientes c INNER JOIN ventas v ON c.id = v.cliente";
        String sql = "SELECT c.id AS id_cli, c.nombre, v.* FROM clientes c INNER JOIN ventas v ON c.id = v.cliente";

       try {
           con = cn.getConnection();
           ps = con.prepareStatement(sql);
           rs = ps.executeQuery();
           while (rs.next()) {               
               Venta vent = new Venta();
               vent.setId(rs.getInt("id"));
               //vent.setNombre_cli(rs.getString("nombre"));
               vent.setVendedor(rs.getString("vendedor"));
               vent.setTotal(rs.getDouble("total"));
               ListaVenta.add(vent);
           }
       } catch (SQLException e) {
           System.out.println(e.toString());
       }
       return ListaVenta;
   }*/
    public List<Venta> listarVentas() {
    List<Venta> listaVenta = new ArrayList<>();
    String sql = "SELECT Folio, vendedor, Total FROM ventas_detalle";

    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        rs = ps.executeQuery();
        while (rs.next()) {               
            Venta vent = new Venta();
            vent.setId(rs.getInt("Folio"));
            vent.setVendedor(rs.getString("vendedor"));
            vent.setTotal(rs.getDouble("Total"));
            listaVenta.add(vent);
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return listaVenta;
}

public Object[] BuscarVentaD(String idVenta) {
    Venta venta = null;
    int id = -1;
    String sql = "SELECT * FROM ventas_detalle WHERE Folio = ?";
    
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        // Configurar el parámetro del statement
        ps.setString(1, idVenta);

        // Ejecutar la consulta
        rs = ps.executeQuery();
        
        // Procesar los resultados y asignarlos a la venta encontrada
        if (rs.next()) {
            venta = new Venta();
            venta.setId(rs.getInt("Folio"));
            venta.setTotal(rs.getDouble("Total"));
            venta.setVendedor(rs.getString("vendedor"));
            venta.setFecha(rs.getString("Fecha"));
            
            // Asumimos que existe una columna llamada 
            id = rs.getInt("Folio");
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
    
    // Devolver la venta encontrada y su ID de proveedor como un arreglo de objetos
    return new Object[] { venta, id };
}
    
    
    
    public Venta BuscarVenta(int id){
        Venta cl = new Venta();
        String sql = "SELECT * FROM ventas_detalle WHERE Folio = ?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                cl.setId(rs.getInt("Folio"));
                //cl.setCliente(rs.getInt("cliente"));
                cl.setTotal(rs.getDouble("Total"));
                cl.setVendedor(rs.getString("vendedor"));
                cl.setFecha(rs.getString("Fecha"));
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return cl;
    }
    
    public void pdfV(int idventa,  double total, String usuario) {
        try {
            Date date = new Date();
            FileOutputStream archivo;
            String url = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
            File salida = new File(url + File.separator + "venta.pdf");
            archivo = new FileOutputStream(salida);
            Document doc = new Document();
            PdfWriter.getInstance(doc, archivo);
            doc.open();
            Image img = Image.getInstance(getClass().getResource("/Img/Model_a5.jpeg"));
            //Fecha

            // Formatter para la fecha
            SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy");

            // Formatter para la hora
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

            // Obtener la hora actual
            LocalTime horaActual = LocalTime.now();
            String horaFormateada = horaActual.format(timeFormatter);
            
            Paragraph fecha = new Paragraph();
            Font negrita = new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.BOLD, BaseColor.BLACK);
            
            fecha.add(Chunk.NEWLINE);
            
            fecha.add("Vendedor: " + usuario + "\nFolio: " + idventa + "\nFecha: "
            + dateFormatter.format(date) + "\n\n" + "Hora: " + horaFormateada);
            
            PdfPTable Encabezado = new PdfPTable(4);
            Encabezado.setWidthPercentage(100);
            Encabezado.getDefaultCell().setBorder(0);
            float[] columnWidthsEncabezado = new float[]{20f, 30f, 70f, 40f};
            Encabezado.setWidths(columnWidthsEncabezado);
            Encabezado.setHorizontalAlignment(Element.ALIGN_CENTER);
            Encabezado.addCell(img);
            Encabezado.addCell("");
            //info empresa
            String config = "SELECT * FROM config";
            String mensaje = "";
            try {
                con = cn.getConnection();
                ps = con.prepareStatement(config);
                rs = ps.executeQuery();
                if (rs.next()) {
                    mensaje = rs.getString("mensaje");
                    Encabezado.addCell("ID:    " + rs.getString("ruc") + "\nNombre: " + rs.getString("nombre") + "\nTeléfono: " + rs.getString("telefono") + "\nDirección: " + rs.getString("direccion") + "\n\n");
                }
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
            //
            Encabezado.addCell(fecha);
            doc.add(Encabezado);
            //cliente
            Paragraph cli = new Paragraph();
            cli.add(Chunk.NEWLINE);
            //cli.add("DATOS DEL CLIENTE" + "\n\n");
            doc.add(cli);

            PdfPTable proveedor = new PdfPTable(3);
            proveedor.setWidthPercentage(100);
            proveedor.getDefaultCell().setBorder(0);
            float[] columnWidthsCliente = new float[]{50f, 25f, 25f};
            //proveedor.setWidths(columnWidthsCliente);
            proveedor.setHorizontalAlignment(Element.ALIGN_LEFT);
            //PdfPCell cliNom = new PdfPCell(new Phrase("Nombre", negrita));
            //PdfPCell cliTel = new PdfPCell(new Phrase("Télefono", negrita));
            //PdfPCell cliDir = new PdfPCell(new Phrase("Dirección", negrita));
            //cliNom.setBorder(Rectangle.NO_BORDER);
            //cliTel.setBorder(Rectangle.NO_BORDER);
            //cliDir.setBorder(Rectangle.NO_BORDER);
            //proveedor.addCell(cliNom);
            //proveedor.addCell(cliTel);
            //proveedor.addCell(cliDir);
            String prove = "SELECT * FROM clientes WHERE id = ?";
            try {
                ps = con.prepareStatement(prove);
                //ps.setInt(1, Cliente);
                rs = ps.executeQuery();
                if (rs.next()) {
                    //proveedor.addCell(rs.getString("nombre"));
                    //proveedor.addCell(rs.getString("telefono"));
                    //proveedor.addCell(rs.getString("direccion") + "\n\n");
                } else {
                    proveedor.addCell("Publico en General");
                    proveedor.addCell("S/N");
                    proveedor.addCell("S/N" + "\n\n");
                }

            } catch (SQLException e) {
                System.out.println(e.toString());
            }
            doc.add(proveedor);

            PdfPTable tabla = new PdfPTable(4);
            tabla.setWidthPercentage(75);
            tabla.getDefaultCell().setBorder(0);
            float[] columnWidths = new float[]{4f, 5f, 4f, 4f};
            tabla.setWidths(columnWidths);
            tabla.setHorizontalAlignment(Element.ALIGN_CENTER);
            PdfPCell c1 = new PdfPCell(new Phrase("Cant.", negrita));
            PdfPCell c2 = new PdfPCell(new Phrase("Descripción.", negrita));
            PdfPCell c3 = new PdfPCell(new Phrase("P. unt.", negrita));
            PdfPCell c4 = new PdfPCell(new Phrase("P. Total", negrita));
            c1.setBorder(Rectangle.NO_BORDER);
            c2.setBorder(Rectangle.NO_BORDER);
            c3.setBorder(Rectangle.NO_BORDER);
            c4.setBorder(Rectangle.NO_BORDER);
            c1.setBackgroundColor(BaseColor.CYAN);
            c2.setBackgroundColor(BaseColor.CYAN);
            c3.setBackgroundColor(BaseColor.CYAN);
            c4.setBackgroundColor(BaseColor.CYAN);
            tabla.addCell(c1);
            tabla.addCell(c2);
            tabla.addCell(c3);
            tabla.addCell(c4);
            

        String product = "SELECT d.Folio, d.IDP,d.id_venta, d.Precio, d.cantidad, p.IDP, p.Nombreproducto FROM ventas d INNER JOIN productos p ON d.IDP = p.IDP WHERE d.id_venta = ?";

            try {
                ps = con.prepareStatement(product);
                ps.setInt(1, idventa);
                rs = ps.executeQuery();
                while (rs.next()) {
                    double subTotal = rs.getInt("cantidad") * rs.getDouble("Precio");
                    tabla.addCell(rs.getString("cantidad"));
                    tabla.addCell(rs.getString("Nombreproducto"));
                    tabla.addCell(rs.getString("Precio"));
                    tabla.addCell(String.valueOf(subTotal));
                }

            } catch (SQLException e) {
                System.out.println(e.toString());
            }
            doc.add(tabla);
            Paragraph info = new Paragraph();
            info.add(Chunk.NEWLINE);
            info.add("Total S/: " + total);
            info.setAlignment(Element.ALIGN_RIGHT);
            doc.add(info);
            Paragraph firma = new Paragraph();
            firma.add(Chunk.NEWLINE);
            //firma.add("Cancelacion \n\n");
            firma.add("------------------------------------\n");
            firma.add("");
            firma.setAlignment(Element.ALIGN_CENTER);
            doc.add(firma);
            Paragraph gr = new Paragraph();
            gr.add(Chunk.NEWLINE);
            gr.add(mensaje);
            gr.setAlignment(Element.ALIGN_CENTER);
            doc.add(gr);
            doc.close();
            archivo.close();
            Desktop.getDesktop().open(salida);
        } catch (DocumentException | IOException e) {
            System.out.println(e.toString());
        }
    }
    
     public void pdfV2(int idventa,  double total, String usuario) {
        try {
            Date date = new Date();
            FileOutputStream archivo;
            String url = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
            File salida = new File(url + File.separator + "venta.pdf");
            archivo = new FileOutputStream(salida);
            Document doc = new Document();
            PdfWriter.getInstance(doc, archivo);
            doc.open();
            Image img = Image.getInstance(getClass().getResource("/Img/Model_a5.jpeg"));
            //Fecha

            // Formatter para la fecha
            SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy");

            // Formatter para la hora
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

            // Obtener la hora actual
            LocalTime horaActual = LocalTime.now();
            String horaFormateada = horaActual.format(timeFormatter);
            
            Paragraph fecha = new Paragraph();
            Font negrita = new Font(Font.FontFamily.TIMES_ROMAN, 11, Font.BOLD, BaseColor.BLACK);
            
            fecha.add(Chunk.NEWLINE);
            
            fecha.add("Vendedor: " + usuario + "\nFolio: " + idventa + "\nFecha: "
            + dateFormatter.format(date)+ "Hora: "+horaFormateada);
            
            PdfPTable Encabezado = new PdfPTable(4);
            Encabezado.setWidthPercentage(100);
            Encabezado.getDefaultCell().setBorder(0);
            float[] columnWidthsEncabezado = new float[]{20f, 30f, 70f, 40f};
            Encabezado.setWidths(columnWidthsEncabezado);
            Encabezado.setHorizontalAlignment(Element.ALIGN_CENTER);
            Encabezado.addCell(img);
            Encabezado.addCell("");
            //info empresa
            String config = "SELECT * FROM config";
            String mensaje = "";
            try {
                con = cn.getConnection();
                ps = con.prepareStatement(config);
                rs = ps.executeQuery();
                if (rs.next()) {
                    mensaje = rs.getString("mensaje");
                    Encabezado.addCell("ID:    " + rs.getString("ruc") + "\nNombre: " + rs.getString("nombre") + "\nTeléfono: " + rs.getString("telefono") + "\nDirección: " + rs.getString("direccion") + "\n\n");
                }
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
            //
            Encabezado.addCell(fecha);
            doc.add(Encabezado);
            //cliente
            Paragraph cli = new Paragraph();
            cli.add(Chunk.NEWLINE);
            //cli.add("DATOS DEL CLIENTE" + "\n\n");
            doc.add(cli);

            PdfPTable proveedor = new PdfPTable(3);
            proveedor.setWidthPercentage(100);
            proveedor.getDefaultCell().setBorder(0);
            float[] columnWidthsCliente = new float[]{50f, 25f, 25f};
            proveedor.setHorizontalAlignment(Element.ALIGN_LEFT);
            
            String prove = "SELECT * FROM clientes WHERE id = ?";
            try {
                ps = con.prepareStatement(prove);
                //ps.setInt(1, Cliente);
                rs = ps.executeQuery();
                if (rs.next()) {
                   
                } else {
                    proveedor.addCell("Publico en General");
                    proveedor.addCell("S/N");
                    proveedor.addCell("S/N" + "\n\n");
                }

            } catch (SQLException e) {
                System.out.println(e.toString());
            }
            doc.add(proveedor);

            PdfPTable tabla = new PdfPTable(4);
            tabla.setWidthPercentage(75);
            tabla.getDefaultCell().setBorder(0);
            float[] columnWidths = new float[]{4f, 5f, 4f, 4f};
            tabla.setWidths(columnWidths);
            tabla.setHorizontalAlignment(Element.ALIGN_CENTER);
            PdfPCell c1 = new PdfPCell(new Phrase("Cant.", negrita));
            PdfPCell c2 = new PdfPCell(new Phrase("Descripción.", negrita));
            PdfPCell c3 = new PdfPCell(new Phrase("P. unt.", negrita));
            PdfPCell c4 = new PdfPCell(new Phrase("P. Total", negrita));
            c1.setBorder(Rectangle.NO_BORDER);
            c2.setBorder(Rectangle.NO_BORDER);
            c3.setBorder(Rectangle.NO_BORDER);
            c4.setBorder(Rectangle.NO_BORDER);
            c1.setBackgroundColor(BaseColor.CYAN);
            c2.setBackgroundColor(BaseColor.CYAN);
            c3.setBackgroundColor(BaseColor.CYAN);
            c4.setBackgroundColor(BaseColor.CYAN);
            tabla.addCell(c1);
            tabla.addCell(c2);
            tabla.addCell(c3);
            tabla.addCell(c4);
            

        String product = "SELECT d.Folio, d.IDP,d.id_venta, d.Precio, d.cantidad, p.IDP, p.Nombreproducto FROM ventas d INNER JOIN productos p ON d.IDP = p.IDP WHERE d.id_venta = ?";

            try {
                ps = con.prepareStatement(product);
                ps.setInt(1, idventa);
                rs = ps.executeQuery();
                while (rs.next()) {
                    double subTotal = rs.getInt("cantidad") * rs.getDouble("Precio");
                    tabla.addCell(rs.getString("cantidad"));
                    tabla.addCell(rs.getString("Nombreproducto"));
                    tabla.addCell(rs.getString("Precio"));
                    tabla.addCell(String.valueOf(subTotal));
                }

            } catch (SQLException e) {
                System.out.println(e.toString());
            }
            doc.add(tabla);
            Paragraph info = new Paragraph();
            info.add(Chunk.NEWLINE);
            info.add("Total S/: " + total);
            info.setAlignment(Element.ALIGN_RIGHT);
            doc.add(info);
            Paragraph firma = new Paragraph();
            firma.add(Chunk.NEWLINE);
            //firma.add("Cancelacion \n\n");
            firma.add("------------------------------------\n");
            firma.add("");
            firma.setAlignment(Element.ALIGN_CENTER);
            doc.add(firma);
            Paragraph gr = new Paragraph();
            gr.add(Chunk.NEWLINE);
            gr.add(mensaje);
            gr.setAlignment(Element.ALIGN_CENTER);
            doc.add(gr);
            doc.close();
            archivo.close();
            Desktop.getDesktop().open(salida);
                // Print the PDF to the ticket printer
            printPDF(salida);
        } catch (DocumentException | IOException e) {
            System.out.println(e.toString());
        }
    }//modificar por minimo un me y un total de todas 
     
     public static void printPDF(File pdfFile) {
        try {
            Desktop desktop = Desktop.getDesktop();
            desktop.print(pdfFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
     
     
public void crearCorteDeCajaPDF(String fecha, String usuario) {
        try {
            // Obtener fecha y hora actuales
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatterFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm:ss");
            DateTimeFormatter formatterArchivo = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
            String fechaActual = now.format(formatterFecha);
            String horaActual = now.format(formatterHora);
            String fechaHoraArchivo = now.format(formatterArchivo);

            // Configuración del archivo de salida
            FileOutputStream archivo;
            String url = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
            File salida = new File(url + File.separator + "corte_caja_" + fechaHoraArchivo + ".pdf");
            archivo = new FileOutputStream(salida);
            Document doc = new Document();
            PdfWriter.getInstance(doc, archivo);
            doc.open();

            // Inserción de la imagen
            Image img = Image.getInstance(getClass().getResource("/Img/Model_a5.jpeg"));

            // Encabezado del documento
            Paragraph encabezado = new Paragraph("Reporte de Corte de Caja\n\n ", new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD));
            encabezado.setAlignment(Element.ALIGN_CENTER);
            doc.add(encabezado);
            // Información del usuario
            Paragraph infoUsuario = new Paragraph("Usuario: " + usuario + "\n\n", new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL));
            infoUsuario.setAlignment(Element.ALIGN_LEFT);
            doc.add(infoUsuario);

            // Información de la empresa en una tabla
            PdfPTable tablaEncabezado = new PdfPTable(4);
            tablaEncabezado.setWidthPercentage(100);
            tablaEncabezado.getDefaultCell().setBorder(0);
            float[] columnWidthsEncabezado = new float[]{20f, 30f, 70f, 40f};
            tablaEncabezado.setWidths(columnWidthsEncabezado);
            tablaEncabezado.setHorizontalAlignment(Element.ALIGN_CENTER);
            tablaEncabezado.addCell(img);

            // Celda vacía para separación
            tablaEncabezado.addCell("\n\n");

            // Consulta a la base de datos para obtener la información de la empresa
            String config = "SELECT * FROM config";
            try (Connection con = cn.getConnection();
                 PreparedStatement ps = con.prepareStatement(config);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String mensaje = rs.getString("mensaje");
                    tablaEncabezado.addCell("ID: " + rs.getString("ruc") + "\nNombre: " + rs.getString("nombre") +
                            "\nTeléfono: " + rs.getString("telefono") + "\nDirección: " + rs.getString("direccion") + "\n\n");
                }
            } catch (SQLException e) {
                System.out.println(e.toString());
            }

            // Adición de la fecha y hora al encabezado
            tablaEncabezado.addCell("Fecha: " + fechaActual + "\nHora: " + horaActual);
            doc.add(tablaEncabezado);

            // Obtener ventas del día
            String sql = "SELECT Folio, Vendedor, Total, Fecha FROM ventas_detalle WHERE Fecha = ?";
            double totalVentasDelDia = 0.0;
            int numeroVentas = 0;

            PdfPTable tablaVentas = new PdfPTable(4);
            tablaVentas.setWidthPercentage(100);
            tablaVentas.setHorizontalAlignment(Element.ALIGN_CENTER);
            tablaVentas.addCell("Folio");
            tablaVentas.addCell("Vendedor");
            tablaVentas.addCell("Total");
            tablaVentas.addCell("Fecha");

            try (Connection con = cn.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, fecha); // Establecer el parámetro de fecha
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        int folio = rs.getInt("Folio");
                        String vendedor = rs.getString("Vendedor");
                        double total = rs.getDouble("Total");
                        String fechaVenta = rs.getString("Fecha");

                        tablaVentas.addCell(String.valueOf(folio));
                        tablaVentas.addCell(vendedor);
                        tablaVentas.addCell(String.valueOf(total));
                        tablaVentas.addCell(fechaVenta);

                        totalVentasDelDia += total;
                        numeroVentas++;
                    }
                }
            } catch (SQLException e) {
                System.out.println("Error al ejecutar la consulta SQL: " + e.toString());
                e.printStackTrace();
            }

            doc.add(tablaVentas);

            // Total de Ventas del Día
            Paragraph totales = new Paragraph("Total de las Ventas del Día: S/ " + totalVentasDelDia +
                    "\nNúmero de Ventas: " + numeroVentas + "\n\n", new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD));
            totales.setAlignment(Element.ALIGN_RIGHT);
            doc.add(totales);

            doc.close();
            archivo.close();
            Desktop.getDesktop().open(salida);
        } catch (DocumentException | IOException e) {
            System.out.println("Error al generar el PDF: " + e.toString());
            e.printStackTrace();
        }
    }

public void crearReporteVentasPorSemana(String fechaInicio, String fechaFin, String usuario, String textoSemana) {
    try {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatterArchivo = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String fechaHoraArchivo = now.format(formatterArchivo);
        String url = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
        File salida = new File(url + File.separator + "ventas_por_semana_" + fechaHoraArchivo + ".pdf");
        FileOutputStream archivo = new FileOutputStream(salida);

        Document doc = new Document();
        PdfWriter.getInstance(doc, archivo);
        doc.open();

        // Encabezado principal
        Paragraph encabezado = new Paragraph("Reporte de Corte de Caja Semanal\n\n", new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD));
        encabezado.setAlignment(Element.ALIGN_CENTER);
        doc.add(encabezado);

        // Texto de la semana (rango)
        Paragraph semanaTexto = new Paragraph(textoSemana + "\n\n", new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD));
        semanaTexto.setAlignment(Element.ALIGN_CENTER);
        doc.add(semanaTexto);

        DateTimeFormatter formatterFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        String fechaActual = now.format(formatterFecha);
        String horaActual = now.format(formatterHora);

        // Imagen y tabla encabezado empresa
        Image img = Image.getInstance(getClass().getResource("/Img/Model_a5.jpeg"));
        PdfPTable tablaEncabezado = new PdfPTable(4);
        tablaEncabezado.setWidthPercentage(100);
        tablaEncabezado.getDefaultCell().setBorder(0);
        float[] columnWidthsEncabezado = new float[]{20f, 30f, 70f, 40f};
        tablaEncabezado.setWidths(columnWidthsEncabezado);
        tablaEncabezado.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaEncabezado.addCell(img);
        tablaEncabezado.addCell("\n");

        String config = "SELECT * FROM config";
        try (Connection con = cn.getConnection();
             PreparedStatement ps = con.prepareStatement(config);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                tablaEncabezado.addCell("ID: " + rs.getString("ruc") + "\nNombre: " + rs.getString("nombre") +
                        "\nTeléfono: " + rs.getString("telefono") + "\nDirección: " + rs.getString("direccion") + "\n\n");
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }

        tablaEncabezado.addCell("Fecha: " + fechaActual + "\nHora: " + horaActual);
        doc.add(tablaEncabezado);

        // Info usuario
        Paragraph infoUsuario = new Paragraph("Usuario: " + usuario + "\n\n", new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL));
        infoUsuario.setAlignment(Element.ALIGN_LEFT);
        doc.add(infoUsuario);

        // Tabla de ventas
        PdfPTable tablaVentas = new PdfPTable(4);
        tablaVentas.setWidthPercentage(100);
        tablaVentas.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaVentas.addCell("Folio");
        tablaVentas.addCell("Vendedor");
        tablaVentas.addCell("Total");
        tablaVentas.addCell("Fecha");

        String sql = "SELECT Folio, Vendedor, Total, Fecha " +
                     "FROM ventas_detalle " +
                     "WHERE STR_TO_DATE(Fecha, '%d/%m/%Y') BETWEEN ? AND ?";

        double totalVentas = 0.0;
        int numeroVentas = 0;

        try (Connection con = cn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, fechaInicio);
            ps.setString(2, fechaFin);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    tablaVentas.addCell(String.valueOf(rs.getInt("Folio")));
                    tablaVentas.addCell(rs.getString("Vendedor"));
                    tablaVentas.addCell(String.valueOf(rs.getDouble("Total")));
                    tablaVentas.addCell(rs.getString("Fecha"));

                    totalVentas += rs.getDouble("Total");
                    numeroVentas++;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        doc.add(tablaVentas);

        long totalRedondeado = Math.round(totalVentas);
        Paragraph totales = new Paragraph("Total de las Ventas de la Semana: S/ " + totalRedondeado +
                "\nNúmero de Ventas: " + numeroVentas + "\n\n", new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD));
        totales.setAlignment(Element.ALIGN_RIGHT);
        doc.add(totales);

        doc.close();
        archivo.close();
        Desktop.getDesktop().open(salida);

    } catch (DocumentException | IOException e) {
        e.printStackTrace();
    }
}



public void crearReporteVentasPorMes(String mes, String año,String usuario) {
    try {
        // Configuración del archivo de salida
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatterArchivo = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String fechaHoraArchivo = now.format(formatterArchivo);
        FileOutputStream archivo;
        String url = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
        File salida = new File(url + File.separator + "ventas_por_mes_" + fechaHoraArchivo + ".pdf");
        archivo = new FileOutputStream(salida);
        Document doc = new Document();
        PdfWriter.getInstance(doc, archivo);
        doc.open();
// Obtener fecha y hora actuales
// Encabezado del documento
            Paragraph encabezado = new Paragraph("Reporte de Corte de Caja Mensual\n\n ", new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD));
            encabezado.setAlignment(Element.ALIGN_CENTER);
            doc.add(encabezado);
            
            DateTimeFormatter formatterFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            DateTimeFormatter formatterHora = DateTimeFormatter.ofPattern("HH:mm:ss");
            String fechaActual = now.format(formatterFecha);
            String horaActual = now.format(formatterHora);
        
            // Inserción de la imagen
            Image img = Image.getInstance(getClass().getResource("/Img/Model_a5.jpeg"));  
            
            // Información del usuario
        Paragraph infoUsuario = new Paragraph("Usuario: " + usuario + "\n", new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL));
        infoUsuario.setAlignment(Element.ALIGN_LEFT);
        doc.add(infoUsuario);

            // Información de la empresa en una tabla
            PdfPTable tablaEncabezado = new PdfPTable(4);
            tablaEncabezado.setWidthPercentage(100);
            tablaEncabezado.getDefaultCell().setBorder(0);
            float[] columnWidthsEncabezado = new float[]{20f, 30f, 70f, 40f};
            tablaEncabezado.setWidths(columnWidthsEncabezado);
            tablaEncabezado.setHorizontalAlignment(Element.ALIGN_CENTER);
            tablaEncabezado.addCell(img);

            // Celda vacía para separación
            tablaEncabezado.addCell("\n");

            // Consulta a la base de datos para obtener la información de la empresa
            String config = "SELECT * FROM config";
            try (Connection con = cn.getConnection();
                 PreparedStatement ps = con.prepareStatement(config);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String mensaje = rs.getString("mensaje");
                    tablaEncabezado.addCell("ID: " + rs.getString("ruc") + "\nNombre: " + rs.getString("nombre") +
                            "\nTeléfono: " + rs.getString("telefono") + "\nDirección: " + rs.getString("direccion") + "\n\n");
                }
            } catch (SQLException e) {
                System.out.println(e.toString());
            }

            // Adición de la fecha y hora al encabezado
            tablaEncabezado.addCell("Fecha: " + fechaActual + "\nHora: " + horaActual);
            doc.add(tablaEncabezado);

        // Tabla para mostrar las ventas por mes
        PdfPTable tablaVentasPorMes = new PdfPTable(4);
        tablaVentasPorMes.setWidthPercentage(100);
        tablaVentasPorMes.setHorizontalAlignment(Element.ALIGN_CENTER);
        tablaVentasPorMes.addCell("Folio");
        tablaVentasPorMes.addCell("Vendedor");
        tablaVentasPorMes.addCell("Total");
        tablaVentasPorMes.addCell("Fecha");

        // Obtener ventas del mes específico
        String sql = "SELECT Folio, Vendedor, Total, Fecha " +
                     "FROM ventas_detalle " +
                     "WHERE DATE_FORMAT(STR_TO_DATE(Fecha, '%d/%m/%Y'), '%m') = ? AND DATE_FORMAT(STR_TO_DATE(Fecha, '%d/%m/%Y'), '%Y') = ?";
        double totalVentasPorMes = 0.0;
        int numeroVentas = 0;

        try (Connection con = cn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, mes); // Establecer el parámetro de mes
            ps.setString(2, año); // Establecer el parámetro de año
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int folio = rs.getInt("Folio");
                    String vendedor = rs.getString("Vendedor");
                    double total = rs.getDouble("Total");
                    String fechaVenta = rs.getString("Fecha");

                    tablaVentasPorMes.addCell(String.valueOf(folio));
                    tablaVentasPorMes.addCell(vendedor);
                    tablaVentasPorMes.addCell(String.valueOf(total));
                    tablaVentasPorMes.addCell(fechaVenta);

                    totalVentasPorMes += total;
                    numeroVentas++;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al ejecutar la consulta SQL: " + e.toString());
            e.printStackTrace();
        }

        doc.add(tablaVentasPorMes);

      // Redondear el total de ventas del mes
        long totalVentasRedondeado = Math.round(totalVentasPorMes);

        // Total de Ventas del Mes
        Paragraph totales = new Paragraph("Total de las Ventas del Mes: S/ " + totalVentasRedondeado +
                "\nNúmero de Ventas: " + numeroVentas + "\n\n", new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD));
        totales.setAlignment(Element.ALIGN_RIGHT);
        doc.add(totales);

        doc.close();
        archivo.close();
        Desktop.getDesktop().open(salida);
    } catch (DocumentException | IOException e) {
        System.out.println("Error al generar el PDF: " + e.toString());
        e.printStackTrace();
    }
}


}
