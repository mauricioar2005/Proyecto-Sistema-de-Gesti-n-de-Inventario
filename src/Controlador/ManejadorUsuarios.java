/*
 * Controlador de la vista de Login (JdlgUsuarios)
 */
package Controlador;

import Modelo.UsuarioDAO;
import Vista.JdlgUsuarios;
import Vista.JfMenu;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ManejadorUsuarios implements ActionListener {

    private final JdlgUsuarios vista;
    private final UsuarioDAO dao;

    public ManejadorUsuarios(JdlgUsuarios vista, UsuarioDAO dao) {
        this.vista = vista;
        this.dao = dao;

        // Listeners
        this.vista.BtnEntrar.addActionListener(this);
        this.vista.TxtContra.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == vista.BtnEntrar || src == vista.TxtContra) {
            intentarLogin();
        }
    }

    private void intentarLogin() {
        String u = vista.TxtUsuario.getText().trim();
        String p = vista.TxtContra.getText().trim();

        if (u.isEmpty() || p.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Completa usuario y contraseña");
            return;
        }

        boolean ok = dao.validar(u, p); 

        if (ok) {
            vista.setVisible(false);
            vista.dispose();
            new JfMenu(u).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(vista, "Usuario o contraseña inválidos");
            vista.TxtContra.setText("");
            vista.TxtUsuario.requestFocus();
        }
    }
}
