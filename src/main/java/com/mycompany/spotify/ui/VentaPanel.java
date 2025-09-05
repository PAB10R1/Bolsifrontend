
package com.mycompany.spotify.ui;

import com.umg.spotify.model.DetalleVentaModel;
import com.umg.spotify.model.MovimientoModel;
import com.umg.spotify.model.ProductoModel;
import com.umg.spotify.service.ProductoService;
import java.awt.Color;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import com.umg.spotify.service.ProveedorService;
import com.umg.spotify.model.ProveedorModel;
import com.umg.spotify.model.VentaModel;
import com.umg.spotify.service.MovimientoService;
import com.umg.spotify.service.VentaService;
import java.awt.Image;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.DefaultComboBoxModel;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.table.DefaultTableCellRenderer;

public class VentaPanel extends javax.swing.JPanel {
    private DefaultTableModel modeloTabla;
    private DefaultTableModel modeloTablaDetalle;
    private ProductoService service = new ProductoService();
    private ProveedorService serviceProveedor = new ProveedorService();
    private List<ProveedorModel> listaProveedores;

    public VentaPanel() {
        initComponents();
        tabla();
        tablaDetalle();
    }
    



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtName = new javax.swing.JPanel();
        lblUpdate = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaProducto = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnBuscar = new javax.swing.JButton();
        btnVender = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        btnAgregar = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaDetalle = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblVenta = new javax.swing.JLabel();

