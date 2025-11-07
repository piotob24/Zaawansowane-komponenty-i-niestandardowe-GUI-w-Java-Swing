import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> lista = new ArrayList<>();
        lista.add(new Product("Jabłko", 2.5, 10));
        lista.add(new Product("Gruszka", 3.0, 8));
        lista.add(new Product("Banan", 4.2, 12));
        lista.add(new Product("Baton", 3.5, 15));
        lista.add(new Product("Chleb", 5, 20));
        lista.add(new Product("Kajzerka", 0.35, 30));
        ProductTableModel model = new ProductTableModel(lista);
        JTable tab = new JTable(model);

        JFrame frame = new JFrame("Lista produktów");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.add(new JScrollPane(tab), BorderLayout.CENTER);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
