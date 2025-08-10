import java.io.Serializable;

/**
 * Dokumentacia ku abstraktnej triede Zajazd
 *
 * @author Olesia Batalova 3ZIG20
 * @version 1
 */
public abstract class Zajazd implements Serializable
{
    protected String nazovZajazdu;
    protected String datum;
    protected int cena;
    protected String popis;
    protected int pocetVolnychMiest;
    protected Destinacia destinacia;
    protected Delegat delegat;
    protected boolean rezervovany;
    
    protected Zlava zlava;
    /**
     * Konstruktor na vytvaranie objektov typu Zajazd.
     */
    protected Zajazd(String nazovZajazdu, String datum, int cena, String popis, int pocetVolnychMiest, Destinacia destinacia, Delegat delegat){
        this.nazovZajazdu=nazovZajazdu;
        this.datum=datum; 
        this.cena=cena; 
        this.popis=popis;
        this.pocetVolnychMiest=pocetVolnychMiest;
        this.destinacia=destinacia;
        this.delegat=null;
        this.rezervovany=false;
        this.zlava=null;
    }
    
    /**
     * Metoda ktora vracia objekt destinacia typu Destinacia.
     * @return destinacia
     */
    public Destinacia getDestinacia(){
        return destinacia;
    }
    
    /**
     * Metoda ktora nastavi objekt destinacia na zadanu hodnotu.
     * @param destinacia
     */
    public void setDestinacia(Destinacia destinacia){
        this.destinacia=destinacia;
    }
    
    /**
     * Metoda ktora vracia objekt nazovZajazdu typu String.
     * @return nazovZajazdu
     */
    public String getNazovZajazdu(){
        return nazovZajazdu;
    }
    
    /**
     * Metoda ktora nastavi objekt nazovZajazdu na zadanu hodnotu.
     * @param nazovZajazdu
     */
    public void setNazovZajazdu(String nazovZajazdu){
        this.nazovZajazdu=nazovZajazdu;
    }
    
    /**
     * Metoda ktora vracia objekt datum typu String.
     * @return datum
     */
    public String getDatum(){
        return datum;
    }
    
    /**
     * Metoda ktora nastavi objekt datum na zadanu hodnotu.
     * @param datum
     */
    public void setDatum(String datum){
        this.datum=datum;
    }
    
    /**
     * Metoda ktora vracia objekt cena typu integar.
     * @return cena
     */
    public int getCena(){
        if(zlava==null){
            return cena;
        } else{
            return cena-(cena*zlava.getPercento()/100);
        }
    }
    
    /**
     * Metoda ktora nastavi objekt cena na zadanu hodnotu.
     * @param cena
     */
    public void setCena(int cena){
        this.cena=cena;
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
     * Metoda ktora vracia objekt pocetVolnychMiest typu integar.
     * @return pocetVolnychMiest
     */
    public int getPocetVolnychMiest(){
        return pocetVolnychMiest;
    }
    
    /**
     * Metoda ktora nastavi objekt pocetVolnychMiest na zadanu hodnotu.
     * @param pocetVolnychMiest
     */
    public void setPocetVolnychMiest(int pocetVolnychMiest){
        this.pocetVolnychMiest=pocetVolnychMiest;
    }
    
    /**
     * Metoda ktora odpocita od poctu volnych miest pocet osob.
     * @param pocetOsob
     */
    public void setPocetVolnychMiestM(int pocetOsob){
        this.pocetVolnychMiest=pocetVolnychMiest-pocetOsob;
    }
    
    /**
     * Metoda ktora pripocita ku poctu volnych miest pocet osob.
     * @param pocetOsob
     */
    public void setPocetVolnychMiestV(int pocetOsob){
        this.pocetVolnychMiest=pocetVolnychMiest+pocetOsob;
    }
    
    /**
     * Metoda ktora vracia objekt rezervovany typu boolean.
     * @return true alebo false
     */
    public boolean getRezervovany(){
        return rezervovany;
    }
    
    /**
     * Metoda ktora nastavi objekt rezervovany na true.
     */
    public void rezervovat(){
        this.rezervovany=true;
    }
    
    public void priradZlavu(Zlava zlava){
        this.zlava=zlava;
    }
    
    public Zlava getZlava(){
        return zlava;
    }
    
    /**
     * Metoda na vypis informacie o objekte.
     * @return String informacie
     */
    public String getInfo(){
        if(delegat!=null){
            return "Zajazd " + nazovZajazdu + " (ktory ma destinaciu: " + destinacia.getInfo() + "), s delegatom (" + delegat.getInfo() + ") v den: + " + datum + ", ma cenu " + cena + ". Viac info: " + popis  + ". Zostatok volnych miest: " + pocetVolnychMiest;
        }
        else{
            return "Zajazd " + nazovZajazdu + " (ktory ma destinaciu: " + destinacia.getInfo() + "), bez delegata v den: " + datum + ", ma cenu " + cena + ". Viac info: " + popis + ". Zostatok volnych miest: " + pocetVolnychMiest;
        }
    }
    
    public abstract Delegat getDelegat();
    
    public abstract void setDelegat(Delegat delegat);
    
    public abstract boolean addDelegat(Delegat delegat);
    
    public abstract boolean declineDelegat();
}
