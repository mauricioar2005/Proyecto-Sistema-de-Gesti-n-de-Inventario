/*
 * Menú principal
 */
package Vista;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import javax.swing.JInternalFrame;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;
import javax.swing.JOptionPane;

import Vista.JifProductos;
import Vista.JifClientes;
import Vista.JifPedidos;

import Controlador.ControladorProductos;
import Controlador.ControladorClientes;
import Controlador.ControladorPedidos;

import Modelo.Productos;
import Modelo.Clientes;
import Modelo.Pedido;

public class JfMenu extends javax.swing.JFrame {

    private String usuarioActual;

    // referencia al menú "Clientes"
    private JMenuItem JimClientes;

    public JfMenu() {
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);

        cargarIconos();
        agregarMenuClientes();
    }

    public JfMenu(String usuarioActual) {
        this();
        this.usuarioActual = usuarioActual;
        setTitle("Sistema - Usuario: " + usuarioActual);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Pantalla = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        JimProductos = new javax.swing.JMenuItem();
        jSeparator2 = new javax.swing.JPopupMenu.Separator();
        JimPedidos = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        JimSalir = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Pantalla.setBackground(new java.awt.Color(153, 204, 255));

        javax.swing.GroupLayout PantallaLayout = new javax.swing.GroupLayout(Pantalla);
        Pantalla.setLayout(PantallaLayout);
        PantallaLayout.setHorizontalGroup(
            PantallaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 517, Short.MAX_VALUE)
        );
        PantallaLayout.setVerticalGroup(
            PantallaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 367, Short.MAX_VALUE)
        );

        jMenu1.setText("Menu");

        JimProductos.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_C, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        JimProductos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Assets/Productos.png"))); // NOI18N
        JimProductos.setText("Inventario");
        JimProductos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JimProductosActionPerformed(evt);
            }
        });
        jMenu1.add(JimProductos);
        jMenu1.add(jSeparator2);

        JimPedidos.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_X, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        JimPedidos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Assets/Pedidos.png"))); // NOI18N
        JimPedidos.setText("Pedidos");
        JimPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JimPedidosActionPerformed(evt);
            }
        });
        jMenu1.add(JimPedidos);
        jMenu1.add(jSeparator1);

        JimSalir.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_S, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        JimSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Assets/Salir.png"))); // NOI18N
        JimSalir.setText("Salir");
        JimSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JimSalirActionPerformed(evt);
            }
        });
        jMenu1.add(JimSalir);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Pantalla, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Pantalla, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Helper: abre un JInternalFrame y evita duplicados
    private void openInDesktop(JInternalFrame frame, int w, int h) {
        for (JInternalFrame f : Pantalla.getAllFrames()) {
            if (f.getClass().equals(frame.getClass())) {
                try { f.setIcon(false); f.setSelected(true); } catch (java.beans.PropertyVetoException ignored) {}
                f.toFront();
                return;
            }
        }
        frame.setSize(w, h);
        Pantalla.add(frame);

        Dimension desk = Pantalla.getSize();
        Dimension win  = frame.getSize();
        frame.setLocation((desk.width - win.width) / 2, (desk.height - win.height) / 2);

        frame.setVisible(true);
        try { frame.setSelected(true); } catch (java.beans.PropertyVetoException ignored) {}
        Pantalla.revalidate();
        Pantalla.repaint();
    }

    // INVENTARIO: abrir JifProductos con su controlador
    private void JimProductosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JimProductosActionPerformed
        JifProductos vista = new JifProductos();
        new ControladorProductos(new Productos(), vista); // conecta controlador
        openInDesktop(vista, 800, 640);
    }//GEN-LAST:event_JimProductosActionPerformed

    // PEDIDOS: IMPLEMENTADO
    private void JimPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JimPedidosActionPerformed
        try {
            JifPedidos vista = new JifPedidos();
            new ControladorPedidos(new Pedido(), vista); // conecta controlador (crea tabla si lo pusiste ahí)
            openInDesktop(vista, 800, 650);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                this,
                "No se pudo abrir Pedidos:\n" + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_JimPedidosActionPerformed

    private void JimSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JimSalirActionPerformed
        int r = JOptionPane.showConfirmDialog(
            this, "¿Deseas salir?", "Sistema",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (r == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_JimSalirActionPerformed

    // (Opcional) Puedes eliminar este main si solo arrancas desde Gestor.main
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new JfMenu().setVisible(true));
    }

    

    private static int menuMask() {
        // Ctrl en Win/Linux, ⌘ en macOS
        return Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx();
    }

    private void agregarMenuClientes() {
 
        JimClientes = new JMenuItem("Clientes");

        
        JimClientes.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, menuMask()));

        
        java.net.URL u = getClass().getResource("/Assets/Clientes.png");
        if (u != null) {
            JimClientes.setIcon(new javax.swing.ImageIcon(u));
        }

        
        JimClientes.addActionListener(e -> {
            JifClientes vista = new JifClientes();
            openInDesktop(vista, 900, 650); 
            try {
                new ControladorClientes(new Clientes(), vista); 
            } catch (Throwable ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                    this,
                    "Error abriendo Clientes:\n" + ex.getClass().getSimpleName() + ": " + ex.getMessage(),
                    "Clientes",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        
        int idxSalir = Math.max(0, jMenu1.getItemCount() - 1);
        jMenu1.add(JimClientes, idxSalir);
    }

    
    private void cargarIconos() {
        if (getClass().getResource("/Assets/Productos.png") != null) {
            JimProductos.setIcon(new javax.swing.ImageIcon(
                getClass().getResource("/Assets/Productos.png")));
        }
        if (getClass().getResource("/Assets/Pedidos.png") != null) {
            JimPedidos.setIcon(new javax.swing.ImageIcon(
                getClass().getResource("/Assets/Pedidos.png")));
        }
        if (getClass().getResource("/Assets/Salir.png") != null) {
            JimSalir.setIcon(new javax.swing.ImageIcon(
                getClass().getResource("/Assets/Salir.png")));
        }
        if (JimClientes != null && getClass().getResource("/Assets/Clientes.png") != null) {
            JimClientes.setIcon(new javax.swing.ImageIcon(
                getClass().getResource("/Assets/Clientes.png")));
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem JimPedidos;
    private javax.swing.JMenuItem JimProductos;
    private javax.swing.JMenuItem JimSalir;
    private javax.swing.JDesktopPane Pantalla;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JPopupMenu.Separator jSeparator2;
    // End of variables declaration//GEN-END:variables
}
