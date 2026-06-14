import javax.swing.*;

/**
 * Zadanie 4 – GridBagLayout: Formularz zamówienia pizzy
 * Napisz program ZamawianiePizzy z układem GridBagLayout. Program ma zawierać formularz z
 * takimi elementami:
 * • W pierwszym wierszu dodaj pola: „Imię” i „Telefon”.
 * • W drugim wierszu dodaj pole „Adres dostawy”, które ma zajmować 3 kolumny.
 * • W trzecim wierszu dodaj pole „Rodzaj pizzy”, które też ma zajmować 3 kolumny.
 * • W czwartym wierszu dodaj przyciski „Zamów” i „Anuluj”.
 * • W piątym wierszu dodaj etykietę statusu na całą szerokość.
 * Przycisk „Zamów” ma sprawdzić, czy wszystkie pola są wypełnione, i wyświetlić
 * podsumowanie zamówienia. Przycisk „Anuluj” ma wyczyścić wszystkie pola i zresetować status.
 */

public class ZamawianiePizzy extends JFrame {
    public ZamawianiePizzy() {
        setTitle("Zamawianie pizzy");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        FormPizza formPizza = new FormPizza();
        add(formPizza.panelGlowna);

    }

    public static void main(String[] args) {
        new ZamawianiePizzy().setVisible(true);
    }

}
