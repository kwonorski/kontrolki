import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularzWeryfikacji extends JFrame {

    private JTextField poleWieku;
    private JCheckBox regulamin;
    private JButton zatwierdzPrzycisk;

    public FormularzWeryfikacji() {
        super("Formularz Weryfikacji");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.setSize(400, 200);

    JLabel wiekLabel = new JLabel("Podaj wiek:");
    poleWieku = new JTextField(10);
    regulamin = new JCheckBox("Akceptuję regulamin");
    zatwierdzPrzycisk = new JButton("Zatwierdź");
    zatwierdzPrzycisk.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        try {
            int wiek = Integer.parseInt(poleWieku.getText());
             if (wiek >= 18 && regulamin.isSelected()) {
                 JOptionPane.showMessageDialog(null, "Rejestracja pomyślna!");
             } else {
                 JOptionPane.showMessageDialog(null, "Wymagany wiek 18+ i akceptacja regulaminu!");
             }

             if (wiek <18) {
                 JOptionPane.showMessageDialog(null, "Jesteś za młody, zaraz wezwę rodziców");
             }

             } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Proszę podać poprawny wiek!");
             }
             }
        });

        this.add(wiekLabel);
        this.add(poleWieku);
        this.add(regulamin);
        this.add(zatwierdzPrzycisk);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FormularzWeryfikacji::new);
    }
}
