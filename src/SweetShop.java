import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Component;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JDialog;

public class SweetShop {
    JScrollPane scrollPane;
    JTable table;

    String connectionUrl = "jdbc:sqlserver://localhost:1433;"
            + "DatabaseName=sweetshop;encrypt=true;"
            + "trustServerCertificate=true;";

    String password;

    public JMenuBar createMenuBar() {
        JMenuBar menuBar;
        JMenu menu;
        JMenuItem menuItem;

        // Създаване на меню бар
        menuBar = new JMenuBar();

        // Създаване на първото меню
        menu = new JMenu("File");
        menu.setMnemonic(KeyEvent.VK_F);

        menuItem = new JMenuItem("Exit", KeyEvent.VK_X);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        menu.add(menuItem);
        menuBar.add(menu);

        // Създаване на второто меню
        menu = new JMenu("Data");
        menu.setMnemonic(KeyEvent.VK_D);

        menuItem = new JMenuItem("Create new", KeyEvent.VK_N);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createNew();
            }
        });
        menu.add(menuItem);

        menuItem = new JMenuItem("Delete row", KeyEvent.VK_D);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteRow();
            }
        });
        menu.add(menuItem);

        menuItem = new JMenuItem("Edit row", KeyEvent.VK_E);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editRow();
            }
        });
        menu.add(menuItem);

        menuItem = new JMenuItem("Refresh table", KeyEvent.VK_R);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshTable();
            }
        });
        menu.add(menuItem);
        menuBar.add(menu);

        return menuBar;
    }

    public Container createContentPane() {

        // Цветова тема
        Color cream = new Color(255, 245, 235);
        Color pink = new Color(244, 214, 223);
        Color brown = new Color(98, 67, 56);
        Color lightPink = new Color(252, 238, 242);
        Color rose = new Color(201, 128, 150);

        // Основен панел
        JPanel contentPane = new JPanel(new BorderLayout(0, 15));
        contentPane.setBackground(cream);
        contentPane.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 20, 20));

        // Заглавна част
        JPanel header = new JPanel(new BorderLayout(0, 5));
        header.setBackground(pink);
        header.setBorder(
                BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel title = new JLabel("Sweet Shop");
        title.setFont(new Font("Serif", Font.BOLD, 32));
        title.setForeground(brown);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitle = new JLabel(
                "Dessert & Inventory Management");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(brown);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        header.add(title, BorderLayout.CENTER);
        header.add(subtitle, BorderLayout.SOUTH);

        contentPane.add(header, BorderLayout.NORTH);

        // Създаване на таблицата
        table = new JTable(selectData());

        table.setPreferredScrollableViewportSize(
                new Dimension(700, 256));

        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);

        // Оформление на таблицата
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setForeground(brown);
        table.setBackground(Color.WHITE);
        table.setRowHeight(32);

        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));

        table.setSelectionBackground(rose);
        table.setSelectionForeground(Color.WHITE);

        // Редуващи се цветове на редовете
        table.setDefaultRenderer(Object.class,
                new DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable table, Object value,
                            boolean isSelected, boolean hasFocus,
                            int row, int column) {

                        Component c = super.getTableCellRendererComponent(
                                table, value, isSelected,
                                hasFocus, row, column);

                        if (isSelected) {
                            c.setBackground(rose);
                            c.setForeground(Color.WHITE);
                        } else {
                            c.setBackground(
                                    row % 2 == 0 ? Color.WHITE : lightPink);
                            c.setForeground(brown);
                        }

                        setBorder(BorderFactory.createEmptyBorder(
                                0, 10, 0, 10));

                        return c;
                    }
                });

        // Оформление на заглавията на колоните
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();

        headerRenderer.setBackground(brown);
        headerRenderer.setForeground(Color.WHITE);
        headerRenderer.setFont(
                new Font("SansSerif", Font.BOLD, 13));

        headerRenderer.setHorizontalAlignment(SwingConstants.LEFT);
        headerRenderer.setBorder(
                BorderFactory.createEmptyBorder(0, 10, 0, 10));

        table.getTableHeader().setDefaultRenderer(headerRenderer);
        table.getTableHeader().setPreferredSize(
                new Dimension(0, 36));

        // Панел за превъртане
        scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(pink));

        scrollPane.getViewport().setBackground(Color.WHITE);

        // Панел за таблицата
        JPanel tablePanel = new JPanel(new BorderLayout(0, 10));
        tablePanel.setBackground(cream);

        JLabel collection = new JLabel("Dessert collection");
        collection.setFont(new Font("Serif", Font.BOLD, 20));
        collection.setForeground(brown);

        tablePanel.add(collection, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        contentPane.add(tablePanel, BorderLayout.CENTER);

        return contentPane;
    }

    private TableModel selectData() {

        // Имена на колоните
        Vector<String> columnNames = new Vector<>();
        columnNames.add("ID");
        columnNames.add("Name");
        columnNames.add("Category");
        columnNames.add("Price");
        columnNames.add("Qty");

        // Колекция за данните на редовете
        Vector<Vector<String>> data = new Vector<>();

        try (
                Connection conn = DriverManager.getConnection(
                        connectionUrl, "sa", password);

                Statement stmt = conn.createStatement();) {

            // SQL заявка за извличане на данните
            String strSelect = "SELECT * FROM desserts ORDER BY id";

            ResultSet rset = stmt.executeQuery(strSelect);

            // Обработване на всеки ред от таблицата
            while (rset.next()) {

                int id = rset.getInt("id");
                String name = rset.getString("name");
                String category = rset.getString("category");
                double price = rset.getDouble("price");
                int qty = rset.getInt("qty");

                // Създаване на текущия ред
                Vector<String> currentRow = new Vector<>();

                currentRow.add(id + "");
                currentRow.add(name);
                currentRow.add(category);
                currentRow.add(price + "");
                currentRow.add(qty + "");

                data.add(currentRow);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    scrollPane, ex.toString());
        }

        // Създаване на модел на таблицата
        return new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private void refreshTable() {
        table.setModel(selectData());
    }

    private void createNew() {
        showDessertForm(-1);
    }

    private boolean insertData(int id, String name,
            String category, float price, int qty) {

        try (
                Connection conn = DriverManager.getConnection(
                        connectionUrl, "sa", password);) {

            // SQL заявка за добавяне на запис
            String sqlInsert = "INSERT INTO desserts (id, [name], category, price, qty)"
                    + " VALUES (?, ?, ?, ?, ?)";

            PreparedStatement pstmt = conn.prepareStatement(sqlInsert);

            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, category);
            pstmt.setFloat(4, price);
            pstmt.setInt(5, qty);

            pstmt.execute();
            pstmt.close();

            return true;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    scrollPane, ex.toString());
        }

        return false;
    }

    private void deleteRow() {

        // Вземане на избрания ред
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                    scrollPane, "Please select a row.");
            return;
        }

        row = table.convertRowIndexToModel(row);

        int id = Integer.parseInt(
                table.getModel().getValueAt(row, 0).toString());

        try (
                Connection conn = DriverManager.getConnection(
                        connectionUrl, "sa", password);) {

            // SQL заявка за изтриване
            String sqlDelete = "DELETE FROM desserts WHERE id = ?";

            PreparedStatement pstmt = conn.prepareStatement(sqlDelete);

            pstmt.setInt(1, id);

            pstmt.execute();
            pstmt.close();

            refreshTable();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    scrollPane, ex.toString());
        }
    }

    private void editRow() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                    scrollPane, "Please select a row.");
            return;
        }

        row = table.convertRowIndexToModel(row);

        showDessertForm(row);
    }

    private boolean updateData(int id, String name,
            String category, double price, int qty) {

        try (
                Connection conn = DriverManager.getConnection(
                        connectionUrl, "sa", password);) {

            String sqlUpdate = "UPDATE desserts SET [name] = ?, "
                    + "category = ?, price = ?, qty = ? "
                    + "WHERE id = ?";

            PreparedStatement pstmt = conn.prepareStatement(sqlUpdate);

            pstmt.setString(1, name);
            pstmt.setString(2, category);
            pstmt.setDouble(3, price);
            pstmt.setInt(4, qty);
            pstmt.setInt(5, id);

            int affectedRows = pstmt.executeUpdate();
            pstmt.close();

            return affectedRows > 0;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    scrollPane, ex.toString());
        }

        return false;
    }

    private void showDessertForm(int row) {

        boolean editing = row != -1;

        // Цветова тема
        Color cream = new Color(255, 245, 235);
        Color pink = new Color(244, 214, 223);
        Color brown = new Color(98, 67, 56);
        Color rose = new Color(201, 128, 150);

        // Създаване на прозореца
        JDialog frame = new JDialog(
                JOptionPane.getFrameForComponent(scrollPane),
                editing ? "Edit dessert" : "Create new",
                true);

        frame.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel contentPane = new JPanel(new BorderLayout(0, 20));
        contentPane.setBackground(cream);
        contentPane.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Заглавна част
        JPanel header = new JPanel(new BorderLayout(0, 5));
        header.setBackground(pink);
        header.setBorder(
                BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel title = new JLabel(
                editing ? "Edit Dessert" : "New Dessert");

        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setForeground(brown);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitle = new JLabel(
                editing ? "Update product details"
                        : "Enter product details");

        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(brown);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        header.add(title, BorderLayout.CENTER);
        header.add(subtitle, BorderLayout.SOUTH);

        contentPane.add(header, BorderLayout.NORTH);

        // Полета за въвеждане
        JPanel form = new JPanel(new GridLayout(5, 2, 15, 12));
        form.setBackground(cream);

        JTextField tfId = new JTextField(15);
        JTextField tfName = new JTextField(15);
        JTextField tfCategory = new JTextField(15);
        JTextField tfPrice = new JTextField(15);
        JTextField tfQty = new JTextField(15);

        String[] labels = {
                "ID", "Name", "Category", "Price", "Qty"
        };

        JTextField[] fields = {
                tfId, tfName, tfCategory, tfPrice, tfQty
        };

        // Зареждане на текущите данни при редактиране
        if (editing) {

            TableModel model = table.getModel();

            for (int i = 0; i < fields.length; i++) {
                fields[i].setText(
                        java.util.Objects.toString(
                                model.getValueAt(row, i), ""));
            }

            tfId.setEditable(false);
        }

        // Оформление на полетата
        for (int i = 0; i < labels.length; i++) {

            JLabel label = new JLabel(labels[i]);
            label.setForeground(brown);
            label.setFont(new Font("SansSerif", Font.BOLD, 14));

            fields[i].setFont(
                    new Font("SansSerif", Font.PLAIN, 14));

            fields[i].setForeground(brown);
            fields[i].setBackground(Color.WHITE);

            fields[i].setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(pink),
                            BorderFactory.createEmptyBorder(
                                    8, 10, 8, 10)));

            form.add(label);
            form.add(fields[i]);
        }

        if (editing) {
            tfId.setBackground(pink);
        }

        contentPane.add(form, BorderLayout.CENTER);

        // Бутон за записване
        JButton button = new JButton(
                editing ? "Save" : "Insert");

        button.setUI(
                new javax.swing.plaf.basic.BasicButtonUI());

        button.setBackground(rose);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(100, 40));

        button.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    int id = Integer.parseInt(tfId.getText().trim());
                    String name = tfName.getText().trim();
                    String category = tfCategory.getText().trim();
                    double price = Double.parseDouble(
                            tfPrice.getText().trim());
                    int qty = Integer.parseInt(tfQty.getText().trim());

                    if (name.isEmpty() || category.isEmpty()
                            || name.length() > 50
                            || category.length() > 50
                            || !Double.isFinite(price)
                            || price < 0 || qty < 0
                            || id <= 0
                            || (!editing && !Float.isFinite((float) price))) {

                        JOptionPane.showMessageDialog(
                                frame, "Please enter valid values.");
                        return;
                    }

                    boolean success;

                    if (editing) {
                        success = updateData(
                                id, name, category, price, qty);
                    } else {
                        success = insertData(
                                id, name, category, (float) price, qty);
                    }

                    if (success) {
                        frame.dispose();
                        refreshTable();
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            frame, "Please enter valid numbers.");
                }
            }
        });

        contentPane.add(button, BorderLayout.SOUTH);

        frame.setContentPane(contentPane);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    private static void createAndShowGUI() {

        SweetShop demo = new SweetShop();

        // Въвеждане на парола за SQL Server
        JPasswordField passwordField = new JPasswordField();

        int option = JOptionPane.showConfirmDialog(
                null, passwordField, "SQL Server password",
                JOptionPane.OK_CANCEL_OPTION);

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        demo.password = new String(
                passwordField.getPassword());

        // Създаване на главния прозорец
        JFrame frame = new JFrame(
                "Sweet Shop - Зорница Семерджиева - Фак. н.: 24180006");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Добавяне на менюто и съдържанието
        frame.setJMenuBar(demo.createMenuBar());
        frame.setContentPane(demo.createContentPane());

        // Показване на прозореца
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {

        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}
