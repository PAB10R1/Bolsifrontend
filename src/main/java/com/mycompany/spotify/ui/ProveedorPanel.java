
package com.mycompany.spotify.ui;

import com.umg.spotify.model.ProveedorModel;
import com.umg.spotify.service.ProveedorService;
import java.awt.Color;
import java.awt.Image;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class ProveedorPanel extends javax.swing.JPanel {
    private DefaultTableModel modeloTabla;
    private ProveedorService service = new ProveedorService();

    public ProveedorPanel() {
        initComponents();
        tabla();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtName = new javax.swing.JPanel();
        lblProvider = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        btnCrear = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        lblUpdate = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel12 = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel13 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jSeparator6 = new javax.swing.JSeparator();
        jLabel14 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnBorrar = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaProveedor = new javax.swing.JTable();
        btnBuscar1 = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(208, 235, 248));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtName.setBackground(new java.awt.Color(255, 255, 255));
        txtName.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                txtNameMouseEntered(evt);
            }
        });
        txtName.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblProvider.setFont(new java.awt.Font("Roboto", 0, 48)); // NOI18N
        txtName.add(lblProvider, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 94, 81));

        jLabel6.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        jLabel6.setText("Proveedor");
        txtName.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 80, 300, -1));

        jLabel7.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel7.setText("Nombre:");
        txtName.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 115, -1));

        txtNombre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNombre.setForeground(new java.awt.Color(204, 204, 204));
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
        txtName.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, 350, 34));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, 350, 10));

        btnCrear.setBackground(new java.awt.Color(2, 128, 44));
        btnCrear.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnCrear.setForeground(new java.awt.Color(255, 255, 255));
        btnCrear.setText("CREAR");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });
        txtName.add(btnCrear, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 640, 101, 41));

        btnActualizar.setBackground(new java.awt.Color(0, 102, 102));
        btnActualizar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        txtName.add(btnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 640, 160, 41));
        txtName.add(lblUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(518, 371, 100, 90));

        jSeparator3.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 330, 170, 10));

        jLabel12.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel12.setText("Dirección:");
        txtName.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 360, 150, -1));

        txtDireccion.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtDireccion.setForeground(new java.awt.Color(204, 204, 204));
        txtDireccion.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtDireccion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtDireccionMousePressed(evt);
            }
        });
        txtDireccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDireccionActionPerformed(evt);
            }
        });
        txtName.add(txtDireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 410, 350, 34));

        jSeparator5.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator5.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 450, 350, 10));

        jLabel13.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel13.setText("Email:");
        txtName.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 480, 115, -1));

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtEmail.setForeground(new java.awt.Color(204, 204, 204));
        txtEmail.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtEmail.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtEmailMousePressed(evt);
            }
        });
        txtEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmailActionPerformed(evt);
            }
        });
        txtName.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 520, 350, 34));

        jSeparator6.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator6.setForeground(new java.awt.Color(0, 0, 0));
        txtName.add(jSeparator6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 560, 350, 10));

        jLabel14.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel14.setText("Telefono:");
        txtName.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, 115, -1));

        txtTelefono.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTelefono.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtTelefono.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtTelefonoMousePressed(evt);
            }
        });
        txtTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefonoActionPerformed(evt);
            }
        });
        txtName.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 290, 170, 30));

        jLabel8.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        jLabel8.setText("Nuevo ");
        txtName.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 20, 160, -1));

        jPanel1.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 450, 750));

        jPanel3.setBackground(new java.awt.Color(255, 255, 218));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnBorrar.setBackground(new java.awt.Color(153, 0, 0));
        btnBorrar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBorrar.setForeground(new java.awt.Color(255, 255, 255));
        btnBorrar.setText("BORRAR");
        btnBorrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBorrarActionPerformed(evt);
            }
        });
        jPanel3.add(btnBorrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 640, -1, 40));

        tablaProveedor.setBackground(new java.awt.Color(255, 255, 218));
        tablaProveedor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, "", null}
            },
            new String [] {
                "Id", "Nombre", "Tipo"
            }
        ));
        tablaProveedor.setRowHeight(30);
        jScrollPane3.setViewportView(tablaProveedor);

        jPanel3.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 610, 587));

        btnBuscar1.setBackground(new java.awt.Color(102, 102, 0));
        btnBuscar1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnBuscar1.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar1.setText("BUSCAR");
        btnBuscar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscar1ActionPerformed(evt);
            }
        });
        jPanel3.add(btnBuscar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 640, 130, 41));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 0, 610, 750));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1060, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 750, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtNombreMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNombreMousePressed
                reStart(txtNombre);
    }//GEN-LAST:event_txtNombreMousePressed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        if(txtNombre.getText().isEmpty() || txtTelefono.getText().isEmpty() || txtDireccion.getText().isEmpty() || txtEmail.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos deben ser rellenados");
        } else {
            // Validar nombre (no números)
            if (txtNombre.getText().matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "No puede ingresar solo números en el nombre");
                return;
            }

            // Validar teléfono (solo números)
            if (!txtTelefono.getText().matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "El teléfono solo debe contener números");
                return;
            }

            // Si pasa las validaciones, creamos
            ProveedorModel p = new ProveedorModel();
            p.setId_proveedor(null);
            p.setNombre(txtNombre.getText());
            p.setTelefono(txtTelefono.getText());
            p.setDireccion(txtDireccion.getText());
            p.setEmail(txtEmail.getText());

            try {
                ProveedorModel creado = service.createProveedor(p);
                JOptionPane.showMessageDialog(null, "Proveedor creado con ID: " + creado.getId_proveedor());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al crear proveedor: " + e.getMessage());
            }
        }

        reInicio();
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
    // verifica que se haya seleccionado
            int fila = tablaProveedor.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un proveedor de la tabla.");
                return;
            }


        try {
            int idProveedor = (int) tablaProveedor.getValueAt(fila, 0); //toma el id de la fila seleccionada

            // 1️⃣ Obtener el proveedor actual desde la API
            ProveedorModel actual = service.getProveedorById(idProveedor);

            if (actual == null) {
                JOptionPane.showMessageDialog(this, "Proveedor no encontrado con ID: " + idProveedor);
                return;
            }

            //Esta seccion sirve para que el usuairo solo llene lo que le interese, y no escriba todo 
            if (!txtNombre.getText().isEmpty()) actual.setNombre(txtNombre.getText());
            if (!txtTelefono.getText().isEmpty()) actual.setTelefono(txtTelefono.getText());
            if (!txtDireccion.getText().isEmpty()) actual.setDireccion(txtDireccion.getText());
            if (!txtEmail.getText().isEmpty()) actual.setEmail(txtEmail.getText());

            ProveedorModel actualizado = service.updateProveedor(idProveedor, actual);//envio el objeto

            JOptionPane.showMessageDialog(this, 
                "Proveedor actualizado con éxito. ID: " + idProveedor);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número válido.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar proveedor: " + e.getMessage());
        }
        
        reInicio();

    }//GEN-LAST:event_btnActualizarActionPerformed

    private void txtNameMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNameMouseEntered
        manyThingsJaja();
    }//GEN-LAST:event_txtNameMouseEntered

    private void btnBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarActionPerformed
        int fila = tablaProveedor.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un proveedor de la tabla.");
            return;
        }

        try {
            int result = JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de borrar el registro?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (result == JOptionPane.YES_OPTION) {
                Object valor = tablaProveedor.getValueAt(fila, 0); // columna 0 = ID
                int idProveedor = Integer.parseInt(valor.toString());

                service.deleteProveedor(idProveedor);
                JOptionPane.showMessageDialog(this, "Registro eliminado correctamente");

                reInicio(); // refresca la tabla después de eliminar
            } else {
                JOptionPane.showMessageDialog(this, "Acción cancelada");
            }
        } catch (Exception ex) {
            Logger.getLogger(ProveedorPanel.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnBorrarActionPerformed

    private void txtDireccionMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtDireccionMousePressed
        reStart(txtDireccion);        
    }//GEN-LAST:event_txtDireccionMousePressed

    private void txtDireccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDireccionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDireccionActionPerformed

    private void txtEmailMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtEmailMousePressed
        reStart(txtEmail);
    }//GEN-LAST:event_txtEmailMousePressed

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEmailActionPerformed

    private void txtTelefonoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtTelefonoMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoMousePressed

    private void txtTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoActionPerformed

    private void btnBuscar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscar1ActionPerformed
        try {
            modeloTabla.setRowCount(0);
            List<ProveedorModel> lista = service.getProveedor(txtNombre.getText());
            for(ProveedorModel c: lista){
                modeloTabla.addRow(new Object []{c.getId_proveedor(), c.getNombre(), c.getTelefono(), c.getEmail(), c.getDireccion()});
            }
        } catch (Exception ex){
            JOptionPane.showMessageDialog(this, "error cargando clientes "+ex.getMessage());
        }
    }//GEN-LAST:event_btnBuscar1ActionPerformed

    public void tabla(){
        modeloTabla = new DefaultTableModel(new String []{"Id", "Nombre","Telefono", "Email", "Direccion"}, 0); //solo lo del modelo
        tablaProveedor.setModel(modeloTabla);
        
            tablaProveedor.getColumnModel().getColumn(0).setPreferredWidth(2);   // Id
            tablaProveedor.getColumnModel().getColumn(1).setPreferredWidth(120);  // Nombre
            tablaProveedor.getColumnModel().getColumn(2).setPreferredWidth(60);   // telefono
            tablaProveedor.getColumnModel().getColumn(3).setPreferredWidth(120);   // email
            tablaProveedor.getColumnModel().getColumn(4).setPreferredWidth(150);   // direccion
        
        try {
            modeloTabla.setRowCount(0);
            List<ProveedorModel> lista = service.getProveedor(txtNombre.getText());
            for(ProveedorModel c: lista){
                modeloTabla.addRow(new Object []{c.getId_proveedor(), c.getNombre(), c.getTelefono(), c.getEmail(), c.getDireccion()});
            }
        } catch (Exception ex){
            JOptionPane.showMessageDialog(this, "error cargando proveedores"+ex.getMessage());
        }         
    }
    
    public void reStart(JTextField lblName){
        lblName.setText("");
        lblName.setForeground(Color.black);
    }
    
    
    public void reInicio(){
        reStart(txtNombre);
        reStart(txtTelefono);
        reStart(txtDireccion);
        reStart(txtEmail);
        tabla();
    }
    
    public void manyThingsJaja(){
        setImage(lblProvider, "/images/newProvider.png");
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
    private javax.swing.JButton btnBuscar1;
    private javax.swing.JButton btnCrear;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JLabel lblProvider;
    private javax.swing.JLabel lblUpdate;
    private javax.swing.JTable tablaProveedor;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JPanel txtName;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
