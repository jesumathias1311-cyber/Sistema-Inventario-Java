package inventario;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Ventana de inicio de sesión del sistema de inventario.
 *
 * <p>SRP: solo valida las credenciales. Qué ocurre después del ingreso lo
 * decide quien la crea.</p>
 * <p>IoC: la acción posterior al ingreso llega por el constructor, así que el
 * Login no crea ni conoce la ventana Principal.</p>
 */
public class Login extends JFrame {

    // Credenciales fijas: el sistema aún no tiene una tabla de usuarios.
    private static final String USUARIO = "admin";
    private static final String CLAVE = "admin123";

    private final Runnable alIngresar;
    private final JTextField txtUsuario = new JTextField(15);
    private final JPasswordField txtClave = new JPasswordField(15);

    public Login(Runnable alIngresar) {
        this.alIngresar = alIngresar;
        initComponents();
    }

    private void initComponents() {
        setTitle("Iniciar sesión");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JLabel lblTitulo = new JLabel("Sistema de Gestión de Inventario");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JLabel lblSubtitulo = new JLabel("Ingrese sus credenciales");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblSubtitulo.setForeground(new Color(153, 153, 153));

        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setBackground(new Color(51, 88, 239));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.addActionListener(e -> ingresar());
        // Permite ingresar pulsando Enter desde cualquier campo.
        getRootPane().setDefaultButton(btnIngresar);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        panel.add(lblTitulo, c);
        c.gridy = 1;
        panel.add(lblSubtitulo, c);

        c.gridwidth = 1;
        c.gridx = 0; c.gridy = 2;
        panel.add(new JLabel("Usuario:"), c);
        c.gridx = 1;
        panel.add(txtUsuario, c);

        c.gridx = 0; c.gridy = 3;
        panel.add(new JLabel("Contraseña:"), c);
        c.gridx = 1;
        panel.add(txtClave, c);

        c.gridx = 0; c.gridy = 4; c.gridwidth = 2;
        c.insets = new Insets(16, 6, 6, 6);
        panel.add(btnIngresar, c);

        setContentPane(panel);
        pack();
        setLocationRelativeTo(null); // centrada en pantalla
    }

    private void ingresar() {
        String usuario = txtUsuario.getText().trim();
        char[] clave = txtClave.getPassword();
        try {
            if (usuario.isEmpty() || clave.length == 0) {
                mostrarAdvertencia("Ingrese usuario y contraseña");
                return;
            }
            if (USUARIO.equals(usuario) && Arrays.equals(CLAVE.toCharArray(), clave)) {
                dispose();
                alIngresar.run();
            } else {
                mostrarAdvertencia("Usuario o contraseña incorrectos");
                txtClave.setText("");
                txtClave.requestFocusInWindow();
            }
        } finally {
            // Clean Code / seguridad: no dejar la contraseña en memoria.
            Arrays.fill(clave, '\0');
        }
    }

    private void mostrarAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }
}