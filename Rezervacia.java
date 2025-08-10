import java.io.Serializable;

/**
 * Dokumentacia ku triede Rezervacia
 *
 * @author Olesia Batalova 3ZIG20
 * @version 1
 */
public class Rezervacia implements Serializable
{
    protected Cestovatel cestovatel;
    protected int pocetOsob;
    protected boolean platba;
    protected Zajazd vybranyZajazd;
    protected boolean rezervovany;
    
    /**
     * Konštruktor na vytvaranie objektov typu Rezervacia.
     */
    public Rezervacia(Cestovatel cestovatel, int pocetOsob, Zajazd zajazd, boolean platba){
        this.cestovatel=cestovatel;
        this.pocetOsob=pocetOsob;
        this.platba=platba;
        this.vybranyZajazd=zajazd;
    }
    
    /**
     * Metoda ktora vracia objekt vybranyZajazd typu Zajazd.
     * @return zajazd
     */
    public Zajazd getVybrzajazd(){
        return vybranyZajazd;
    }
    
    /**
     * Metoda ktora nastavi objekt vybranyZajazd na zadanu hodnotu.
     * @param zajazd
     */
    public void setVybrZajazd(Zajazd zajazd){
        this.vybranyZajazd=zajazd;
    }
    
    /**
     * Metoda ktora vracia objekt pocetOsob typu integar.
     * @return pocetOsob
     */
    public int getPocetOsob(){
        return pocetOsob;
    }
    
    /**
     * Metoda ktora nastavi objekt pocetOsob na zadanu hodnotu.
     * @param pocetOsob
     */
    public void setPocetOsob(int pocetOsob){
        this.pocetOsob=pocetOsob;
    }
    
    /**
     * Metoda ktora vracia objekt platba typu boolean
     * @return true alebo false
     */
    public boolean getPlatba(){
        return platba;
    }
    
    /**
     * Metoda ktora nastavi objekt platba na zadanu hodnotu.
     * @param true alebo false
     */
    public void setPlatba(boolean platba){
        this.platba=platba;
    }
    
    /**
     * Metoda ktora nastavi objekt platba na true, ak bola false.
     * return true ak platba bola false, false ak bola true
     */
    public boolean zaplatit(){
        if(!platba){
            setPlatba(true);
            return true;
        }
        return false;
    }
    
    /**
     * Metoda ktora nastavi objekt rezervovany na true, ak bola false.
     * @return true ak rezervovany bola false, false ak bola true
     */
    public boolean rezervovat(){
        if(!rezervovany){
            rezervovany=true;
            return true;
        }
        return false;
    }
    
    /**
     * Metoda ktora nastavi objekt rezervovany na false, ak bola true.
     * @return true ak rezervovany bola true, false ak bola false
     */
    public boolean zrusitRezervaciu(){
        if(rezervovany){
            rezervovany=false;
            return true;
        }
        return false;
    }
    
    /**
     * Metoda ktora vracia objekt rezervovany typu boolean.
     * @return true alebo false
     */
    public boolean getRezervovany(){
        return rezervovany;
    }
    
    /**
     * Metoda na vypis informacie o objekte.
     * @return String informacie
     */
    public String getInfo(){
        return "Rezervacia zajazdu [ " + vybranyZajazd.getInfo() + " ], pocet osob: " + pocetOsob + ". Info o pouzivatelovi: " + cestovatel.getInfo();
        
    }
}
