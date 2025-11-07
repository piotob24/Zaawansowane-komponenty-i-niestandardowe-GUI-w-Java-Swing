import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class TaskManager extends JFrame {
    private JTable table;
    private DefaultTableModel model;

    public TaskManager() {
        setTitle("Menedżer Zadań");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton addBtn = new JButton("Dodaj Zadanie");
        JButton delBtn = new JButton("Usuń Wybrane");
        JPanel left = new JPanel(new GridLayout(2, 1, 5, 5));
        left.add(addBtn);
        left.add(delBtn);

        model = new DefaultTableModel(new Object[]{"Nazwa", "Status", "Priorytet"}, 0) {
            @Override
            public Class<?> getColumnClass(int c) {
                return (c == 1) ? Boolean.class : String.class;
            }
        };

        table = new JTable(model);
        table.setRowHeight(25);
        table.setFillsViewportHeight(true);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        table.getColumnModel().getColumn(1).setCellRenderer(table.getDefaultRenderer(Boolean.class));

        table.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object val, boolean sel, boolean foc, int r, int c) {
                Component comp = super.getTableCellRendererComponent(tbl, val, sel, foc, r, c);
                comp.setBackground("Wysoki".equalsIgnoreCase(String.valueOf(val)) ? Color.PINK :
                        (sel ? tbl.getSelectionBackground() : Color.WHITE));
                setHorizontalAlignment(CENTER);
                return comp;
            }
        });

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, new JScrollPane(table));
        split.setDividerLocation(150);
        add(split);

        addBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Podaj nazwę zadania:");
            if (name != null && !name.trim().isEmpty()) {
                String[] p = {"Niski", "Średni", "Wysoki"};
                String pr = (String) JOptionPane.showInputDialog(this, "Wybierz priorytet:", "Priorytet",
                        JOptionPane.PLAIN_MESSAGE, null, p, p[1]);
                if (pr != null) model.addRow(new Object[]{name, false, pr});
            }
        });

        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) model.removeRow(row);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TaskManager().setVisible(true));
    }
}