import java.io.Serializable;

/**
 * Dokumentacia ku abstraktnej triede Osoba
 *
 * @author Olesia Batalova 3ZIG20
 * @version 1
 */
public abstract class Osoba implements Serializable
{
    protected String meno;
    protected String email;
    protected String telefon;
    protected int idDokladu;
    protected String [] jazyky;
    protected String krajina;
    
    /**
     * Konstruktor na vytvaranie objektov typu Zajazd.
     */
    public Osoba (String meno, String email, String telefon, int idDokladu, String krajina, int pocetJazykov){
        this.meno=meno;
        if(email.contains("@")){
            this.email=email;
        } else{
            this.email="nezadany";
        }
        if(telefon.contains("+")){
            this.telefon=telefon;
        } else{
            this.telefon="nezadany";
        }
        
        this.idDokladu=idDokladu;
        this.krajina=krajina;
        jazyky = new String [pocetJazykov];
    }
    
    /**
     * Metoda ktora vracia objekt meno typu String.
     * @return meno
     */
    public String getMeno(){
        return meno;
    }
    
    /**
     * Metoda ktora nastavi objekt meno na zadanu hodnotu.
     * @param meno
     */
    public void setMeno(String meno){
        this.meno=meno;
    }
    
    /**
     * Metoda ktora vracia objekt email typu String.
     * @return email
     */
    public String getMail(){
        return email;
    }
    
    /**
     * Metoda ktora nastavi objekt email na zadanu hodnot, ak zadana hodnota obsahuje "@".
     * @param email
     */
    public void setMail(String email){
        if(email.contains("@")){
            this.email=email;
        }
    }
    
    /**
     * Metoda ktora vracia objekt telefon typu String.
     * @return telefon
     */
    public String getTelefon(){
        return telefon;
    }
    
    /**
     * Metoda ktora nastavi objekt telefon na zadanu hodnotu, ak zadana hodnota obsahuje "+".
     * @param telefon
     */
    public void setTelefon(String telefon){
        if(telefon.contains("+")){
            this.telefon=telefon;
        }
    }
    
    /**
     * Metoda ktora vracia objekt idDokladu typu integar.
     * @return idDokladu
     */
    public int getIdDokladu(){
        return idDokladu;
    }
    
    /**
     * Metoda ktora nastavi objekt idDokladu na zadanu hodnotu.
     * @param idDokladu
     */
    public void setIdDokladu(int idDokladu){
        this.idDokladu=idDokladu;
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
     * Metoda na pridanie jazykov osobe.
     * @param jazyk
     * @return pole jazykov
     */
    public String [] addJazyky (String jazyk){
        for(int i=0; i<jazyky.length; i++){
            if(jazyky[i]==null){
                jazyky[i]=jazyk;
                break;
            }
        }
        return jazyky;
    }
    
    /**
     * Metoda, ktora vracia zoznam jazykov.
     * @return pole jazykov
     */
    public String [] getJazyky(){
        return jazyky;
    }
}
