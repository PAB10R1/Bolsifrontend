
package com.mycompany.spotify.ui;

import com.umg.spotify.model.MovimientoModel;
import com.umg.spotify.model.ProductoModel;
import com.umg.spotify.model.VentaModel;
import com.umg.spotify.service.MovimientoService;
import com.umg.spotify.service.ProductoService;
import com.umg.spotify.service.VentaService;
import java.awt.Image;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;


public class Balance extends javax.swing.JPanel {
    private DefaultTableModel modeloTablaCosto;
    private DefaultTableModel modeloTablaVenta;
    private MovimientoService serviceMovimiento = new MovimientoService();
    private VentaService serviceVenta = new VentaService();
    private ProductoService serviceProducto = new ProductoService();
    private List<MovimientoModel> listaCompra;
    private List<VentaModel> listaVenta;
    private double BALANCE = 0.0;
    
    public Balance() {
        initComponents();
        tablaCosto();
        tablaVenta();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tablaCosto = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        lblInversion = new javax.swing.JLabel();
        lblVenta = new javax.swing.JLabel();
        lblBalance = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        comboBoxMes = new javax.swing.JComboBox<>();
        comboBoxYear = new javax.swing.JComboBox<>();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaVenta = new javax.swing.JTable();
        jLabel12 = new javax.swing.JLabel();
        lblGanancia = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();

        jPanel1.setBackground(new java.awt.Color(255, 234, 234));
        jPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel1MouseEntered(evt);
            }
        });
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tablaCosto.setBackground(new java.awt.Color(255, 234, 234));
        tablaCosto.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Nombre", "Tipo"
            }
        ));
        tablaCosto.setGridColor(new java.awt.Color(153, 153, 153));
        tablaCosto.setRowHeight(30);
        tablaCosto.setSelectionBackground(new java.awt.Color(255, 234, 234));
        tablaCosto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                tablaCostoMouseEntered(evt);
            }
        });
        jScrollPane4.setViewportView(tablaCosto);

        jPanel1.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 540, 550));

        jLabel7.setFont(new java.awt.Font("Roboto", 1, 48)); // NOI18N
        jLabel7.setText("Balance de Gastos");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 20, -1, -1));

        jLabel10.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel10.setText("Inversion: Q");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 660, 140, 50));

        jLabel11.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel11.setText("Venta: Q");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 660, 100, 50));

        lblInversion.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jPanel1.add(lblInversion, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 660, 140, 50));

        lblVenta.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jPanel1.add(lblVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 660, 140, 50));
        jPanel1.add(lblBalance, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 80, 70));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        comboBoxMes.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        comboBoxMes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" }));
        comboBoxMes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboBoxMesActionPerformed(evt);
            }
        });

        comboBoxYear.setFont(new java.awt.Font("Roboto", 0, 18)); // NOI18N
        comboBoxYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2025", "2026", "2027", "2028", "2029", "2030", "2031", "2032", "2033", "2034", "2035" }));
        comboBoxYear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboBoxYearActionPerformed(evt);
            }
        });

        tablaVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Nombre", "Tipo"
            }
        ));
        tablaVenta.setRowHeight(30);
        jScrollPane3.setViewportView(tablaVenta);

        jLabel12.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel12.setText("Buscar:");

        lblGanancia.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N

        jLabel13.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel13.setText("Ganancia: Q");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 521, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addGap(60, 60, 60)
                        .addComponent(comboBoxMes, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39)
                        .addComponent(comboBoxYear, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(63, 63, 63))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblGanancia, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(109, 109, 109))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(27, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboBoxMes, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboBoxYear, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(2, 2, 2)))
                .addGap(30, 30, 30)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblGanancia, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 0, 520, 750));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1060, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 750, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void comboBoxMesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboBoxMesActionPerformed
tablaVenta();
tablaCosto();
calcularBalance();
    }//GEN-LAST:event_comboBoxMesActionPerformed

    private void comboBoxYearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboBoxYearActionPerformed
tablaVenta();
tablaCosto();
calcularBalance();
    }//GEN-LAST:event_comboBoxYearActionPerformed

    private void tablaCostoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaCostoMouseEntered

    }//GEN-LAST:event_tablaCostoMouseEntered

    private void jPanel1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseEntered
        manyThingsJaja();
    }//GEN-LAST:event_jPanel1MouseEntered

