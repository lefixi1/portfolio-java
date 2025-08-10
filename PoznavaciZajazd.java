
/**
 * Dokumentacia ku triede PoznavaciZajazd
 *
 * @author Olesia Batalova 3ZIG20
 * @version 1
 */
public class PoznavaciZajazd extends Zajazd implements DelegatAble
{
    /**
     * Konstruktor na vytvaranie objektov typu PoznavaciZajazd.
     */
    public PoznavaciZajazd(String nazovZajazdu, String datum, int cenu, String popis, int pocetVolnychMiest, Destinacia destinacia, Delegat delegat){
        super(nazovZajazdu, datum, cenu, popis, pocetVolnychMiest, destinacia, delegat);
    }
    
    /**
     * Metoda ktora vracia objekt delegat typu Delegat.
     * @return delegat
     */
    public Delegat getDelegat(){
        return delegat;
    }
    
    /**
     * Metoda ktora nastavi objekt delegat na zadanu hodnotu.
     * @param delegat
     */
    public void setDelegat(Delegat delegat){
        this.delegat=delegat;
    }
    
    /**
     * Metoda na pridavanie delegat.
     * @param delegat
     * @return true alebo false
     */
    public boolean addDelegat(Delegat delegat){
        if(delegat==null){
            this.delegat=delegat;
            return true;
        }
        return false;
    }
    
    /**
     * Metoda na odstranenie delegata.
     * @param delegat
     * @return true alebo false
     */
    public boolean declineDelegat(){
        if(delegat!=null){
            this.delegat=null;
            return true;
        }
        return false;
    }
    
    /**
     * Metoda na rezervaciu zajazdu.
     * @return true alebo false
     */
    public boolean rezervacia(){
        if(!rezervovany){
            rezervovat();
            return true;
        }
        return false;
    }
}
