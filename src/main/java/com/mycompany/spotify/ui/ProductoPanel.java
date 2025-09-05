
package com.mycompany.spotify.ui;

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
import com.umg.spotify.service.MovimientoService;
import java.awt.Image;
import javax.swing.DefaultComboBoxModel;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class ProductoPanel extends javax.swing.JPanel {
    private DefaultTableModel modeloTabla;
    private ProductoService service = new ProductoService();
    private ProveedorService serviceProveedor = new ProveedorService();
    private List<ProveedorModel> listaProveedores;

    public ProductoPanel() {
        initComponents();
        tabla();
        cargarProveedores();

    }
    



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtName = new javax.swing.JPanel();
        lblProducto = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        btnCrear = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        lblUpdate = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtPrecioCosto = new javax.swing.JTextField();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel9 = new javax.swing.JLabel();
        txtPrecioVenta = new javax.swing.JTextField();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        jSeparator5 = new javax.swing.JSeparator();
        comboBoxProveedor = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        btnBorrar = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaProducto = new javax.swing.JTable();
        btnBuscar = new javax.swing.JButton();
        btnStock = new javax.swing.JButton();

        setBackground(new java.awt.Color(214, 248, 219));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(208, 235, 248));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtName.setBackground(new java.awt.Color(255, 255, 255));
        txtName.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtNameMouseEntered(evt);
            }
        });
        txtName.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblProducto.setFont(new java.awt.Font("Roboto", 0, 48)); // NOI18N
        txtName.add(lblProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 80, 70));

        jLabel6.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        jLabel6.setText("Nuevo Producto");
        txtName.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 40, -1, -1));

        jLabel7.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel7.setText("Nombre:");
        txtName.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 115, -1));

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
        txtName.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, 420, 34));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, 410, 10));

        btnCrear.setBackground(new java.awt.Color(2, 128, 44));
        btnCrear.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnCrear.setForeground(new java.awt.Color(255, 255, 255));
        btnCrear.setText("CREAR");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });
        txtName.add(btnCrear, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 640, 101, 41));

        btnActualizar.setBackground(new java.awt.Color(0, 102, 102));
        btnActualizar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        txtName.add(btnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 640, 150, 41));
        txtName.add(lblUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(518, 371, 100, 90));

        jLabel8.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel8.setText("Precio de costo:");
        txtName.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, -1, -1));

        txtPrecioCosto.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPrecioCosto.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtPrecioCosto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtPrecioCostoMousePressed(evt);
            }
        });
        txtPrecioCosto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPrecioCostoActionPerformed(evt);
            }
        });
        txtName.add(txtPrecioCosto, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 290, 98, 34));

        jSeparator2.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 330, 98, 10));

        jLabel9.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel9.setText("Precio de venta:");
        txtName.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 193, -1));

        txtPrecioVenta.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPrecioVenta.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtPrecioVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtPrecioVentaMousePressed(evt);
            }
        });
        txtPrecioVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPrecioVentaActionPerformed(evt);
            }
        });
        txtName.add(txtPrecioVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 370, 98, 34));

        jSeparator4.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator4.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 410, 98, 10));

        jLabel10.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel10.setText("Proveedor:");
        txtName.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 520, 143, -1));

        jLabel12.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel12.setText("Stock:");
        txtName.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 450, 100, -1));

        txtStock.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtStock.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtStock.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtStockMousePressed(evt);
            }
        });
        txtStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStockActionPerformed(evt);
            }
        });
        txtName.add(txtStock, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 440, 98, 34));

        jSeparator5.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator5.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 480, 98, 10));

        comboBoxProveedor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        txtName.add(comboBoxProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 520, 220, 40));

        jPanel1.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 510, 750));

        jPanel3.setBackground(new java.awt.Color(214, 248, 219));

        btnBorrar.setBackground(new java.awt.Color(153, 0, 0));
        btnBorrar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBorrar.setForeground(new java.awt.Color(255, 255, 255));
        btnBorrar.setText("BORRAR");
        btnBorrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBorrarActionPerformed(evt);
            }
        });

        tablaProducto.setBackground(new java.awt.Color(214, 248, 219));
        tablaProducto.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, "", null}
            },
            new String [] {
                "Id", "Nombre", "Tipo"
            }
        ));
        tablaProducto.setRowHeight(30);
        jScrollPane3.setViewportView(tablaProducto);

        btnBuscar.setBackground(new java.awt.Color(102, 102, 0));
        btnBuscar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnStock.setBackground(new java.awt.Color(0, 51, 153));
        btnStock.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnStock.setForeground(new java.awt.Color(255, 255, 255));
        btnStock.setText("+ STOCK");
        btnStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStockActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 550, Short.MAX_VALUE)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(53, 53, 53)
                .addComponent(btnStock, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(btnBorrar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 587, Short.MAX_VALUE)
                .addGap(51, 51, 51)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnStock, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(71, 71, 71))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 0, 550, 750));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1060, -1));
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        try {
            modeloTabla.setRowCount(0);
            List<ProductoModel> lista = service.getProducto(txtNombre.getText());
            for(ProductoModel c: lista){
                modeloTabla.addRow(new Object []{c.getId_producto(), c.getNombre(), "Q"+c.getPrecioCompra(),"Q"+c.getPrecioVenta(), c.getStock(), c.getProveedor().getNombre()});
            }
        } catch (Exception ex){
            JOptionPane.showMessageDialog(this, "error cargando clientes "+ex.getMessage());
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarActionPerformed
        // 1️⃣ Verificar que se haya seleccionado un producto
        int fila = tablaProducto.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un producto de la tabla.");
            return;
        }

        try {
            // 2️⃣ Confirmar eliminación
            int result = JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de borrar el producto?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (result == JOptionPane.YES_OPTION) {
                // 3️⃣ Obtener el ID del producto desde la tabla
                Object valor = tablaProducto.getValueAt(fila, 0); // columna 0 = ID
                int idProducto = Integer.parseInt(valor.toString());

                // 4️⃣ Llamar al servicio para eliminar
                service.deleteProducto(idProducto);
                JOptionPane.showMessageDialog(this, "Producto eliminado correctamente");

                // 5️⃣ Refrescar la tabla
                reInicio();
            } else {
                JOptionPane.showMessageDialog(this, "Acción cancelada");
            }

        } catch (Exception ex) {
            Logger.getLogger(ProductoPanel.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnBorrarActionPerformed

    private void btnStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStockActionPerformed
        int fila = tablaProducto.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un producto de la tabla.");
            return;
        }

        // Obtener el ID del producto desde la columna 0
        Object valor = tablaProducto.getValueAt(fila, 0);
        int idProducto = Integer.parseInt(valor.toString());

        // Preguntar cuánto stock agregar
        String input = JOptionPane.showInputDialog(this, "Ingrese la cantidad de stock a sumar:");
        if (input == null || input.isEmpty()) {
            return; // Canceló
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(input);
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this, "Ingrese un número positivo.");
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido.");
            return;
        }

        try {
            // Crear el movimiento tipo "entrada"
            MovimientoModel movimiento = new MovimientoModel();
            movimiento.setId_producto(idProducto);
            movimiento.setTipo("entrada"); // siempre suma stock
            movimiento.setCantidad(cantidad);

            MovimientoService service = new MovimientoService();
            service.createMovimiento(movimiento); // llama al endpoint /create

            JOptionPane.showMessageDialog(this, "Stock sumado correctamente.");


        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al sumar stock: " + ex.getMessage());
            ex.printStackTrace();
        }
        reInicio();
    }//GEN-LAST:event_btnStockActionPerformed

    private void txtNameMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNameMouseEntered
        manyThingsJaja();
    }//GEN-LAST:event_txtNameMouseEntered

    private void txtStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStockActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStockActionPerformed

    private void txtStockMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtStockMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStockMousePressed

    private void txtPrecioVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrecioVentaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrecioVentaActionPerformed

    private void txtPrecioVentaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPrecioVentaMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrecioVentaMousePressed

    private void txtPrecioCostoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrecioCostoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrecioCostoActionPerformed

    private void txtPrecioCostoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPrecioCostoMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrecioCostoMousePressed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // 1️⃣ Verificar que se haya seleccionado un producto en la tabla
        int fila = tablaProducto.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un producto de la tabla.");
            return;
        }

        try {
            // 2️⃣ Obtener el ID del producto desde la tabla
            int idProducto = (int) tablaProducto.getValueAt(fila, 0); // columna 0 = ID

            // 3️⃣ Traer el producto actual desde el servicio/API
            ProductoModel actual = service.getProductoById(idProducto);

            if (actual == null) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado con ID: " + idProducto);
                return;
            }

            // 4️⃣ Validaciones opcionales (como en crear)
            if (!txtNombre.getText().isEmpty()) {
                if (txtNombre.getText().matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "No puede ingresar solo números en el nombre");
                    return;
                }
                actual.setNombre(txtNombre.getText());
            }

            if (!txtPrecioCosto.getText().isEmpty()) {
                if (!txtPrecioCosto.getText().matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "El precio de costo solo debe contener números");
                    return;
                }
                actual.setPrecioCompra(Double.parseDouble(txtPrecioCosto.getText()));
            }

            if (!txtPrecioVenta.getText().isEmpty()) {
                actual.setPrecioVenta(Double.parseDouble(txtPrecioVenta.getText()));
            }

            if (!txtStock.getText().isEmpty()) {
                actual.setStock(Integer.parseInt(txtStock.getText()));
            }

            // 5️⃣ Actualizar proveedor si se cambió en el comboBox
            if (comboBoxProveedor.getSelectedItem() != null) {
                String nombreSeleccionado = (String) comboBoxProveedor.getSelectedItem();
                ProveedorModel proveedorSeleccionado = null;

                for (ProveedorModel p : listaProveedores) {
                    if (p.getNombre().equals(nombreSeleccionado)) {
                        proveedorSeleccionado = p;
                        break;
                    }
                }

                if (proveedorSeleccionado != null) {
                    actual.setId_proveedor(proveedorSeleccionado.getId_proveedor());
                } else {
                    JOptionPane.showMessageDialog(this, "Proveedor no encontrado");
                    return;
                }
            }

            // 6️⃣ Enviar la actualización al servicio/API
            ProductoModel actualizado = service.updateProducto(idProducto, actual);

            JOptionPane.showMessageDialog(this,
                "Producto actualizado con éxito. ID: " + idProducto);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Los valores numéricos deben ser válidos.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar producto: " + e.getMessage());
        }

        // 7️⃣ Reiniciar interfaz
        reInicio();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed

        if(txtNombre.getText().isEmpty() || txtPrecioVenta.getText().isEmpty() || txtPrecioCosto.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos deben ser rellenados");
        } else {
            // Validar nombre (no números)
            if (txtNombre.getText().matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "No puede ingresar solo números en el nombre");
                return;
            }

            // Validar teléfono (solo números)
            if (!txtPrecioCosto.getText().matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "El teléfono solo debe contener números");
                return;
            }

            // Obtener el nombre seleccionado
            String nombreSeleccionado = (String) comboBoxProveedor.getSelectedItem();
            ProveedorModel proveedorSeleccionado = null;

            // Buscar el proveedor correspondiente
            for (ProveedorModel p : listaProveedores) {
                if (p.getNombre().equals(nombreSeleccionado)) {
                    proveedorSeleccionado = p;
                    break;
                }
            }

            // Validar que se haya encontrado
            if (proveedorSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado");
                return;
            }
            Integer idProveedor = proveedorSeleccionado.getId_proveedor();

            // Si pasa las validaciones, creamos
            ProductoModel p = new ProductoModel();

            p.setNombre(txtNombre.getText());
            p.setPrecioCompra(Double.parseDouble(txtPrecioCosto.getText()));
            p.setPrecioVenta(Double.parseDouble(txtPrecioVenta.getText()));
            p.setStock(Integer.parseInt(txtStock.getText()));

            p.setId_proveedor(idProveedor);

            try {
                ProductoModel creado = service.createProducto(p);
                JOptionPane.showMessageDialog(null, "Producto creado con ID: " + creado.getId_producto());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al crear Producto: " + e.getMessage());
            }
        }

        reInicio();
    }//GEN-LAST:event_btnCrearActionPerformed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void txtNombreMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNombreMousePressed
        //        reStart(txtNombre);
    }//GEN-LAST:event_txtNombreMousePressed

    public void tabla(){
        modeloTabla = new DefaultTableModel(new String []{"Id", "Nombre","Compra", "Venta", "Stock", "Proveedor"}, 0); //solo lo del modelo
        tablaProducto.setModel(modeloTabla);
        
            tablaProducto.getColumnModel().getColumn(0).setPreferredWidth(20);   // Id
            tablaProducto.getColumnModel().getColumn(1).setPreferredWidth(200);  // Nombre
            tablaProducto.getColumnModel().getColumn(2).setPreferredWidth(65);   // Compra
            tablaProducto.getColumnModel().getColumn(3).setPreferredWidth(65);   // Venta
            tablaProducto.getColumnModel().getColumn(4).setPreferredWidth(40);   // Stock
            tablaProducto.getColumnModel().getColumn(5).setPreferredWidth(150);  // Proveedor
            
        try {
            modeloTabla.setRowCount(0);
            List<ProductoModel> lista = service.getProducto(txtNombre.getText());
            for(ProductoModel c: lista){
                modeloTabla.addRow(new Object []{c.getId_producto(), c.getNombre(), "Q" +c.getPrecioCompra(), "Q" +c.getPrecioVenta(), c.getStock(), c.getProveedor().getNombre()});
            }
        } catch (Exception ex){
            JOptionPane.showMessageDialog(this, "error cargando clientes "+ex.getMessage());
        }         
    }
    
    
    
    
    public void reStart(JTextField lblName){
        lblName.setText("");
        lblName.setForeground(Color.black);
    }
    
    
    public void reInicio(){
        reStart(txtNombre);
        reStart(txtPrecioVenta);
        reStart(txtPrecioCosto);
        reStart(txtStock);
        tabla();
    }
    
    public void cargarProveedores() {
        try {
            ProveedorService service = new ProveedorService();
            listaProveedores = service.getProveedor(""); // ⚠️ usar el atributo, NO declarar nueva variable

            comboBoxProveedor.removeAllItems();
            for (ProveedorModel p : listaProveedores) {
                comboBoxProveedor.addItem(p.getNombre()); // solo nombres
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar proveedores: " + e.getMessage());
        }
    }
    
    public void manyThingsJaja(){
        setImage(lblProducto, "/images/newProduct.png");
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
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBorrar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnStock;
    private javax.swing.JComboBox<String> comboBoxProveedor;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JLabel lblProducto;
    private javax.swing.JLabel lblUpdate;
    private javax.swing.JTable tablaProducto;
    private javax.swing.JPanel txtName;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecioCosto;
    private javax.swing.JTextField txtPrecioVenta;
    private javax.swing.JTextField txtStock;
    // End of variables declaration//GEN-END:variables
}
