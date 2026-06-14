import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormPizza {
    public JPanel panelGlowna;
    private JPanel panel;
    private JLabel lblImie;
    private JTextField txtImie;
    private JTextField txtTel;
    private JLabel lblTel;
    private JTextField txtAdres;
    private JLabel lblAdres;
    private JTextField txtRodzaj;
    private JButton zamówButton;
    private JButton anulujButton;
    private JLabel lblStatus;
    private JLabel lblRodzaj;

    public FormPizza() {
        zamówButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String imie = txtImie.getText().trim();
                String tel = txtTel.getText().trim();
                String adres = txtAdres.getText().trim();
                String rodzaj = txtRodzaj.getText().trim();

                if (imie.isEmpty() || tel.isEmpty() || adres.isEmpty() || rodzaj.isEmpty()) {
                    lblStatus.setText("Wszystkie pola muszą być wypełnione!");
                } else {
                    lblStatus.setText("Zamówienie przyjęte: " + imie + ", " + tel + ", " + adres + ", " + rodzaj);
                }
            }
        });
        anulujButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtImie.setText("");
                txtTel.setText("");
                txtAdres.setText("");
                txtRodzaj.setText("");
                lblStatus.setText("Formularz został wyczyszczony.");
            }
        });
    }
}
