import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Kalkulator extends JFrame implements ActionListener {
    // Komponen GUI
    private JTextField display;
    private JPanel panelTombol;
    private String[] tombol = {
        "1", "2", "3", "4", "5", "6",
        "7", "8", "9", "0", "+", "-",
        "*", "/", "=", "%", "Mod", "Exit"
    };
    private JButton[] btn = new JButton[tombol.length];

    public Kalkulator() {
        // Judul dan ukuran window
        setTitle("Kalkulator Sederhana");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        // JTextField di atas
        display = new JTextField();
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        // Panel tombol (GridLayout)
        panelTombol = new JPanel();
        panelTombol.setLayout(new GridLayout(3, 6, 5, 5));

        // Membuat tombol
        for (int i = 0; i < tombol.length; i++) {
            btn[i] = new JButton(tombol[i]);
            btn[i].addActionListener(this);
            panelTombol.add(btn[i]);
        }

        add(panelTombol, BorderLayout.CENTER);
        setLocationRelativeTo(null); // agar muncul di tengah layar
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.equals("Exit")) {
            System.exit(0);
        } else if (command.equals("=")) {
            try {
                // Evaluasi ekspresi sederhana
                display.setText("" + eval(display.getText()));
            } catch (Exception ex) {
                display.setText("Error");
            }
        } else {
            display.setText(display.getText() + command);
        }
    }

    // Fungsi sederhana untuk evaluasi ekspresi (tanpa prioritas operator)
    private double eval(String ekspresi) {
        // Bisa dikembangkan sesuai kebutuhan
        return 0; // Placeholder
    }

    public static void main(String[] args) {
        new Kalkulator();
    }
}
