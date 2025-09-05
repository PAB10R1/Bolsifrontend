
package com.mycompany.spotify.ui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;


public class Menu extends javax.swing.JFrame {


    public Menu() {
        initComponents();
        manyThingsJaja();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        panelBase = new FondoLogin();
        jPanel1 = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblProducto = new javax.swing.JLabel();
        lblProveedor = new javax.swing.JLabel();
        lblVenta = new javax.swing.JLabel();
        lblBalance = new javax.swing.JLabel();
        lblVentaIcon = new javax.swing.JLabel();
        lblProductoIcon = new javax.swing.JLabel();
        lblProveedorIcon = new javax.swing.JLabel();
        lblBalanceIcon = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlFondo.setBackground(new java.awt.Color(230, 243, 249));
        pnlFondo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelBase.setLayout(new java.awt.BorderLayout());
        pnlFondo.add(panelBase, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 0, 1050, 750));

        jPanel1.setBackground(new java.awt.Color(1, 76, 38));
        jPanel1.setForeground(new java.awt.Color(51, 0, 153));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblLogo.setBackground(new java.awt.Color(102, 51, 255));
        lblLogo.setForeground(new java.awt.Color(204, 51, 0));
        jPanel1.add(lblLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 230, 140));

        lblProducto.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        lblProducto.setForeground(new java.awt.Color(255, 255, 255));
        lblProducto.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblProducto.setText("Productos");
        lblProducto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblProductoMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblProductoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblProductoMouseExited(evt);
            }
        });
        jPanel1.add(lblProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 220, 150, 60));

        lblProveedor.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        lblProveedor.setForeground(new java.awt.Color(255, 255, 255));
        lblProveedor.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblProveedor.setText("Proveedores");
        lblProveedor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblProveedorMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblProveedorMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblProveedorMouseExited(evt);
            }
        });
        jPanel1.add(lblProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 310, 150, 60));

        lblVenta.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        lblVenta.setForeground(new java.awt.Color(255, 255, 255));
        lblVenta.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblVenta.setText("Ventas");
        lblVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblVentaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblVentaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblVentaMouseExited(evt);
            }
        });
        jPanel1.add(lblVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 400, 150, 60));

        lblBalance.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        lblBalance.setForeground(new java.awt.Color(255, 255, 255));
        lblBalance.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblBalance.setText("Balance");
        lblBalance.setMaximumSize(new java.awt.Dimension(77, 29));
        lblBalance.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBalanceMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblBalanceMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblBalanceMouseExited(evt);
            }
        });
        jPanel1.add(lblBalance, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 490, 150, 60));
        jPanel1.add(lblVentaIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 410, 40, 40));
        jPanel1.add(lblProductoIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 40, 40));
        jPanel1.add(lblProveedorIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 40, 40));
        jPanel1.add(lblBalanceIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 500, 40, 40));

        pnlFondo.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 240, 750));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFondo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblProductoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblProductoMouseClicked
        ProductoPanel panelStudents = new ProductoPanel();

        panelBase.removeAll();
        panelBase.add(panelStudents, BorderLayout.CENTER);
        panelBase.revalidate();
        panelBase.repaint();
    }//GEN-LAST:event_lblProductoMouseClicked

    private void lblProductoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblProductoMouseEntered
        put(lblProducto);
    }//GEN-LAST:event_lblProductoMouseEntered

    private void lblProductoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblProductoMouseExited
        quit(lblProducto);
    }//GEN-LAST:event_lblProductoMouseExited

    private void lblProveedorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblProveedorMouseClicked
        ProveedorPanel panelTeachers = new ProveedorPanel();

        panelBase.removeAll();
        panelBase.add(panelTeachers, BorderLayout.CENTER);
        panelBase.revalidate();
        panelBase.repaint();
    }//GEN-LAST:event_lblProveedorMouseClicked

    private void lblProveedorMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblProveedorMouseEntered
        put(lblProveedor);
    }//GEN-LAST:event_lblProveedorMouseEntered

    private void lblProveedorMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblProveedorMouseExited
        quit(lblProveedor);
    }//GEN-LAST:event_lblProveedorMouseExited

    private void lblVentaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVentaMouseClicked
        VentaPanel panelCourses = new VentaPanel();

        panelBase.removeAll();
        panelBase.add(panelCourses, BorderLayout.CENTER);
        panelBase.revalidate();
        panelBase.repaint();
    }//GEN-LAST:event_lblVentaMouseClicked

    private void lblVentaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVentaMouseEntered
        put(lblVenta);
    }//GEN-LAST:event_lblVentaMouseEntered

    private void lblVentaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVentaMouseExited
        quit(lblVenta);
    }//GEN-LAST:event_lblVentaMouseExited

    private void lblBalanceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBalanceMouseClicked
    Autenticacion auth = new Autenticacion(this);
    auth.setVisible(true); // Esto **detiene la ejecución** hasta que se cierre el diálogo

    if(auth.getValido() == 1) {
        Balance panelReports = new Balance();

        panelBase.removeAll();
        panelBase.add(panelReports, BorderLayout.CENTER);
        panelBase.revalidate();
        panelBase.repaint();
    } else {
        JOptionPane.showMessageDialog(this, "Acceso denegado");
    }
    }//GEN-LAST:event_lblBalanceMouseClicked

    private void lblBalanceMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBalanceMouseEntered
        put(lblBalance);
    }//GEN-LAST:event_lblBalanceMouseEntered

    private void lblBalanceMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBalanceMouseExited
        quit(lblBalance);
    }//GEN-LAST:event_lblBalanceMouseExited

    public void put(JLabel lbl){
        lbl.setFont(lbl.getFont().deriveFont(Font.BOLD));
    }
    
    public void quit(JLabel lbl){
        lbl.setFont(lbl.getFont().deriveFont(Font.PLAIN));
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Menu().setVisible(true);
            }
        });
    }

    public void manyThingsJaja(){
        setImage(lblLogo, "/images/logo.png"); // ruta relativa
        
        setImage(lblProductoIcon,"/images/product.png");
        setImage(lblProveedorIcon,"/images/provider.png");
        setImage(lblVentaIcon,"/images/money.png");
        setImage(lblBalanceIcon,"/images/reportsicon.png");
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
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBalance;
    private javax.swing.JLabel lblBalanceIcon;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblProducto;
    private javax.swing.JLabel lblProductoIcon;
    private javax.swing.JLabel lblProveedor;
    private javax.swing.JLabel lblProveedorIcon;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JLabel lblVentaIcon;
    private javax.swing.JPanel panelBase;
    private javax.swing.JPanel pnlFondo;
    // End of variables declaration//GEN-END:variables
}
