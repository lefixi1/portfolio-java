/**
 * Dokumentacia ku triede Delegat
 *
 * @author Olesia Batalova 3ZIG20
 * @version 1
 */
public class Delegat extends Osoba 
{
    /**
     * Konstruktor na vytvaranie objektov typu Delegat.
     */
    public Delegat (String meno, String email, String telefon, int idDokladu, String krajina, int pocetJazykov){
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
    
        return "Delegat " + meno + " z " + krajina + ", id dokladu: " + idDokladu + ", jazyky ktore pozna: [" + jaz.toString() + "]. Kontakty: " + email + ", " + telefon;
    }
}