        setBackground(new java.awt.Color(214, 248, 219));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(208, 235, 248));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtName.setBackground(new java.awt.Color(222, 222, 255));
        txtName.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtNameMouseEntered(evt);
            }
        });
        txtName.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        txtName.add(lblUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(518, 371, 100, 90));

        tablaProducto.setBackground(new java.awt.Color(222, 222, 255));
        tablaProducto.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, "", null}
            },
            new String [] {
                "Id", "Nombre", "Tipo"
            }
        ));
        tablaProducto.setRowHeight(30);
        tablaProducto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                tablaProductoMouseEntered(evt);
            }
        });
        jScrollPane3.setViewportView(tablaProducto);

        txtName.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 87, 490, 660));

        jLabel10.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        jLabel10.setText("Listado de Productos");
        txtName.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, -1, -1));

        jPanel1.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 490, 750));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnBuscar.setBackground(new java.awt.Color(102, 102, 0));
        btnBuscar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel3.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 180, 115, 41));

        btnVender.setBackground(new java.awt.Color(0, 102, 102));
        btnVender.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnVender.setForeground(new java.awt.Color(255, 255, 255));
        btnVender.setText("VENDER");
        btnVender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVenderActionPerformed(evt);
            }
        });
        jPanel3.add(btnVender, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 660, 115, 41));

        jLabel6.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel6.setText("Detalle:");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(17, 267, -1, -1));

        btnAgregar.setBackground(new java.awt.Color(2, 128, 44));
        btnAgregar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("AGREGAR");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        jPanel3.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 260, -1, 41));

        jLabel7.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel7.setText("Nombre:");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(17, 131, 115, -1));

        txtNombre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNombre.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtNombre.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtNombreMousePressed(evt);
            }
        });
        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });
        jPanel3.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(17, 181, 316, 34));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        jPanel3.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(17, 221, 316, 10));

        jLabel8.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        jLabel8.setText("Ventas");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(112, 22, -1, 66));

        tablaDetalle.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tablaDetalle.setRowHeight(30);
        jScrollPane1.setViewportView(tablaDetalle);

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 323, 570, 296));

        jLabel9.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel9.setText("Total: Q");
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(39, 661, -1, -1));

        lblTotal.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jPanel3.add(lblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(134, 661, 153, 32));
        jPanel3.add(lblVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(17, 22, 83, 74));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 0, 570, 750));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1060, -1));
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        int fila = tablaProducto.getSelectedRow();


        if(fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto.");
            return;
        }

        int idProducto = (int) tablaProducto.getValueAt(fila, 0);
        String nombre = (String) tablaProducto.getValueAt(fila, 1);
        double precio = (double) tablaProducto.getValueAt(fila, 2);
        int stock = (int) tablaProducto.getValueAt(fila, 3);

        // Preguntar cantidad
        String input = JOptionPane.showInputDialog(this, "Cantidad a vender:");
        if(input == null || input.isEmpty()) return;
        int cantidad;
        try {
            cantidad = Integer.parseInt(input);
            if(cantidad <= 0 || cantidad > stock) {
                JOptionPane.showMessageDialog(this, "Cantidad inválida.");
                return;
            }
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido.");
            return;
        }

        // Agregar a tablaVenta
        DefaultTableModel modelVenta = (DefaultTableModel) tablaDetalle.getModel();
        modelVenta.addRow(new Object[]{idProducto, nombre, precio, cantidad, precio*cantidad});
        actualizarTotal();
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        try {
            modeloTabla.setRowCount(0);
            List<ProductoModel> lista = service.getProducto(txtNombre.getText());
            for(ProductoModel c: lista){
                modeloTabla.addRow(new Object []{c.getId_producto(), c.getNombre(),c.getPrecioVenta(), c.getStock()});
            }
        } catch (Exception ex){
            JOptionPane.showMessageDialog(this, "error cargando clientes "+ex.getMessage());
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void txtNameMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNameMouseEntered
        //manyThingsJaja();
    }//GEN-LAST:event_txtNameMouseEntered

    private void btnVenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVenderActionPerformed
        try {
             // 1️⃣ Recorremos la tabla de detalles para armar la lista de DetalleVentaModel
             List<DetalleVentaModel> detalles = new ArrayList<>();
             for (int i = 0; i < tablaDetalle.getRowCount(); i++) {
                 int idProducto = (int) tablaDetalle.getValueAt(i, 0);
                 String nombre = (String) tablaDetalle.getValueAt(i, 1);
                 double precioUnitario = (double) tablaDetalle.getValueAt(i, 2);
                 int cantidad = (int) tablaDetalle.getValueAt(i, 3);

                 DetalleVentaModel detalle = new DetalleVentaModel();
                 detalle.setId_producto(idProducto);
                 detalle.setCantidad(cantidad);
                 detalle.setPrecio_unitario(precioUnitario);

                 detalles.add(detalle);
             }

             if (detalles.isEmpty()) {
                 JOptionPane.showMessageDialog(this, "No hay productos en la venta");
                 return;
             }

             // 2️⃣ Crear objeto VentaModel y asignar la lista de detalles
             VentaModel venta = new VentaModel();
             venta.setDetalles(detalles);

             // 3️⃣ Llamar al servicio para crear la venta
             VentaService service = new VentaService();
             VentaModel creado = service.createVenta(venta);

             // 4️⃣ Mostrar mensaje de éxito
             JOptionPane.showMessageDialog(this, "Venta exitosa");

             // 5️⃣ Limpiar tabla de detalles
             DefaultTableModel modeloTablaDetalle = (DefaultTableModel) tablaDetalle.getModel();
             modeloTablaDetalle.setRowCount(0);

             // 6️⃣ Reiniciar campos si tienes
             reInicio();

         } catch (Exception ex) {
             JOptionPane.showMessageDialog(this, "Error al crear la venta: " + ex.getMessage());
             ex.printStackTrace();
         }
        lblTotal.setText("");
    }//GEN-LAST:event_btnVenderActionPerformed

    private void txtNombreMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNombreMousePressed
        //        reStart(txtNombre);
    }//GEN-LAST:event_txtNombreMousePressed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void tablaProductoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaProductoMouseEntered
        manyThingsJaja();
    }//GEN-LAST:event_tablaProductoMouseEntered

    public void tabla(){
        modeloTabla = new DefaultTableModel(new String []{"Id", "Nombre", "Precio", "Stock"}, 0); //solo lo del modelo
        tablaProducto.setModel(modeloTabla);
        
            tablaProducto.getColumnModel().getColumn(0).setPreferredWidth(10);   // Id
            tablaProducto.getColumnModel().getColumn(1).setPreferredWidth(250);  // Nombre
            tablaProducto.getColumnModel().getColumn(2).setPreferredWidth(40);   // precio
            tablaProducto.getColumnModel().getColumn(3).setPreferredWidth(40);   // stock
        
                // Renderizador para mostrar la "Q" en la columna de Precio
                tablaProducto.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
                    @Override
                    public void setValue(Object value) {
                        if (value instanceof Number) {
                            setText("Q" + value.toString());
                        } else {
                            setText(value == null ? "" : value.toString());
                        }
                    }
                });
    
        try {
            modeloTabla.setRowCount(0);
            List<ProductoModel> lista = service.getProducto(txtNombre.getText());
            for(ProductoModel c: lista){
                modeloTabla.addRow(new Object []{c.getId_producto(), c.getNombre(), +c.getPrecioVenta(), c.getStock()});
            }
        } catch (Exception ex){
            JOptionPane.showMessageDialog(this, "error cargando clientes "+ex.getMessage());
        }         
    }
    
    public void tablaDetalle(){
        modeloTablaDetalle = new DefaultTableModel(new String []{"Id", "Nombre", "Precio", "Stock", "total"}, 0); //solo lo del modelo
        tablaDetalle.setModel(modeloTablaDetalle);

            tablaDetalle.getColumnModel().getColumn(0).setPreferredWidth(10);   // Id
            tablaDetalle.getColumnModel().getColumn(1).setPreferredWidth(200);  // Nombre
            tablaDetalle.getColumnModel().getColumn(2).setPreferredWidth(40);   // precio
            tablaDetalle.getColumnModel().getColumn(3).setPreferredWidth(30);   // stock
            tablaDetalle.getColumnModel().getColumn(3).setPreferredWidth(40);   // stock
        
        // Renderizador para mostrar "Q" en Precio
        tablaDetalle.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public void setValue(Object value) {
                if (value instanceof Number) {
                    setText("Q" + value.toString());
                } else {
                    setText(value == null ? "" : value.toString());
                }
            }
        });

        // Renderizador para mostrar "Q" en Total
        tablaDetalle.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public void setValue(Object value) {
                if (value instanceof Number) {
                    setText("Q" + value.toString());
                } else {
                    setText(value == null ? "" : value.toString());
                }
            }
    });        
    }
    
    
    
    
    public void reStart(JTextField lblName){
        lblName.setText("");
        lblName.setForeground(Color.black);
    }
    
    
    public void reInicio(){
        reStart(txtNombre);
        tabla();
    }
    
    private void actualizarTotal() {
        double total = 0;
        for (int i = 0; i < tablaDetalle.getRowCount(); i++) {
            double precio = Double.parseDouble(tablaDetalle.getValueAt(i, 2).toString()); // columna precio unitario
            int cantidad = Integer.parseInt(tablaDetalle.getValueAt(i, 3).toString());   // columna cantidad
            total += precio * cantidad;
        }
        lblTotal.setText(String.valueOf(total));
    }
    
    public void manyThingsJaja(){
        setImage(lblVenta, "/images/newVenta.png");
    }
    
    public void setImage(JLabel lblName, String resourcePath) {
        java.net.URL imgURL = getClass().getResource(resourcePath);
        if (imgURL != null) {
            ImageIcon imagen = new ImageIcon(imgURL);
            Icon icono = new ImageIcon(
                imagen.getImage().getScaledInstance(
                    lblName.getWidth(), 
                    lblName.getHeight(), 
                    Image.SCALE_SMOOTH
                )
            );
            lblName.setIcon(icono);
            System.out.println("Si encontramos la imagen jaja");
        } else {
            System.err.println("⚠ No se encontró la imagen: " + resourcePath);
        }
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnVender;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblUpdate;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JTable tablaDetalle;
    private javax.swing.JTable tablaProducto;
    private javax.swing.JPanel txtName;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
