package org.example.view;

import org.example.model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TelaInicial extends JFrame {

    // Paleta
    private static final Color BG_DARK = new Color(8, 10, 18);
    private static final Color ACCENT_CYAN = new Color(0, 220, 255);
    private static final Color TEXT_PRIMARY = new Color(220, 235, 255);
    private static final Color FIELD_BG = new Color(20, 28, 50);
    private static final Color FIELD_BORDER = new Color(40, 60, 100);
    private static final Color LOCKED_BG = new Color(30, 15, 15);
    private static final Color LOCKED_BORDER = new Color(80, 30, 30);
    private static final Color LOCKED_FG = new Color(120, 60, 60);

    private final Usuario usuariologado;

    public TelaInicial(Usuario usuariologado) {
        this.usuariologado = usuariologado;

        setTitle("LUZA GAMES - Início");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(BG_DARK);

        JLabel titulo = new JLabel("LUZA GAMES", SwingConstants.CENTER);
        titulo.setFont(new Font("Monospaced", Font.BOLD, 26));
        titulo.setForeground(TEXT_PRIMARY);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("Tudo pronto? Então vamos lá!", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Monospaced", Font.PLAIN, 14));
        subtitulo.setForeground(ACCENT_CYAN);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitulo.setBorder(BorderFactory.createEmptyBorder(2, 0, 0, 0));

        JPanel painelTitulos = new JPanel();
        painelTitulos.setLayout(new BoxLayout(painelTitulos, BoxLayout.Y_AXIS));
        painelTitulos.setBackground(BG_DARK);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelTitulos.add(titulo);
        painelTitulos.add(subtitulo);

        JPanel painelTopo = new JPanel();
        painelTopo.setBackground(BG_DARK);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        painelTopo.add(painelTitulos, BorderLayout.CENTER);

        painelPrincipal.add(painelTopo, BorderLayout.NORTH);

        // Grid com 3 botões
        JPanel painelOpcoes = new JPanel(new GridLayout(1, 3, 30, 30));
        painelOpcoes.setBorder(BorderFactory.createEmptyBorder(80, 80, 80, 80));
        painelOpcoes.setBackground(BG_DARK);

        boolean isAdmin = usuariologado.isAdmin();

        // Botão Jogos
        JButton btnJogos = criarBotao("🎮 GERENCIAR JOGOS");
        btnJogos.addActionListener(e -> {
            new TelaJogos(usuariologado);
            dispose();
        });

        // Botão Gêneros
        JButton btnGeneros = criarBotaoRestrito("🗂 GERENCIAR GÊNEROS", isAdmin);
        if (isAdmin) {
            btnGeneros.addActionListener(e -> {
                new TelaGenero(usuariologado);
                dispose();
            });
        } else {
            btnGeneros.addActionListener(e -> JOptionPane.showMessageDialog(
                    this,
                    "Acesso restrito!\nApenas administradores podem gerenciar gêneros.",
                    "🔒 Acesso Negado",
                    JOptionPane.WARNING_MESSAGE
            ));
        }

        // Botão Usuários
        JButton btnUsuarios = criarBotaoUsuarios(isAdmin);
        if (isAdmin) {
            btnUsuarios.addActionListener(e -> {
                new TelaUsuarios();
                dispose();
            });
        } else {
            btnUsuarios.addActionListener(e -> JOptionPane.showMessageDialog(
                    this,
                    "Acesso restrito!\nApenas administradores podem gerenciar usuários.",
                    "🔒 Acesso Negado",
                    JOptionPane.WARNING_MESSAGE
            ));
        }

        painelOpcoes.add(btnJogos);
        painelOpcoes.add(btnGeneros);
        painelOpcoes.add(btnUsuarios);

        painelPrincipal.add(painelOpcoes, BorderLayout.CENTER);
        add(painelPrincipal);
        setVisible(true);
    }

    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Monospaced", Font.BOLD, 18));
        botao.setBackground(FIELD_BG);
        botao.setForeground(Color.CYAN);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setBorder(BorderFactory.createLineBorder(FIELD_BORDER, 2, true));
        botao.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                botao.setBorder(BorderFactory.createLineBorder(ACCENT_CYAN, 2, true));
            }
            @Override public void mouseExited(MouseEvent e) {
                botao.setBorder(BorderFactory.createLineBorder(FIELD_BORDER, 2, true));
            }
        });
        return botao;
    }

    private JButton criarBotaoRestrito(String texto, boolean isAdmin) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Monospaced", Font.BOLD, 18));
        botao.setFocusPainted(false);

        if (isAdmin) {
            botao.setBackground(FIELD_BG);
            botao.setForeground(Color.CYAN);
            botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
            botao.setBorder(BorderFactory.createLineBorder(FIELD_BORDER, 2, true));
            botao.addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) {
                    botao.setBorder(BorderFactory.createLineBorder(ACCENT_CYAN, 2, true));
                }
                @Override public void mouseExited(MouseEvent e) {
                    botao.setBorder(BorderFactory.createLineBorder(FIELD_BORDER, 2, true));
                }
            });
        } else {
            botao.setBackground(LOCKED_BG);
            botao.setForeground(LOCKED_FG);
            botao.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            botao.setBorder(BorderFactory.createLineBorder(LOCKED_BORDER, 2, true));
            botao.setToolTipText("🔒 Acesso restrito — apenas administradores");
        }
        return botao;
    }

    private JButton criarBotaoUsuarios(boolean isAdmin) {
        String texto = isAdmin ? "👤 GERENCIAR USUÁRIOS" : "🔒 GERENCIAR USUÁRIOS";
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Monospaced", Font.BOLD, 18));
        botao.setFocusPainted(false);

        if (isAdmin) {
            botao.setBackground(FIELD_BG);
            botao.setForeground(Color.CYAN);
            botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
            botao.setBorder(BorderFactory.createLineBorder(FIELD_BORDER, 2, true));
            botao.setToolTipText("Gerenciar usuários do sistema");
            botao.addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) {
                    botao.setBorder(BorderFactory.createLineBorder(ACCENT_CYAN, 2, true));
                }
                @Override public void mouseExited(MouseEvent e) {
                    botao.setBorder(BorderFactory.createLineBorder(FIELD_BORDER, 2, true));
                }
            });
        } else {
            botao.setBackground(LOCKED_BG);
            botao.setForeground(LOCKED_FG);
            botao.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            botao.setBorder(BorderFactory.createLineBorder(LOCKED_BORDER, 2, true));
            botao.setToolTipText("🔒 Acesso restrito — apenas administradores");
            botao.addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) {
                    botao.setBorder(BorderFactory.createLineBorder(new Color(140, 40, 40), 2, true));
                }
                @Override public void mouseExited(MouseEvent e) {
                    botao.setBorder(BorderFactory.createLineBorder(LOCKED_BORDER, 2, true));
                }
            });
        }
        return botao;
    }
}