public void tablaCosto() {
    modeloTablaCosto = new DefaultTableModel(
        new String[]{"Id", "Producto", "Cantidad", "Precio", "Total"}, 0
    );
    tablaCosto.setModel(modeloTablaCosto);

    // Definir tamaños de columnas
    tablaCosto.getColumnModel().getColumn(0).setPreferredWidth(10);   // Id
    tablaCosto.getColumnModel().getColumn(1).setPreferredWidth(200);  // Producto
    tablaCosto.getColumnModel().getColumn(2).setPreferredWidth(40);   // Cantidad
    tablaCosto.getColumnModel().getColumn(3).setPreferredWidth(60);   // Precio
    tablaCosto.getColumnModel().getColumn(4).setPreferredWidth(60);   // Total

    // 👉 Renderer para mostrar Q sin perder el tipo numérico
    DefaultTableCellRenderer currencyRenderer = new DefaultTableCellRenderer() {
        @Override
        protected void setValue(Object value) {
            if (value instanceof Number) {
                setText("Q" + String.format("%.2f", ((Number) value).doubleValue()));
            } else {
                super.setValue(value);
            }
        }
    };
    tablaCosto.getColumnModel().getColumn(3).setCellRenderer(currencyRenderer); // Precio
    tablaCosto.getColumnModel().getColumn(4).setCellRenderer(currencyRenderer); // Total

    try {
        modeloTablaCosto.setRowCount(0);

        // Traer lista de movimientos y productos
        List<MovimientoModel> lista = serviceMovimiento.getMovimientos();
        List<ProductoModel> listaProductos = serviceProducto.getProducto("");

        // Obtener mes y año seleccionados
        int mesSeleccionado = comboBoxMes.getSelectedIndex(); // 0 = Enero
        int anoSeleccionado = Integer.parseInt((String) comboBoxYear.getSelectedItem());

        Calendar cal = Calendar.getInstance();

        for (MovimientoModel c : lista) {
            if (c.getFecha() != null) {
                cal.setTime(c.getFecha());
                int mes = cal.get(Calendar.MONTH);
                int ano = cal.get(Calendar.YEAR);

                if (mes != mesSeleccionado || ano != anoSeleccionado) {
                    continue; // saltar si no coincide
                }
            }

            // Buscar producto correspondiente
            ProductoModel producto = null;
            for (ProductoModel p : listaProductos) {
                if (p.getId_producto() == c.getId_producto()) {
                    producto = p;
                    break;
                }
            }

            String nombreProducto = (producto != null) ? producto.getNombre() : "Producto " + c.getId_producto();
            double precio = (producto != null) ? producto.getPrecioVenta() : 0;
            double total = precio * c.getCantidad();

            // 👉 Guardamos como double (no como String)
            modeloTablaCosto.addRow(new Object[]{
                c.getId_movimiento(),
                nombreProducto,
                c.getCantidad(),
                precio,
                total
            });
        }

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error cargando movimientos: " + ex.getMessage());
        ex.printStackTrace();
    }
}

public void tablaVenta() {
    // Formato de fecha
    SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    // Definir columnas
    modeloTablaVenta = new DefaultTableModel(
        new String[]{"ID Venta", "Fecha", "Total"}, 0
    );
    tablaVenta.setModel(modeloTablaVenta);

            tablaVenta.getColumnModel().getColumn(0).setPreferredWidth(10);   // Id
            tablaVenta.getColumnModel().getColumn(1).setPreferredWidth(200);  // Fecha
            tablaVenta.getColumnModel().getColumn(2).setPreferredWidth(40);   // Total


    try {
        modeloTablaVenta.setRowCount(0);

        // Traer lista de ventas desde el servicio
        List<VentaModel> listaVentas = serviceVenta.getVentas();

        // Obtener mes y año seleccionados en los comboBox
        int mesSeleccionado = comboBoxMes.getSelectedIndex(); // 0 = Enero
        int anoSeleccionado = Integer.parseInt((String) comboBoxYear.getSelectedItem());

        // Filtrar ventas por mes y año
        List<VentaModel> ventasFiltradas = new ArrayList<>();
        Calendar cal = Calendar.getInstance();
        for (VentaModel v : listaVentas) {
            if (v.getFecha() != null) {
                cal.setTime(v.getFecha());
                int mes = cal.get(Calendar.MONTH);
                int ano = cal.get(Calendar.YEAR);

                if (mes == mesSeleccionado && ano == anoSeleccionado) {
                    ventasFiltradas.add(v);
                }
            }
        }

        // Llenar la tabla con las ventas filtradas
        for (VentaModel v : ventasFiltradas) {
            String fechaFormateada = (v.getFecha() != null) ? formato.format(v.getFecha()) : "";
            modeloTablaVenta.addRow(new Object[]{
                v.getId_venta(),
                fechaFormateada,
                String.format("Q%.2f", v.getTotal())
            });
        }

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error cargando ventas: " + ex.getMessage());
        ex.printStackTrace();
    }
}



public void calcularBalance() {
    double totalVentas = 0;
    double totalCompras = 0;

    // Sumar todos los totales de la tabla de ventas
    for (int i = 0; i < tablaVenta.getRowCount(); i++) {
        Object valor = tablaVenta.getValueAt(i, 2); // columna 2 = Total
        if (valor != null) {
            // Quitar la letra Q si la tienes
            String strValor = valor.toString().replace("Q", "").trim();
            totalVentas += Double.parseDouble(strValor);
        }
    }

    // Sumar todos los totales de la tabla de movimientos/compras
    for (int i = 0; i < tablaCosto.getRowCount(); i++) {
        Object valor = tablaCosto.getValueAt(i, 4); // columna 4 = Total
        if (valor != null) {
            totalCompras += Double.parseDouble(valor.toString());
        }
    }

    // Calcular balance
    BALANCE = totalCompras - totalVentas;

    lblVenta.setText(String.valueOf(totalVentas));
    lblInversion.setText(String.valueOf(totalCompras));
    lblGanancia.setText(String.valueOf(BALANCE));
}

    public void manyThingsJaja(){
        setImage(lblBalance, "/images/Balance.png");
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
    private javax.swing.JComboBox<String> comboBoxMes;
    private javax.swing.JComboBox<String> comboBoxYear;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblBalance;
    private javax.swing.JLabel lblGanancia;
    private javax.swing.JLabel lblInversion;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JTable tablaCosto;
    private javax.swing.JTable tablaVenta;
    // End of variables declaration//GEN-END:variables
}
