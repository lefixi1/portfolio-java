import java.io.Serializable;
import java.io.File;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.IOException;

/**
 * Dokumentacia ku triede Cestovna kancelaria
 *
 * @author Olesia Batalova 3ZIG20
 * @version 1
 */


public class CestovnaKancelaria implements Serializable
{
    protected String nazovKancelarie;
    protected Zajazd [] poleZajazdov;
    protected Destinacia [] poleDestinacii;
    protected Rezervacia [] poleRezervacii;
    protected Delegat [] poleDelegatov;
    
    protected Zlava [] poleZliav;
    
    /**
     * Konštruktor na vytvaranie objektov typu CestovnaKancelaria
     */
    public CestovnaKancelaria(String nazovKancelarie, int maxPocetDest, int maxPocetZajazd, int maxPocetRezervacii, int pocetDelegatov, int pocetZliav){
        this.nazovKancelarie=nazovKancelarie;
        poleZajazdov=new Zajazd[maxPocetZajazd];
        poleDestinacii=new Destinacia[maxPocetDest];
        poleRezervacii=new Rezervacia[maxPocetRezervacii];
        poleDelegatov=new Delegat [pocetDelegatov];
        poleZliav=new Zlava [pocetZliav];
    }
    
    /**
     * Metoda na pridanie destinacii ku cestovnej kancelarii.
     * @param destinacia destinacia
     * @return true, ak podarilo sa pridat, false, ak nie
     */
    public boolean addDestinacia(Destinacia destinacia){
        for (int i=0; i<poleDestinacii.length; i++){
            if(poleDestinacii[i]==null){
                poleDestinacii[i]=destinacia;
                return true;
            }
        }
        return false;
    } 
    
    /**
     * Metoda na odstranenie destinacii z cestovnej kancelarie.
     * @param destinacia destinacia
     * @return true, ak podarilo sa odstranit, false, ak nie
     */
    public boolean removeDestinacia(Destinacia destinacia){
        for (int i=0; i<poleDestinacii.length; i++){
            if(poleDestinacii[i]!=null && poleDestinacii[i]==destinacia){
                poleDestinacii[i]=null;
                return true;
            }
        }
        return false;
    }
    
    /**
     * Metoda ktora vracia zoznam destinacii cestovnej kancelarie.
     * @return pole destinacii
     */
    public Destinacia [] getPoleDestinacii(){
        return poleDestinacii;
    }
    
