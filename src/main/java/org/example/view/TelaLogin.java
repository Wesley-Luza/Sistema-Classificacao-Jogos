package org.example.view;

import org.example.dao.UsuarioDAO;
import org.example.model.Usuario;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class TelaLogin extends JFrame {

    // Paleta
    private static final Color BG_DARK = new Color(8, 10, 18);
    private static final Color PANEL_BG = new Color(15, 20, 35, 210);
    private static final Color ACCENT_CYAN = new Color(0, 220, 255);
    private static final Color ACCENT_BLUE = new Color(50, 120, 255);
    private static final Color TEXT_PRIMARY = new Color(220, 235, 255);
    private static final Color TEXT_DIM = new Color(100, 130, 170);
    private static final Color FIELD_BG = new Color(20, 28, 50);
    private static final Color FIELD_BORDER = new Color(40, 60, 100);

    // Campos
    private final JTextField campoUsuario = new JTextField(20);
    private final JPasswordField campoSenha = new JPasswordField(20);
    private final JButton botaoEntrar = botaoPrimario("ENTRAR");
    private final JButton botaoNovoUsuario = botaoSecundario("Criar novo usuário");

    public static Usuario usuarioLogado;

    // Construtor
    public TelaLogin() {
        setTitle("LUZA GAMES - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(false);

        // Painel de fundo
        BackgroundPainel background = new BackgroundPainel();
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        // Cartão central
        JPanel cartao = cartaoCentro();
        background.add(cartao, new GridBagConstraints());

        wireActions();
        setVisible(true);
    }

    // Cartão central
    private JPanel cartaoCentro() {
        JPanel cartao = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Fundo fosco com transparência
                g2.setColor(PANEL_BG);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 24, 24));

                // Borda brilhante superior
                GradientPaint gp = new GradientPaint(
                        0, 0, ACCENT_CYAN,
                        getWidth(), 0, ACCENT_BLUE);
                g2.setPaint(gp);
                g2.setStroke(new BasicStroke(1.5f));
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 24, 24));

                g2.dispose();
            }
        };
        cartao.setOpaque(false);
        cartao.setPreferredSize(new Dimension(420, 520));
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setBorder(BorderFactory.createEmptyBorder(48, 44, 44, 44));

        // Logo / Título
        JLabel titulo = new JLabel("LUZA GAMES", SwingConstants.CENTER);
        titulo.setFont(new Font("Monospaced", Font.BOLD, 26));
        titulo.setForeground(TEXT_PRIMARY);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("Bem-vindo ao gerenciador de jogos!", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Monospaced", Font.PLAIN, 14));
        subtitulo.setForeground(ACCENT_CYAN);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitulo.setBorder(BorderFactory.createEmptyBorder(2, 0, 0, 0));

        // Separador
        JSeparator sep = new JSeparator();
        sep.setForeground(FIELD_BORDER);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));

        // Campos
        JLabel lblUser = campoRotulo("USUÁRIO");
        estiloCampo(campoUsuario);

        JLabel lblSenha = campoRotulo("SENHA");
        estiloCampo(campoSenha);

        // Botões
        botaoEntrar.setAlignmentX(Component.CENTER_ALIGNMENT);
        botaoEntrar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));

        botaoNovoUsuario.setAlignmentX(Component.CENTER_ALIGNMENT);
        botaoNovoUsuario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

        // Montagem
        cartao.add(Box.createVerticalStrut(8));
        cartao.add(titulo);
        cartao.add(subtitulo);
        cartao.add(Box.createVerticalStrut(28));
        cartao.add(sep);
        cartao.add(Box.createVerticalStrut(28));
        cartao.add(lblUser);
        cartao.add(Box.createVerticalStrut(6));
        cartao.add(campoUsuario);
        cartao.add(Box.createVerticalStrut(18));
        cartao.add(lblSenha);
        cartao.add(Box.createVerticalStrut(6));
        cartao.add(campoSenha);
        cartao.add(Box.createVerticalStrut(32));
        cartao.add(botaoEntrar);
        cartao.add(Box.createVerticalStrut(12));
        cartao.add(botaoNovoUsuario);
        cartao.add(Box.createVerticalGlue());

        return cartao;
    }

    // Helpers de estilo
    private JLabel campoRotulo(String text) {
        JLabel lbl = new JLabel(text, SwingConstants.LEFT);
        lbl.setFont(new Font("Monospaced", Font.BOLD, 10));
        lbl.setForeground(TEXT_DIM);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private void estiloCampo(JTextField field) {
        field.setBackground(FIELD_BG);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(ACCENT_CYAN);
        field.setFont(new Font("Monospaced", Font.PLAIN, 14));
        field.setBorder(new BordaCyan());
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Efeito hover/focus
        field.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) { field.repaint(); }
            @Override public void focusLost(FocusEvent e)   { field.repaint(); }
        });
    }

    private JButton botaoPrimario(String text) {
        JButton btn = new JButton(text) {
            private float alpha = 0f;
            private final Timer timer = new Timer(16, null);
            {
                setOpaque(false);
                setContentAreaFilled(false);
                setBorderPainted(false);
                setFocusPainted(false);
                setFont(new Font("Monospaced", Font.BOLD, 13));
                setForeground(Color.BLACK);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

                addMouseListener(new MouseAdapter() {
                    @Override public void mouseEntered(MouseEvent e) { animacaop1(1f); }
                    @Override public void mouseExited(MouseEvent e)  { animacaop1(0f); }
                });
            }
            private void animacaop1(float target) {
                timer.stop();
                timer.addActionListener(null);
                timer.addActionListener(ev -> {
                    alpha += (target - alpha) * 0.15f;
                    if (Math.abs(alpha - target) < 0.01f) { alpha = target; timer.stop(); }
                    repaint();
                });
                timer.start();
            }
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Base gradient
                GradientPaint base = new GradientPaint(0, 0, ACCENT_CYAN, getWidth(), 0, ACCENT_BLUE);
                g2.setPaint(base);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

                // Hover overlay
                if (alpha > 0.01f) {
                    g2.setColor(new Color(255, 255, 255, (int)(alpha * 40)));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                }

                g2.dispose();
                super.paintComponent(g);
            }
        };
        return btn;
    }

    private JButton botaoSecundario(String text) {
        JButton btn = new JButton(text) {
            {
                setOpaque(false);
                setContentAreaFilled(false);
                setBorderPainted(false);
                setFocusPainted(false);
                setFont(new Font("Monospaced", Font.PLAIN, 11));
                setForeground(TEXT_DIM);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                addMouseListener(new MouseAdapter() {
                    @Override public void mouseEntered(MouseEvent e) { setForeground(ACCENT_CYAN); repaint(); }
                    @Override public void mouseExited(MouseEvent e)  { setForeground(TEXT_DIM); repaint(); }
                });
            }
        };
        return btn;
    }

    // Lógica de botões
    private void wireActions() {
        botaoEntrar.addActionListener(e -> {
            String usuario = campoUsuario.getText();
            String senha   = new String(campoSenha.getPassword());
            UsuarioDAO dao = new UsuarioDAO();
            Usuario autenticado = dao.autenticar(usuario, senha);
            if (autenticado != null) {
                usuarioLogado = autenticado;
                mostraMensagem("Bem-vindo " + usuario + ". Bom te ver!", "Usuário Autenticado", false);
                dispose();
                new TelaInicial(autenticado);
            } else {
                mostraMensagem("Credenciais inválidas. Tente novamente.", "Acesso Negado", true);
            }
        });

        botaoNovoUsuario.addActionListener(e -> abrirTelaNovoUsuario());

        // Enter nos campos dispara login
        ActionListener loginAction = e -> botaoEntrar.doClick();
        campoUsuario.addActionListener(loginAction);
        campoSenha.addActionListener(loginAction);
    }

    private void mostraMensagem(String msg, String title, boolean error) {
        UIManager.put("OptionPane.background",         PANEL_BG);
        UIManager.put("Panel.background",              PANEL_BG);
        UIManager.put("OptionPane.messageForeground",  error ? new Color(255, 80, 80) : ACCENT_CYAN);
        UIManager.put("OptionPane.messageFont",        new Font("Monospaced", Font.BOLD, 13));
        JOptionPane.showMessageDialog(this, msg, title,
                error ? JOptionPane.ERROR_MESSAGE : JOptionPane.INFORMATION_MESSAGE);
    }

    // Dialog novo usuário
    private void abrirTelaNovoUsuario() {
        JDialog dialog = new JDialog(this, "LUZA GAMES - Novo Usuário", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setUndecorated(false);

        JPanel painel = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                g.setColor(BG_DARK);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 34, 30, 34));

        JLabel titulo = new JLabel("REGISTRAR USUÁRIO");
        titulo.setFont(new Font("Monospaced", Font.BOLD, 14));
        titulo.setForeground(ACCENT_CYAN);
        titulo.setAlignmentX(CENTER_ALIGNMENT);

        JTextField campoNovoUsername   = new JTextField(15);
        JPasswordField campoNovaSenha  = new JPasswordField(15);
        JCheckBox checkAdmin           = new JCheckBox("  Definir como Administrador");
        estiloCampo(campoNovoUsername);
        estiloCampo(campoNovaSenha);
        checkAdmin.setOpaque(false);
        checkAdmin.setForeground(TEXT_DIM);
        checkAdmin.setFont(new Font("Monospaced", Font.PLAIN, 11));
        checkAdmin.setAlignmentX(LEFT_ALIGNMENT);

        JButton btnSalvar = botaoPrimario("REGISTRAR");
        btnSalvar.setAlignmentX(CENTER_ALIGNMENT);
        btnSalvar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        btnSalvar.addActionListener(ev -> {
            String username = campoNovoUsername.getText();
            String senha    = new String(campoNovaSenha.getPassword());
            boolean admin   = checkAdmin.isSelected();
            if (!username.isEmpty() && !senha.isEmpty()) {
                new UsuarioDAO().inserir(new Usuario(username, senha, admin));
                mostraMensagem("✓ Usuário registrado.", "SUCESSO", false);
                dialog.dispose();
            } else {
                mostraMensagem("Preencha todos os campos.", "ERRO", true);
            }
        });

        painel.add(titulo);
        painel.add(Box.createVerticalStrut(24));
        painel.add(campoRotulo("USERNAME"));
        painel.add(Box.createVerticalStrut(6));
        painel.add(campoNovoUsername);
        painel.add(Box.createVerticalStrut(16));
        painel.add(campoRotulo("SENHA"));
        painel.add(Box.createVerticalStrut(6));
        painel.add(campoNovaSenha);
        painel.add(Box.createVerticalStrut(14));
        painel.add(checkAdmin);
        painel.add(Box.createVerticalStrut(24));
        painel.add(btnSalvar);

        dialog.setContentPane(painel);
        dialog.setVisible(true);
    }

    // Painel de fundo
    static class BackgroundPainel extends JPanel {
        private float offset = 0;

        BackgroundPainel() {
            setBackground(BG_DARK);
        }
    }

    // Borda customizada com cor cyan nos campos focados
    public static class BordaCyan extends AbstractBorder {
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            boolean focused = c.hasFocus();
            if (focused) {
                g2.setColor(ACCENT_CYAN);
                g2.setStroke(new BasicStroke(1.8f));
            } else {
                g2.setColor(FIELD_BORDER);
                g2.setStroke(new BasicStroke(1f));
            }
            g2.drawRoundRect(x, y, w - 1, h - 1, 8, 8);
            if (focused) {
                // Glow sutil
                g2.setColor(new Color(0, 220, 255, 30));
                g2.setStroke(new BasicStroke(4f));
                g2.drawRoundRect(x, y, w - 1, h - 1, 8, 8);
            }
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(10, 12, 10, 12);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TelaLogin::new);
    }
}