/**
 * Dokumentacia ku triede Cestovatel
 *
 * @author Olesia Batalova 3ZIG20
 * @version 1
 */

public class Cestovatel extends Osoba
{
    /**
     * Konstruktor na vytvaranie objektov typu Cestovatel.
     */
    public Cestovatel (String meno, String email, String telefon, int idDokladu, String krajina, int pocetJazykov){
        super(meno, email, telefon, idDokladu, krajina, pocetJazykov);
    }
    
    /**
     * Metoda na vypis informacie o objekte.
     * @return String informacie
     */
    public String getInfo() {
        StringBuilder jaz = new StringBuilder();
        for (String jazyk : jazyky) {
            if (jazyk != null) {
                if (jaz.length() > 0) {
                    jaz.append(", ");
                }
                jaz.append(jazyk);
            }
        }
    
        return "Cestovatel " + meno + " z " + krajina + ", id dokladu: " + idDokladu + ", jazyky ktore pozna: [" + jaz.toString() + "]. Kontakty: " + email + ", " + telefon;
    }
}