    /**
     * Metoda na pridanie zajazdu ku cestovnej kancelarii. 
     * @param zajazd zajazd
     * @return true, ak podarilo sa pridat, false, ak nie
     */
    public boolean addZajazd(Zajazd zajazd){
        for (int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]==null){
                poleZajazdov[i]=zajazd;
                return true;
            }
        }
        return false;
    }
    
    /**
     * Metoda na odstranenie zajazdu z cestovnej kancelarie.
     * @param zajazd zajazd
     * @return true, ak podarilo sa odstranit, false, ak nie
     */
    public boolean removeZajazd(Zajazd zajazd){
        for (int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]!=null && poleZajazdov[i]==zajazd){
                poleZajazdov[i]=null;
                return true;
            }
        }
        return false;
    }
    
    /**
     * Metoda ktora vracia zoznam zajazdov cestovnej kancelarie.
     * @return pole zajazdov
     */
    public Zajazd [] getPoleZajazdov(){
        return poleZajazdov;
    }
    
    /**
     * Metoda na vyber zajazdov podla vstupnej destinacii. 
     * @param destinacia destinacia
     * @return pole zajazdov
     */
    public Zajazd [] vyberZajazduPodlaDestinacii(Destinacia destinacia){
        int j=0;
        for (int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]!=null && poleZajazdov[i].getDestinacia()==destinacia){
                j++;
            }
        }

        Zajazd [] vybraneZajazdyDest = new Zajazd [j];
        int k=0;
        for (int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]!=null && poleZajazdov[i].getDestinacia()==destinacia){
                vybraneZajazdyDest[k]=poleZajazdov[i];
                k++;
            }
        }
        
        return vybraneZajazdyDest;
    }
    
    /**
     * Metoda na vyber zajazdov podla vstupnej ceny. 
     * @param cena cena
     * @return pole zajazdov
     */
    public Zajazd [] vyberZajazduPodlaCeny (int cena){
        int j=0;
        for (int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]!=null && poleZajazdov[i].getCena()<=cena){
                j++;
            }
        }
        
        Zajazd [] vybraneZajazdyCena = new Zajazd [j];
        int k=0;
        for (int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]!=null && poleZajazdov[i].getCena()<=cena){
                vybraneZajazdyCena[k]=poleZajazdov[i];
                k++;
            }
        }
        
        return vybraneZajazdyCena;
    }
    
    /**
     * Metoda na vyber len zajazdov typu RelaxacnyZajazd. 
     * @return pole zajazdov
     */
    public Zajazd [] relaxacneZajazdy (){
        int j=0;
        for (int i=0; i<poleZajazdov.length; i++){
            if (poleZajazdov[i]!=null && poleZajazdov[i] instanceof RelaxacnyZajazd){
                j++;
            }
        }
        Zajazd [] relaxacneZajazdy = new Zajazd [j];
        int k=0;
        for(int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]!=null && poleZajazdov[i] instanceof RelaxacnyZajazd){
                relaxacneZajazdy[k]=poleZajazdov[i];
                k++;
            }
        }
        
        return relaxacneZajazdy;
    }
    
    /**
     * Metoda na vyber len zajazdov typu PoznavaciZajazd. 
     * @return pole zajazdov
     */
    public Zajazd [] poznavacieZajazdy (){
        int j=0;
        for (int i=0; i<poleZajazdov.length; i++){
            if (poleZajazdov[i]!=null && poleZajazdov[i] instanceof PoznavaciZajazd){
                j++;
            }
        }
        Zajazd [] poznavacieZajazdy = new Zajazd [j];
        int k=0;
        for(int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]!=null && poleZajazdov[i] instanceof PoznavaciZajazd){
                poznavacieZajazdy[k]=poleZajazdov[i];
                k++;
            }
        }
        
        return poznavacieZajazdy;
    }
    
    /**
     * Metoda na vyber len zajazdov typu DetskyZajazd.
     * @return pole zajazdov
     */
    public Zajazd [] detskeZajazdy (){
        int j=0;
        for (int i=0; i<poleZajazdov.length; i++){
            if (poleZajazdov[i]!=null && poleZajazdov[i] instanceof DetskyZajazd){
                j++;
            }
        }
        Zajazd [] detskeZajazdy = new Zajazd [j];
        int k=0;
        for(int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]!=null && poleZajazdov[i] instanceof DetskyZajazd){
                detskeZajazdy[k]=poleZajazdov[i];
                k++;
            }
        }
        
        return detskeZajazdy;
    }
    
    /**
     * Metoda na pridanie delegata ku zajazdu. 
     * @param delegat delegat
     * @return true, ak podarilo sa pridat, false, ak nie
     */
    public boolean addDelegat(Delegat delegat){
        for(int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i] instanceof DelegatAble && poleZajazdov[i].getDelegat()==null){
                poleZajazdov[i].addDelegat(delegat);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Metoda na odstranenie delegata zo zajazdu. 
     * @return true, ak podarilo sa odstranit, false, ak nie
     */
    public boolean removeDelegat(){
        for(int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i] instanceof DelegatAble && poleZajazdov[i].getDelegat()!=null){
                poleZajazdov[i].declineDelegat();
                return true;
            }
        }
        return false;
    }
    
    /**
     * Metoda ktora vracia zoznam delegatov.
     * @return pole delegatov
     */
    public Delegat [] getPoleDelegatov(){
        return poleDelegatov;
    }
    
    /**
     * Metoda na pridanie rezervacii ku cestovnej kancelarii. 
     * @param rezervacia rezervacia
     * @return true, ak podarilo sa pridat, false, ak nie
     */
    public boolean addRezervacia(Rezervacia rezervacia){
        for(int i=0; i<poleRezervacii.length; i++){
            if(poleRezervacii[i]==null){
                poleRezervacii[i]=rezervacia;
                return true;
            }
        }
        return false;
    }
    
    /**
     * Metoda na odstranenie rezervacii z cestovnej kancelarii.
     * @param rezervacia rezervacia
     * @return true, ak podarilo sa pridat, false, ak nie
     */
    public boolean vymazatRezervaciu(Rezervacia rezervacia){
        for(int i=0; i<poleRezervacii.length; i++){
            if(poleRezervacii[i]!=null && poleRezervacii[i]==rezervacia){
                poleRezervacii[i]=null;
                return true;
            }
        }
        return false;
    }
    
    /**
     * Metoda ktora vracia zoznam rezervacii.
     * @return pole rezervacii
     */
    public Rezervacia [] getPoleRezervacii(){
        return poleRezervacii;
    }
    
    /**
     * Metoda na ukladanie udajov cestovnej kancelarie.
     * @param kancelaria objekt typu CestovnaKancelaria
     */
    public static void writeKanc(CestovnaKancelaria kancelaria){
        File subor = new File("kancelaria doc.obj");
        ObjectOutputStream oos = null;
        try {
            oos = new ObjectOutputStream(new FileOutputStream(subor));
            oos.writeObject(kancelaria);
            System.out.println("Dokumentacia kancelaria bola uspesne ulozena do suboru: " + subor.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Nieco sa pokazilo");
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) {
                    oos.close();
                }
            } catch (IOException ioe) {
                ioe.printStackTrace();
            }
        }
    }
    
    /**
     * Metoda na nacitavanie udajov cestovnej kancelarie.
     * @return objekt typu CestovnaKancelaria
     */
    public CestovnaKancelaria read(File file){
        ObjectInputStream ois = null;
        CestovnaKancelaria kanc = null;
        try{
            ois = new ObjectInputStream(new FileInputStream(file));
            kanc = (CestovnaKancelaria)ois.readObject();
        }
        catch(ClassNotFoundException cnfe){
            cnfe.printStackTrace();
        }
        catch(java.io.IOException ioe){
            ioe.printStackTrace();
        } finally{
            try
            {
                ois.close();
            }
            catch (IOException ioe)
            {
                ioe.printStackTrace();
            }
        }
        return kanc;
    }
    
    /**
     * Metoda na ukladanie zoznamu rezervacii.
     * @param poleRez pole rezervacii
     */
    public static void writeRez(Rezervacia [] poleRez){
        File subor = new File("zoznam rezervacii.csv");
        ObjectOutputStream oos = null;
        try {
            oos = new ObjectOutputStream(new FileOutputStream(subor));
            oos.writeObject(poleRez);
            System.out.println("Zoznam rezervacie bola uspesne ulozena do suboru: " + subor.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Nieco sa pokazilo");
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) {
                    oos.close();
                }
            } catch (IOException ioe) {
                ioe.printStackTrace();
            }
        }
    }
    
    
    public boolean vytvorZlavu(String typZlavy, int percento){
        for(int i=0; i<poleZliav.length; i++){
            if(najdiZlavu(typZlavy)==null){
                Zlava zlava = new Zlava(typZlavy, percento);
                if(poleZliav[i]==null){
                    poleZliav[i]=zlava;
                    return true;
                }
            }
        }
        
        return false;
    }
    
    public Zlava najdiZlavu(String typZlavy){
        for(int i=0; i<poleZliav.length; i++){
            if(poleZliav[i]!=null && poleZliav[i].getTypZlavy().equals(typZlavy)){
                return poleZliav[i];
            }
        }
        return null;
    }
    
    public boolean priradZlavu(Zajazd [] poleZajazdov, String typZlavy){
        for(int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]!=null && poleZajazdov[i].getZlava()==null){
                poleZajazdov[i].priradZlavu(najdiZlavu(typZlavy));
                return true;
            }
        }
        
        return false;
    }
    
    public Zajazd [] getZlaveneZajazdy(){
        int j=0;
        for(int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]!=null && poleZajazdov[i].getZlava()!=null){
                j++;
            }
        }
        
        Zajazd [] zlaveneZajazdy = new Zajazd[j];
        int k=0;
        for(int i=0; i<poleZajazdov.length; i++){
            if(poleZajazdov[i]!=null && poleZajazdov[i].getZlava()!=null){
                zlaveneZajazdy[k]=poleZajazdov[i];
                k++;
            }
        }
        
        return zlaveneZajazdy;
    }
    
    
}
