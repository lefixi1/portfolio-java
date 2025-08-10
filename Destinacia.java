
import java.io.Serializable;

/**
 * Dokumentacia ku triede Destinacia
 *
 * @author Olesia Batalova 3ZIG20
 * @version 1
 */
public class Destinacia implements Serializable
{
    protected String nazovMesta;
    protected String popis;
    protected String krajina;
    
    /**
     * Konstruktor na vytvaranie objektov typu Zajazd.
     */
    public Destinacia(String nazovMesta, String popis, String krajina){
        this.nazovMesta=nazovMesta; 
        this.popis=popis; 
        this.krajina=krajina;
    }
    
    /**
     * Metoda ktora vracia objekt nazovMesta typu String.
     * @return nazovMesta
     */
    public String getNazovMesta(){
        return nazovMesta;
    }
    
    /**
     * Metoda ktora nastavi objekt nazovMesta na zadanu hodnotu.
     * @param nazovMesta
     */
    public void setNazovMesta(String nazovMesta){
        this.nazovMesta=nazovMesta;
    }
    
    /**
     * Metoda ktora vracia objekt popis typu String.
     * @return popis
     */
    public String getPopis(){
        return popis;
    }
    
    /**
     * Metoda ktora nastavi objekt popis na zadanu hodnotu.
     * @param popis
     */
    public void setPopis(String popis){
        this.popis=popis;
    }
    
    /**
     * Metoda ktora vracia objekt krajina typu String.
     * @return krajina
     */
    public String getKrajina(){
        return krajina;
    }
    
    /**
     * Metoda ktora nastavi objekt krajina na zadanu hodnotu.
     * @param krajina
     */
    public void setKrajina(String krajina){
        this.krajina=krajina;
    }
    
    /**
     * Metoda na vypis informacie o objekte.
     * @return String informacie
     */
    public String getInfo(){
        return "Destinacia " + nazovMesta + " v " + krajina + ". Viac info: " + popis;
    }
    
}
