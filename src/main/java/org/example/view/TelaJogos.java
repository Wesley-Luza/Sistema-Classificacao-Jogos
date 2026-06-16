package org.example.view;

import org.example.dao.JogosDAO;
import org.example.model.Genero;
import org.example.model.Jogos;
import org.example.model.Usuario;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class TelaJogos extends JFrame {

    // Paleta
    private static final Color BG_DARK = new Color(8,   8,  15);
    private static final Color BG_PANEL = new Color(13,  20,  37);
    private static final Color BG_INPUT = new Color(10,  16,  32);
    private static final Color BG_HEADER_ROW = new Color( 8,  14,  26);
    private static final Color BG_ROW_SEL = new Color(13,  32,  64);
    private static final Color ACCENT_CYAN = new Color( 0, 220, 255);
    private static final Color ACCENT_BLUE = new Color(50, 120, 255);
    private static final Color ACCENT_RED = new Color(255,  77, 106);
    private static final Color BORDER_DIM = new Color(26,  42,  69);
    private static final Color TEXT_PRIMARY = new Color(205, 224, 255);
    private static final Color TEXT_MUTED = new Color(74,  96, 128);
    private static final Color TEXT_DIM = new Color(40,  64,  96);
    private static final Font  FONT_MONO = new Font("JetBrains Mono", Font.PLAIN, 12);
    private static final Font  FONT_MONO_SM = new Font("JetBrains Mono", Font.PLAIN, 10);

    // Campos
    private final JTextField campoNome = criarInput();
    private final JComboBox<Genero> campoGenero = new JComboBox<>();
    private final JLabel countLabel = new JLabel("0 REGISTROS");

    private final JButton botaoSalvar = botaoPrimario("+ ADICIONAR JOGO");
    private final JButton botaoEditar = botaoSecundario("SALVAR EDIÇÃO");
    private final JButton botaoExcluir = botaoExcluir("EXCLUIR JOGO");

    private JTable tabela;
    private DefaultTableModel modeloTabela;

    private final JogosDAO jogosDAO = new JogosDAO();

    // Construtor
    public TelaJogos(Usuario usuariologado) {
        setTitle("LUZA GAMES — Gerenciador de Jogos");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout());

        add(cabecalho(), BorderLayout.NORTH);

        if (usuariologado.isAdmin()) {
            estilizarCombo();
            carregarGeneros();
            add(layoutComFormulario(), BorderLayout.CENTER);

            botaoEditar.setEnabled(false);
            botaoExcluir.setEnabled(false);

            botaoSalvar.addActionListener(e -> {
                String nome = campoNome.getText().trim();
                Genero genero_id = (Genero) campoGenero.getSelectedItem();
                if (nome.isEmpty()) return;
                jogosDAO.inserir(new Jogos(nome, genero_id));
                limparCampos();
                atualizarTabela();
            });

            botaoEditar.addActionListener(e -> {
                int linha = tabela.getSelectedRow();
                if (linha != -1) {
                    int id = (int) tabela.getValueAt(linha, 0);
                    String nome = campoNome.getText().trim();
                    Genero genero_id = (Genero) campoGenero.getSelectedItem();
                    jogosDAO.atualizar(new Jogos(id, nome, genero_id));
                    limparCampos();
                    atualizarTabela();
                }
            });

            botaoExcluir.addActionListener(e -> {
                int linha = tabela.getSelectedRow();
                if (linha != -1) {
                    int id = (int) tabela.getValueAt(linha, 0);
                    String nome = (String) tabela.getValueAt(linha, 1);
                    UIManager.put("OptionPane.background", BG_PANEL);
                    UIManager.put("Panel.background", BG_PANEL);
                    UIManager.put("OptionPane.messageForeground", TEXT_PRIMARY);
                    int confirmacao = JOptionPane.showConfirmDialog(
                            this,
                            "Excluir o jogo '" + nome + "'?",
                            "Confirmar exclusão",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                    );
                    if (confirmacao == JOptionPane.YES_OPTION) {
                        jogosDAO.deletar(id);
                        limparCampos();
                        atualizarTabela();
                    }
                }
            });

            tabela.getSelectionModel().addListSelectionListener(e -> {
                if (e.getValueIsAdjusting()) return;
                int linha = tabela.getSelectedRow();
                boolean selecionada = linha != -1;
                botaoEditar.setEnabled(selecionada);
                botaoExcluir.setEnabled(selecionada);
                if (selecionada) {
                    campoNome.setText(tabela.getValueAt(linha, 1).toString());
                    String nomeGenero = tabela.getValueAt(linha, 2).toString();
                    for (int i = 0; i < campoGenero.getItemCount(); i++) {
                        if (campoGenero.getItemAt(i).getNome().equals(nomeGenero)) {
                            campoGenero.setSelectedIndex(i);
                            break;
                        }
                    }
                }
            });

        } else {
            add(layoutSoTabela(), BorderLayout.CENTER);
        }

        atualizarTabela();
        setVisible(true);
    }

    // Cabeçalho
    private JPanel cabecalho() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 12));
        p.setBackground(BG_DARK);
        p.setBorder(new MatteBorder(0, 0, 1, 0, BORDER_DIM));

        JLabel title = new JLabel("LUZA GAMES");
        title.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        title.setForeground(ACCENT_CYAN);

        JLabel sub = new JLabel("  ·  GERENCIADOR DE JOGOS");
        sub.setFont(FONT_MONO_SM);
        sub.setForeground(TEXT_DIM);

        p.add(title);
        p.add(sub);
        return p;
    }

    // Layout admin (formulário + tabela)
    private JPanel layoutComFormulario() {
        JPanel root = new JPanel(new BorderLayout(16, 0));
        root.setBackground(BG_DARK);
        root.setBorder(new EmptyBorder(16, 16, 16, 16));
        root.add(formulario(), BorderLayout.WEST);
        root.add(painelTabela(), BorderLayout.CENTER);
        return root;
    }

    // Layout usuário normal (só tabela)
    private JPanel layoutSoTabela() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG_DARK);
        root.setBorder(new EmptyBorder(16, 16, 16, 16));
        root.add(painelTabela(), BorderLayout.CENTER);
        return root;
    }

    // Formulário lateral
    private JPanel formulario() {
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(BG_PANEL);
        form.setBorder(new CompoundBorder(
                new LineBorder(BORDER_DIM, 1),
                new EmptyBorder(16, 16, 16, 16)
        ));
        form.setPreferredSize(new Dimension(260, 0));

        form.add(rotuloSecao("NOVO REGISTRO"));
        form.add(Box.createVerticalStrut(12));
        form.add(campoGrupo("NOME DO JOGO", campoNome));
        form.add(Box.createVerticalStrut(10));
        form.add(comboGrupo("GÊNERO", campoGenero));
        form.add(Box.createVerticalStrut(14));

        botaoSalvar.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.add(botaoSalvar);

        form.add(Box.createVerticalStrut(16));
        form.add(divisor());
        form.add(Box.createVerticalStrut(16));

        form.add(rotuloSecao("REGISTRO SELECIONADO"));
        form.add(Box.createVerticalStrut(12));

        botaoEditar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botaoExcluir.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.add(botaoEditar);
        form.add(Box.createVerticalStrut(6));
        form.add(botaoExcluir);
        form.add(Box.createVerticalGlue());

        return form;
    }

    // Painel da tabela
    private JPanel painelTabela() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(BG_PANEL);
        painel.setBorder(new LineBorder(BORDER_DIM, 1));

        JPanel cabecalhoTabela = new JPanel(new BorderLayout());
        cabecalhoTabela.setBackground(BG_PANEL);
        cabecalhoTabela.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 1, 0, BORDER_DIM),
                new EmptyBorder(20, 16, 20, 16)
        ));

        JLabel tituloTabela = new JLabel("JOGOS CADASTRADOS");
        tituloTabela.setFont(FONT_MONO_SM);
        tituloTabela.setForeground(ACCENT_BLUE);

        countLabel.setFont(FONT_MONO_SM);
        countLabel.setForeground(TEXT_DIM);
        countLabel.setBorder(new CompoundBorder(
                new LineBorder(BORDER_DIM, 1),
                new EmptyBorder(2, 8, 2, 8)
        ));

        cabecalhoTabela.add(tituloTabela, BorderLayout.WEST);
        cabecalhoTabela.add(countLabel, BorderLayout.EAST);
        painel.add(cabecalhoTabela, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(new Object[]{"ID", "JOGO", "GÊNERO"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        tabela = new JTable(modeloTabela) {
            @Override public Component prepareRenderer(TableCellRenderer r, int row, int col) {
                Component c = super.prepareRenderer(r, row, col);
                if (isRowSelected(row)) {
                    c.setBackground(BG_ROW_SEL);
                    c.setForeground(TEXT_PRIMARY);
                } else {
                    c.setBackground(row % 2 == 0 ? BG_PANEL : BG_HEADER_ROW);
                    c.setForeground(TEXT_MUTED);
                }
                return c;
            }
        };

        tabela.setBackground(BG_PANEL);
        tabela.setForeground(TEXT_MUTED);
        tabela.setFont(FONT_MONO);
        tabela.setRowHeight(36);
        tabela.setShowGrid(false);
        tabela.setIntercellSpacing(new Dimension(0, 0));
        tabela.setSelectionBackground(BG_ROW_SEL);
        tabela.setSelectionForeground(TEXT_PRIMARY);
        tabela.setFillsViewportHeight(true);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JTableHeader header = tabela.getTableHeader();
        header.setBackground(BG_HEADER_ROW);
        header.setForeground(ACCENT_BLUE);
        header.setFont(FONT_MONO_SM);
        header.setBorder(new MatteBorder(0, 0, 1, 0, BORDER_DIM));
        header.setReorderingAllowed(false);
        ((DefaultTableCellRenderer) header.getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.LEFT);

        tabela.getColumnModel().getColumn(0).setPreferredWidth(60);
        tabela.getColumnModel().getColumn(0).setCellRenderer(renderID());

        DefaultTableCellRenderer paddedRenderer = new DefaultTableCellRenderer() {
            { setBorder(new EmptyBorder(0, 16, 0, 16)); }
        };
        tabela.getColumnModel().getColumn(1).setCellRenderer(paddedRenderer);
        tabela.getColumnModel().getColumn(2).setCellRenderer(paddedRenderer);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(null);
        scroll.setBackground(BG_PANEL);
        scroll.getViewport().setBackground(BG_PANEL);

        painel.add(scroll, BorderLayout.CENTER);
        return painel;
    }

    // Renderer ID
    private TableCellRenderer renderID() {
        return new DefaultTableCellRenderer() {
            {
                setHorizontalAlignment(SwingConstants.LEFT);
                setBorder(new EmptyBorder(0, 16, 0, 0));
                setFont(FONT_MONO_SM);
            }
            @Override public Component getTableCellRendererComponent(
                    JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                setText("#" + v);
                setForeground(sel ? TEXT_MUTED : TEXT_DIM);
                setBackground(sel ? BG_ROW_SEL : (r % 2 == 0 ? BG_PANEL : BG_HEADER_ROW));
                return this;
            }
        };
    }

    // Helpers de UI
    private JLabel rotuloSecao(String text) {
        JLabel lbl = new JLabel(text) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(ACCENT_BLUE);
                g2.drawLine(0, getHeight() / 2, 10, getHeight() / 2);
                g2.dispose();
            }
        };
        lbl.setFont(FONT_MONO_SM);
        lbl.setForeground(ACCENT_BLUE);
        lbl.setBorder(new EmptyBorder(0, 16, 0, 0));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JPanel campoGrupo(String labelText, JTextField field) {
        JPanel grupo = new JPanel();
        grupo.setLayout(new BoxLayout(grupo, BoxLayout.Y_AXIS));
        grupo.setBackground(BG_PANEL);
        grupo.setAlignmentX(Component.LEFT_ALIGNMENT);
        grupo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        JLabel lbl = new JLabel(labelText);
        lbl.setFont(FONT_MONO_SM);
        lbl.setForeground(TEXT_MUTED);
        lbl.setBorder(new EmptyBorder(0, 0, 4, 0));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        grupo.add(lbl);
        grupo.add(field);
        return grupo;
    }

    private JPanel comboGrupo(String labelText, JComboBox<Genero> combo) {
        JPanel grupo = new JPanel();
        grupo.setLayout(new BoxLayout(grupo, BoxLayout.Y_AXIS));
        grupo.setBackground(BG_PANEL);
        grupo.setAlignmentX(Component.LEFT_ALIGNMENT);
        grupo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        JLabel lbl = new JLabel(labelText);
        lbl.setFont(FONT_MONO_SM);
        lbl.setForeground(TEXT_MUTED);
        lbl.setBorder(new EmptyBorder(0, 0, 4, 0));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        combo.setAlignmentX(Component.LEFT_ALIGNMENT);
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));

        grupo.add(lbl);
        grupo.add(combo);
        return grupo;
    }

    private JSeparator divisor() {
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER_DIM);
        sep.setBackground(BG_PANEL);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);
        return sep;
    }

    private void estilizarCombo() {
        campoGenero.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton btn = new JButton("▼");
                btn.setBackground(BG_INPUT);
                btn.setForeground(TEXT_MUTED);
                btn.setFont(FONT_MONO_SM);
                btn.setBorder(new EmptyBorder(0, 6, 0, 6));
                btn.setContentAreaFilled(false);
                btn.setFocusPainted(false);
                btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                return btn;
            }

            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                g.setColor(BG_INPUT);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }
        });

        campoGenero.setBackground(BG_INPUT);
        campoGenero.setForeground(TEXT_PRIMARY);
        campoGenero.setFont(FONT_MONO);
        campoGenero.setOpaque(true);
        campoGenero.setBorder(new CompoundBorder(
                new LineBorder(BORDER_DIM, 1),
                new EmptyBorder(4, 8, 4, 8)
        ));
        campoGenero.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBackground(isSelected ? BG_ROW_SEL : BG_INPUT);
                setForeground(isSelected ? TEXT_PRIMARY : TEXT_MUTED);
                setFont(FONT_MONO);
                setOpaque(true);
                setBorder(new EmptyBorder(4, 8, 4, 8));
                return this;
            }
        });
    }

    private JTextField criarInput() {
        JTextField campo = new JTextField();
        campo.setUI(new BasicTextFieldUI());
        campo.setBackground(BG_INPUT);
        campo.setForeground(TEXT_PRIMARY);
        campo.setCaretColor(ACCENT_CYAN);
        campo.setFont(FONT_MONO);
        campo.setOpaque(true);
        campo.setBorder(new CompoundBorder(
                new LineBorder(BORDER_DIM, 1),
                new EmptyBorder(7, 10, 7, 10)
        ));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);

        campo.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                campo.setBorder(new CompoundBorder(
                        new LineBorder(ACCENT_CYAN, 1),
                        new EmptyBorder(7, 10, 7, 10)
                ));
            }
            @Override public void focusLost(FocusEvent e) {
                campo.setBorder(new CompoundBorder(
                        new LineBorder(BORDER_DIM, 1),
                        new EmptyBorder(7, 10, 7, 10)
                ));
            }
        });
        return campo;
    }

    // Fábrica de botões
    private JButton botaoPrimario(String text) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = !isEnabled()          ? new Color(20, 35, 80)
                        : getModel().isPressed()  ? new Color(30, 80, 200)
                        : getModel().isRollover() ? new Color(70, 140, 255)
                        : ACCENT_BLUE;
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                g2.dispose();
                FontMetrics fm = g.getFontMetrics(getFont());
                int tx = (getWidth()  - fm.stringWidth(getText())) / 2;
                int ty = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g.setFont(getFont());
                g.setColor(isEnabled() ? Color.WHITE : new Color(80, 100, 160));
                g.drawString(getText(), tx, ty);
            }
            @Override protected void paintBorder(Graphics g) {}
        };
        btn.setFont(FONT_MONO_SM);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 12, 9, 12));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btn.setPreferredSize(new Dimension(228, 36));
        return btn;
    }

    private JButton botaoSecundario(String text) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (isEnabled() && getModel().isRollover()) {
                    g2.setColor(new Color(13, 32, 64));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                }
                g2.setColor(isEnabled() ? new Color(26, 58, 106) : new Color(20, 35, 60));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 6, 6);
                g2.dispose();
                FontMetrics fm = g.getFontMetrics(getFont());
                int tx = (getWidth()  - fm.stringWidth(getText())) / 2;
                int ty = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g.setFont(getFont());
                g.setColor(isEnabled() ? ACCENT_CYAN : new Color(30, 60, 80));
                g.drawString(getText(), tx, ty);
            }
            @Override protected void paintBorder(Graphics g) {}
        };
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(FONT_MONO_SM);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 12, 9, 12));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btn.setPreferredSize(new Dimension(228, 36));
        return btn;
    }

    private JButton botaoExcluir(String text) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (isEnabled() && getModel().isRollover()) {
                    g2.setColor(new Color(26, 8, 16));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                }
                g2.setColor(isEnabled() ? new Color(58, 21, 32) : new Color(30, 15, 20));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 6, 6);
                g2.dispose();
                FontMetrics fm = g.getFontMetrics(getFont());
                int tx = (getWidth()  - fm.stringWidth(getText())) / 2;
                int ty = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g.setFont(getFont());
                g.setColor(isEnabled() ? ACCENT_RED : new Color(80, 30, 40));
                g.drawString(getText(), tx, ty);
            }
            @Override protected void paintBorder(Graphics g) {}
        };
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(FONT_MONO_SM);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 12, 9, 12));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btn.setPreferredSize(new Dimension(228, 36));
        return btn;
    }

    // Lógica
    private void atualizarTabela() {
        List<Jogos> jogos = jogosDAO.listar();
        modeloTabela.setRowCount(0);
        for (Jogos c : jogos) {
            modeloTabela.addRow(new Object[]{c.getId(), c.getNome(), c.getGenero().getNome()});
        }
        int n = jogos.size();
        countLabel.setText(n + (n == 1 ? " REGISTRO" : " REGISTROS"));
    }

    private void limparCampos() {
        campoNome.setText("");
        if (campoGenero.getItemCount() > 0) campoGenero.setSelectedIndex(0);
        tabela.clearSelection();
        botaoEditar.setEnabled(false);
        botaoExcluir.setEnabled(false);
    }

    private void carregarGeneros() {
        campoGenero.removeAllItems();
        for (Genero g : jogosDAO.listarGeneros()) {
            campoGenero.addItem(g);
        }
    }
}