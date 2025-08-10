import java.util.Scanner;
import java.io.IOException;
import java.io.File;
/** import java.io.ObjectOutputStream;
import java.io.FileOutputStream;*/

/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    public static void main (String [] args){
        CestovnaKancelaria kancelaria = new CestovnaKancelaria("Fligh", 15, 15, 15, 7, 2);
        
        
        Delegat del1 = new Delegat("Klara", "dofdo@gmail.com", "+421662606413", 1246, "Spain", 3);
        Delegat del2 = new Delegat("Alex", "xlxc@gmail.com", "+421445512123", 5469, "Sweden", 2);
        Delegat del3 = new Delegat("Dano", "sff8dg@gmail.com", "+421897361485", 9745, "Sweden", 2);
        Delegat del4 = new Delegat("Dara", "dldlfs@gmail.com", "+421259364287", 2874, "France", 1);
        Delegat del5 = new Delegat("Malik", "kkzsspsp@gmail.com", "+421589232554", 2339, "Sweden", 5);
        
        kancelaria.addDelegat(del1);
        kancelaria.addDelegat(del2);
        kancelaria.addDelegat(del3);
        kancelaria.addDelegat(del4);
        kancelaria.addDelegat(del5);
        Delegat [] delegaty = kancelaria.getPoleDelegatov();
        
        
        Destinacia dest1 = new Destinacia("Madrid", "hlavne mesto Spanielska", "Spanielsko");
        Destinacia dest2 = new Destinacia("Stockholm", "hlavne mesto Svedska", "Svedsko");
        Destinacia dest3 = new Destinacia("Lyon", "tretie najvacsie mesto Francuzska", "Francuzsko");
        
        kancelaria.addDestinacia(dest1);
        kancelaria.addDestinacia(dest2);
        kancelaria.addDestinacia(dest3);
        
        Destinacia [] poleDestinacii = kancelaria.getPoleDestinacii();
        
        
        PoznavaciZajazd poznZaj1 = new PoznavaciZajazd("Poznavaci zajazd 1 ", "10.2.2025", 523, "zoznam sa s historiou mesta", 13, dest1, del1);
        PoznavaciZajazd poznZaj2 = new PoznavaciZajazd("Poznavaci zajazd 2 ", "10.2.2025", 326, "zoznam sa s historiou mesta", 13, dest2, null);
        RelaxacnyZajazd relZaj1 = new RelaxacnyZajazd("Relaxacny zajazd 1 ", "5.3.2025", 697, "oddychni po tazkom roku", 13, dest1, null);
        RelaxacnyZajazd relZaj2 = new RelaxacnyZajazd("Relaxacny zajazd 2 ", "9.3.2025", 412, "oddychni po tazkom roku", 13, dest1, null);
        DetskyZajazd detsZaj1 = new DetskyZajazd("Detsky zajazd 1 ", "5.6.2025",987, "oddych s detmi a veselym programom", 13, dest3, null);
        DetskyZajazd detsZaj2 = new DetskyZajazd("Detsky zajazd 2 ", "7.6.2025",1024, "oddych s detmi a veselym programom", 13, dest2, del4);
        
        kancelaria.addZajazd(poznZaj1);
        kancelaria.addZajazd(poznZaj2);
        kancelaria.addZajazd(relZaj1);
        kancelaria.addZajazd(relZaj2);
        kancelaria.addZajazd(detsZaj1);
        kancelaria.addZajazd(detsZaj2);
        
        Zajazd [] poleZajazdov = kancelaria.getPoleZajazdov();
        
        
        //PoznavaciZajazd poznZaj2 = ;
        Scanner sc = new Scanner (System.in);
        
        
        while(true){ 
            try{
                System.out.println("Menu");
                System.out.println("Type start, restart or end");
                String zacatok = sc.next().toLowerCase();
                if(zacatok.equals("zacat") || zacatok.equals("start") || zacatok.equals("restart")){
                    System.out.println("Pracovnik alebo cestovatel?");
                    String kto = sc.next().toLowerCase();
                    if(kto.equals("pracovnik") || kto.equals("p")){
                    boolean continueMenuP =true;
                    while(continueMenuP){
                        System.out.println("Menu");
                        System.out.println("1. Zmenit destinaciu");
                        System.out.println("2. Zmenit zajazd");
                        System.out.println("3. Upravit delegata");
                        System.out.println("4. Pridat novu destinaciu");
                        System.out.println("5. Vymazat destinaciu");
                        System.out.println("6. Pridat novy zajazd");
                        System.out.println("7. Vymazat zajazd");
                        System.out.println("8. Ulozit informacie");
                        System.out.println("9. Nacitat informacie");
                        int volbaP=sc.nextInt();
                        
                        switch(volbaP){
                            case 1:
                                System.out.println("Vyberte destinaciu, ktoru chcete zmenit: ");
                                for(int i=0; i<poleDestinacii.length; i++){
                                    if(poleDestinacii[i]!=null){
                                        System.out.println((i+1) + ". " + poleDestinacii[i].getInfo());
                                    }
                                }
                                
                                int volbaPD = sc.nextInt()-1;
                                
                                if(volbaPD>=0 && volbaPD<poleDestinacii.length && poleDestinacii[volbaPD]!=null){
                                    Destinacia vybranaDest = poleDestinacii[volbaPD];
                                    
                                    System.out.println("Vyberte co chcete zmenit v destinicii");
                                    System.out.println("1. Nazov mesta");
                                    System.out.println("2. Popis");
                                    System.out.println("3. Krajinu");
                                    
                                    int volbaZmenD = sc.nextInt();
                                    
                                    switch(volbaZmenD){
                                        case 1:
                                            System.out.println("Zadajte novy nazov mesta: ");
                                            String newNazM = sc.next();
                                            vybranaDest.setNazovMesta(newNazM);
                                            System.out.println(vybranaDest.getInfo());
                                            break;
                                            
                                        case 2:
                                            System.out.println("Zadajte novy popis: ");
                                            String newPop = sc.next();
                                            vybranaDest.setPopis(newPop);
                                            System.out.println(vybranaDest.getInfo());
                                            break;
                                            
                                        case 3:
                                            System.out.println("Zadajte novu krajinu: ");
                                            String newKr = sc.next();
                                            vybranaDest.setKrajina(newKr);
                                            System.out.println(vybranaDest.getInfo());
                                            break;
                                    }
                                }
                                break;
                            
                            case 2:
                                System.out.println("Vyberte zajazd, ktory chcete zmenit: ");
                                for(int i=0; i<poleZajazdov.length; i++){
                                    if(poleZajazdov[i]!=null){
                                        System.out.println((i+1) + ". " + poleZajazdov[i].getInfo());
                                    }
                                }
                                int volbaPZ=sc.nextInt()-1;
                                
                                if(volbaPZ>=0 && volbaPZ<poleZajazdov.length && poleZajazdov[volbaPZ]!=null){
                                    Zajazd vybranyZajazd = poleZajazdov[volbaPZ];
                                    
                                    System.out.println("Vyberte co chcete zmenit v zajazde");
                                    System.out.println("1. Nazov");
                                    System.out.println("2. Datum");
                                    System.out.println("3. Cenu");
                                    System.out.println("4. Popis");
                                    System.out.println("5. Pocet volnych miest");
                                    System.out.println("6. Destinaciu");
                                    System.out.println("7. Delegata");
                                    
                                    int volbaZmenZ = sc.nextInt();
                                    
                                    switch (volbaZmenZ){
                                        case 1:
                                            System.out.println("Zadajte novy nazov: ");
                                            String newNaz = sc.next();
                                            vybranyZajazd.setNazovZajazdu(newNaz);
                                            System.out.println(vybranyZajazd.getInfo());
                                            break;
                                            
                                        case 2:
                                            System.out.println("Zadajte novy datum: ");
                                            String newDat = sc.next();
                                            vybranyZajazd.setDatum(newDat);
                                            System.out.println(vybranyZajazd.getInfo());
                                            break;
                                            
                                        case 3:
                                            System.out.println("Zadajte novu cenu: ");
                                            int newCen = sc.nextInt();
                                            vybranyZajazd.setCena(newCen);
                                            System.out.println(vybranyZajazd.getInfo());
                                            break;
                                            
                                        case 4:
                                            System.out.println("Zadajte novy popis");
                                            String newPop = sc.next();
                                            vybranyZajazd.setPopis(newPop);
                                            System.out.println(vybranyZajazd.getInfo());
                                            break;
                                            
                                        case 5:
                                            System.out.println("Zadajte novy pocet volnych miest");
                                            int newPoc = sc.nextInt();
                                            vybranyZajazd.setPocetVolnychMiest(newPoc);
                                            System.out.println(vybranyZajazd.getInfo());
                                            break;
                                            
                                        case 6:
                                            System.out.println("Vyberte novu destinaciu: ");
                                            for(int i=0; i<poleDestinacii.length; i++){
                                                if(poleDestinacii[i]!=null){
                                                    System.out.println((i+1) + ". " + poleDestinacii[i].getInfo());
                                                }
                                            }
                                            
                                            int volbaPDes = sc.nextInt()-1;
                                            
                                            if(volbaPDes>=0 && volbaPDes<poleDestinacii.length && poleDestinacii[volbaPDes]!=null){
                                                Destinacia novaDest = poleDestinacii[volbaPDes];
                                                vybranyZajazd.setDestinacia(novaDest);
                                                System.out.println(vybranyZajazd.getInfo());
                                            }
                                            break;
                                            
                                        case 7:
                                            if(vybranyZajazd instanceof DelegatAble){
                                                System.out.println("Chcete pridat delegata, odstranit alebo zmenit?");
                                                System.out.println("1. Pridat");
                                                System.out.println("2. Odstranit");
                                                System.out.println("3. Zmenit");
                                                int volbaMD = sc.nextInt();
                                                switch(volbaMD){
                                                    case 1:
                                                        if(vybranyZajazd.getDelegat()==null){
                                                            System.out.println("Vyberte delegata: ");
                                                            for(int i=0; i<delegaty.length; i++){
                                                                if(delegaty[i]!=null){
                                                                    System.out.println((i+1) + ". "+ delegaty[i].getInfo());
                                                                }
                                                            }
                                                            
                                                            int volbaDel = sc.nextInt()-1;
                                                            if(volbaDel>=0 && volbaDel<delegaty.length && delegaty[volbaDel]!=null){
                                                                vybranyZajazd.addDelegat(delegaty[volbaDel]);
                                                                System.out.println(vybranyZajazd.getInfo());
                                                            }
                                                            else{
                                                                System.out.println("Neplatna volba delegata");
                                                                break;
                                                            }
                                                        }
                                                        else{
                                                            System.out.println("Zajazd uz ma delegata");
                                                        }
                                                        break;
                                                        
                                                    case 2:
                                                        vybranyZajazd.declineDelegat();
                                                        System.out.println(vybranyZajazd.getInfo());
                                                        break;
                                                        
                                                    case 3:
                                                        if(vybranyZajazd.getDelegat()!=null){
                                                            System.out.println("Vyberte delegata: ");
                                                            for(int i=0; i<delegaty.length; i++){
                                                                if(delegaty[i]!=null){
                                                                    System.out.println((i+1) + ". "+ delegaty[i].getInfo());
                                                                }
                                                            }
                                                            
                                                            int volbaDel = sc.nextInt()-1;
                                                            if(volbaDel>=0 && volbaDel<delegaty.length && delegaty[volbaDel]!=null){
                                                                vybranyZajazd.setDelegat(delegaty[volbaDel]);
                                                                System.out.println(vybranyZajazd.getInfo());
                                                            }
                                                            else{
                                                                System.out.println("Neplatna volba delegata");
                                                                break;
                                                            }
                                                        }
                                                        else{
                                                            System.out.println("Zajazd neobsahuje delegata teda nie je mozne ho zmenit");
                                                        }
                                                        break;
                                                }
                                            }
                                            else{
                                                System.out.println("Vybrany zajazd nemoze obsahovat delegata");
                                            }
                                        break;
                                    }
                                }
                                break;
                                
                            case 3:
                                System.out.println("Vyberte delegata ktoremu chcete pridat zmeny: ");
                                for (int i=0; i<delegaty.length; i++){
                                    if(delegaty[i]!=null){
                                        System.out.println((i+1) + ". " + delegaty[i].getInfo());
                                    }
                                }
                                int volbaDel = sc.nextInt()-1;
                                
                                if(volbaDel>=0 && volbaDel<delegaty.length && delegaty[volbaDel]!=null){
                                    Delegat vybrDelegat = delegaty[volbaDel];
                                    System.out.println("Vyberte co chcete zmenit: ");
                                    System.out.println("1. Zmenit meno");
                                    System.out.println("2. Zmenit email");
                                    System.out.println("3. Zmenit telefon");
                                    System.out.println("4. Zmenit id dokladu");
                                    System.out.println("5. Zmenit krajinu");
                                    System.out.println("6. Pridat jazyky, ktore pozna");
                                    
                                    int volbaZmen = sc.nextInt();
                                    
                                    switch (volbaZmen){
                                        case 1:
                                            System.out.println("Zadajte meno: ");
                                            String newM = sc.next();
                                            vybrDelegat.setMeno(newM);
                                            System.out.println(vybrDelegat.getInfo());
                                            break;
                                            
                                        case 2:
                                            System.out.println("Zadajte email: ");
                                            String newEM = sc.next();
                                            if(newEM.equals("@")){
                                                vybrDelegat.setMail(newEM);
                                                System.out.println(vybrDelegat.getInfo());
                                            }
                                            else{
                                                System.out.println("Zadali ste neplatny email");
                                            }
                                            break;
                                            
                                        case 3:
                                            System.out.println("Zadajte telefon: ");
                                            String newT = sc.next();
                                            if(newT.equals("+")){
                                                vybrDelegat.setTelefon(newT);
                                                System.out.println(vybrDelegat.getInfo());
                                            }
                                            else{
                                                System.out.println("Zadali ste neplatny telefon");
                                            }
                                            break;
                                            
                                        case 4:
                                            System.out.println("Zadajte id dokladu: ");
                                            int newID = sc.nextInt();
                                            vybrDelegat.setIdDokladu(newID);
                                            System.out.println(vybrDelegat.getInfo());
                                            break;
                                            
                                        case 5:
                                            System.out.println("Zadajte krajinu: ");
                                            String newK = sc.next();
                                            vybrDelegat.setKrajina(newK);
                                            System.out.println(vybrDelegat.getInfo());
                                            break;
                                            
                                        case 6:
                                            for(int i=0; i<vybrDelegat.getJazyky().length; i++){
                                                System.out.println("Zadajte jazyk: ");
                                                String jazyk = sc.next();
                                                if(vybrDelegat.getJazyky()[i]==null){
                                                    vybrDelegat.getJazyky()[i]=jazyk;
                                                }
                                            }
                                            System.out.println(vybrDelegat.getInfo());
                                            break;
                                    }
                                }
                                break;
                                
                            case 4:
                                System.out.println("Zadajte nazov mesta: ");
                                String nazMest = sc.next();
                                
                                System.out.println("Zadajte popis: ");
                                String popiss = sc.next();
                                
                                System.out.println("Zadajte krajinu: ");
                                String kraj = sc.next();
                                
                                Destinacia dest = new Destinacia(nazMest, popiss, kraj);
                                kancelaria.addDestinacia(dest);
                                break;
                                
                            case 5:
                                for(int i=0; i<poleDestinacii.length; i++){
                                    if(poleDestinacii[i]!=null){
                                        System.out.println((i+1)+". " + poleDestinacii[i].getInfo());
                                    }
                                }
                                System.out.println("Ktoru destinaciu chcete vymazat?");
                                int destVym = sc.nextInt()-1;
                                
                                if(destVym>=0 && destVym<kancelaria.getPoleDestinacii().length && kancelaria.getPoleDestinacii()[destVym]!=null){
                                    kancelaria.removeDestinacia(kancelaria.getPoleDestinacii()[destVym]);
                                }
                                else{
                                    System.out.println("Nepodarilo sa vymazat destiniciu");
                                }
                                break;
                                
                            case 6:
                                System.out.println("Zadajte nazov zajazdu: ");
                                String nazZaj = sc.next();
                                
                                System.out.println("Zadajte datum: ");
                                String ddat = sc.next();
                                
                                System.out.println("Zadajte cenu: ");
                                int cen = sc.nextInt();
                                
                                System.out.println("Zadajte popis: ");
                                String pops = sc.next();
                                
                                System.out.println("Zadajte pocet volnych miest: ");
                                int pMiest = sc.nextInt();
                                
                                for(int i=0; i<poleDestinacii.length; i++){
                                    if(poleDestinacii[i]!=null){
                                        System.out.println((i+1)+". " + poleDestinacii[i].getInfo());
                                    }
                                }
                                System.out.println("Vyberte destinaciu");
                                int zajDest = sc.nextInt()-1;
                                Destinacia destZaj = null;
                                
                                if(zajDest>=0 && zajDest<kancelaria.getPoleDestinacii().length && kancelaria.getPoleDestinacii()[zajDest]!=null){
                                    destZaj = kancelaria.getPoleDestinacii()[zajDest];
                                }
                                
                                System.out.println("Vyber typ zajazdu");
                                System.out.println("1. Poznavaci");
                                System.out.println("2. Relaxacny");
                                System.out.println("3. Detsky");
                                
                                int newTypZaj = sc.nextInt();
                                switch(newTypZaj){
                                    case 1:
                                        PoznavaciZajazd pozZajazd = new PoznavaciZajazd(nazZaj, ddat, cen, pops, pMiest, destZaj, null);
                                        kancelaria.addZajazd(pozZajazd);
                                        break;
                                        
                                    case 2:
                                        RelaxacnyZajazd relZajazd = new RelaxacnyZajazd(nazZaj, ddat, cen, pops, pMiest, destZaj, null);
                                        kancelaria.addZajazd(relZajazd);
                                        break;
                                        
                                    case 3:
                                        DetskyZajazd detZajazd = new DetskyZajazd(nazZaj, ddat, cen, pops, pMiest, destZaj, null);
                                        kancelaria.addZajazd(detZajazd);
                                        break;
                                }
                                break;
                                
                            case 7:
                                for(int i=0; i<poleZajazdov.length; i++){
                                    if(poleZajazdov[i]!=null){
                                        System.out.println((i+1)+". " + poleZajazdov[i].getInfo());
                                    }
                                }
                                System.out.println("Ktory zajazd chcete vymazat?");
                                int zajVym = sc.nextInt()-1;
                                
                                if(zajVym>=0 && zajVym<kancelaria.getPoleZajazdov().length && kancelaria.getPoleZajazdov()[zajVym]!=null){
                                    kancelaria.removeZajazd(kancelaria.getPoleZajazdov()[zajVym]);
                                }
                                else{
                                    System.out.println("Nepodarilo sa vymazat zajazd");
                                }
                                break;
                                
                            case 8:
                                kancelaria.writeKanc(kancelaria);
                                break;
                                
                            case 9:
                                File file = new File ("kancelaria doc.obj");
                                CestovnaKancelaria kanc;
                                if(file.exists()){
                                    kancelaria.read(file);
                                }
                                else{
                                    kancelaria.writeKanc(kancelaria);
                                }
                                break;
                        }
                    }
                    } else if(kto.equals("cestovatel") || kto.equals("c")){
                        boolean continueMenu =true;
                        while(continueMenu){
                            System.out.println("Menu");
                            System.out.println("1. Zobrazit destinacie");
                            System.out.println("2. Zobrazit zajazdy");
                            System.out.println("3. Vybrat destinaciu a zobrazit zajazdy podla vybranej destinicii");
                            System.out.println("4. Zvolit cenu a zobrazit zajazdy podla ceny");
                            System.out.println("5. Zvolit typ zajazdu a zobrazit zajazdy takeho typu");
                            System.out.println("6. Pozret moje rezervacie");
                            int volbaC=sc.nextInt();
                            switch(volbaC){
                                case 1:
                                    for(int i=0; i<poleDestinacii.length; i++){
                                        if(poleDestinacii[i]!=null){
                                        System.out.println((i+1)+". " + poleDestinacii[i].getInfo());}
                                    }
                                    break;
                                    
                                case 2:
                                    for(int i=0; i<poleZajazdov.length; i++){
                                        if(poleZajazdov[i] != null)
                                        System.out.println((i+1) + ". " + poleZajazdov[i].getInfo());
                                    }
                                    break;
                                    
                                case 3:   
                                    System.out.println("Zadaj cislo destinacii");
                                    int volbaCD = sc.nextInt()-1;
                                    
                                    if(volbaCD>=0 && volbaCD<poleDestinacii.length && poleDestinacii[volbaCD]!=null){
                                        Destinacia vybranaDest = poleDestinacii[volbaCD];
                                        
                                        Zajazd [] zajazDest = kancelaria.vyberZajazduPodlaDestinacii(vybranaDest);
                                        for(int i=0; i<zajazDest.length; i++){
                                            if(zajazDest[i]!=null){
                                                System.out.println((i+1) + ". " + zajazDest[i].getInfo());
                                            }
                                        }
                                        
                                        System.out.println("Chcete rezervovat nejaky zajazd z tychto?");
                                        
                                        String volba1 = sc.next();
                                        
                                        if(volba1.equals("ano")){
                                            System.out.println("Zadajte cislo zajazdu, ktory chcete rezervovat: ");
                                                int vybrZajRez = sc.nextInt()-1;
                                                
                                                if(vybrZajRez>=0 && vybrZajRez<zajazDest.length && zajazDest[vybrZajRez]!=null && zajazDest[vybrZajRez].getPocetVolnychMiest()!=0 && zajazDest[vybrZajRez].getRezervovany()==false){
                                                    Zajazd vybranyZajazd = zajazDest[vybrZajRez];
                                                    
                                                    System.out.println("Zadaj svoje meno: ");
                                                    String cestMeno = sc.next();
                                                    
                                                    System.out.println("Zadaj svoj email: ");
                                                    String cestMail = sc.next();
                                                    
                                                    System.out.println("Zadaj svoj telefon: ");
                                                    String cestTel = sc.next();
                                                    
                                                    System.out.println("Zadaj svoje id dokladu: ");
                                                    int cestID = sc.nextInt();
                                                    
                                                    System.out.println("Zadaj svoju krajinu: ");
                                                    String cestKraj = sc.next();
                                                    
                                                    System.out.println("Zadaj pocet jazykov, ktore poznas: ");
                                                    int cestPJaz = sc.nextInt();
                                                    
                                                    Cestovatel cest = new Cestovatel(cestMeno, cestMail, cestTel, cestID, cestKraj, cestPJaz);
                                                    for(int i=0; i<cest.getJazyky().length; i++){
                                                        System.out.println("Zadaj jazyk ktory poznas: ");
                                                        String cestJaz = sc.next();
                                                        if(cest.getJazyky()[i]==null){
                                                            cest.getJazyky()[i]=cestJaz;
                                                        }
                                                    }
                                                    
                                                    System.out.println("Zadaj pocet osob: ");
                                                    int rezPocetOs = sc.nextInt();
                                                    
                                                    System.out.println("Chcete zaplatit teraz?");
                                                    String zaplOdp = sc.next();
                                                    boolean zapl;
                                                    if(zaplOdp.equals("ano")){
                                                        zapl=true;
                                                    }
                                                    else{
                                                        zapl=false;
                                                    }
                                                    
                                                    Rezervacia rez = new Rezervacia (cest, rezPocetOs, vybranyZajazd, zapl);
                                                    kancelaria.addRezervacia(rez);
                                                    vybranyZajazd.setPocetVolnychMiestM(rezPocetOs);
                                                    System.out.println("Vasa rezervacia: " + rez.getInfo() + ". Platba: " + rez.getPlatba());
                                                }
                                                else{
                                                    System.out.println("Nepodarilo sa urobit rezervaciu");
                                                }
                                            }
                                            else{
                                                break;
                                            }
                                            
                                            break;                    
                                    }
                                    
                                    else {
                                        System.out.println("Neplatna volba destinacii");
                                    }
                                    break;
                                    
                                case 4:
                                    System.out.println("Zadaj cenu: ");
                                    int zadCen = sc.nextInt();
                                    
                                    Zajazd [] zajazdyCena = kancelaria.vyberZajazduPodlaCeny(zadCen);
                                    for(int i=0; i<zajazdyCena.length; i++){
                                        System.out.println((i+1) + ". " + zajazdyCena[i].getInfo());
                                    }
                                    
                                    System.out.println("Chcete rezervovat nejaky zajazd z tychto?");
                                    String odpoved = sc.next();
                                    
                                    if(odpoved.equals("ano")){
                                        System.out.println("Zadajte cislo zajazdu, ktory chcete rezervovat: ");
                                        int vybrZajCRez = sc.nextInt()-1;
                                        
                                        if(vybrZajCRez>=0 && vybrZajCRez<zajazdyCena.length && zajazdyCena[vybrZajCRez]!=null && zajazdyCena[vybrZajCRez].getPocetVolnychMiest()!=0 && zajazdyCena[vybrZajCRez].getRezervovany()==false){
                                            Zajazd vybranyZajazd = zajazdyCena[vybrZajCRez];
                                            
                                            System.out.println("Zadaj svoje meno: ");
                                            String cestMeno = sc.next();
                                            
                                            System.out.println("Zadaj svoj email: ");
                                            String cestMail = sc.next();
                                            
                                            System.out.println("Zadaj svoj telefon: ");
                                            String cestTel = sc.next();
                                            
                                            System.out.println("Zadaj svoje id dokladu: ");
                                            int cestID = sc.nextInt();
                                            
                                            System.out.println("Zadaj svoju krajinu: ");
                                            String cestKraj = sc.next();
                                            
                                            System.out.println("Zadaj pocet jazykov, ktore poznas: ");
                                            int cestPJaz = sc.nextInt();
                                            
                                            Cestovatel cest = new Cestovatel(cestMeno, cestMail, cestTel, cestID, cestKraj, cestPJaz);
                                            for(int i=0; i<cest.getJazyky().length; i++){
                                                System.out.println("Zadaj jazyk ktory poznas: ");
                                                String cestJaz = sc.next();
                                                if(cest.getJazyky()[i]==null){
                                                    cest.getJazyky()[i]=cestJaz;
                                                }
                                            }
                                            
                                            System.out.println("Zadaj pocet osob: ");
                                            int rezPocetOs = sc.nextInt();
                                            
                                            System.out.println("Chcete zaplatit teraz?");
                                            String zaplOdp = sc.next();
                                            boolean zapl;
                                            if(zaplOdp.equals("ano")){
                                                zapl=true;
                                            }
                                            else{
                                                zapl=false;
                                            }
                                            
                                            Rezervacia rez = new Rezervacia (cest, rezPocetOs, vybranyZajazd, zapl);
                                            kancelaria.addRezervacia(rez);
                                            vybranyZajazd.setPocetVolnychMiestM(rezPocetOs);
                                            System.out.println("Vasa rezervacia: " + rez.getInfo() + ". Platba: " + rez.getPlatba());
                                        }
                                        else{
                                            System.out.println("Nepodarilo sa urobit rezervaciu");
                                        }
                                    }
                                    else{
                                        break;
                                    }
                                    break;
                                    
                                case 5:
                                    System.out.println("Mozne typy zajazdov: ");
                                    System.out.println("1. Poznavaci");
                                    System.out.println("2. Relaxacny");
                                    System.out.println("3. Detsky");
                                    
                                    int volbaTyp = sc.nextInt();
                                    
                                    switch(volbaTyp){
                                        case 1:
                                            Zajazd [] pozZaj = kancelaria.poznavacieZajazdy();
                                            for(int i=0; i<pozZaj.length; i++){
                                                if(pozZaj[i]!=null){
                                                    System.out.println((i+1) + ". " + pozZaj[i].getInfo());
                                                }
                                            }
                                            
                                            System.out.println("Chcete rezervovat nejaky zajazd z tychto?");
                                            String odpovedTPZ = sc.next();
                                            
                                            if(odpovedTPZ.equals("ano")){
                                                System.out.println("Zadajte cislo zajazdu, ktory chcete rezervovat: ");
                                                int vybrZajTPRez = sc.nextInt()-1;
                                                
                                                if(vybrZajTPRez>=0 && vybrZajTPRez<pozZaj.length && pozZaj[vybrZajTPRez]!=null && pozZaj[vybrZajTPRez].getPocetVolnychMiest()!=0 && pozZaj[vybrZajTPRez].getRezervovany()==false){
                                                    Zajazd vybranyZajazd = pozZaj[vybrZajTPRez];
                                                    
                                                    System.out.println("Zadaj svoje meno: ");
                                                    String cestMeno = sc.next();
                                                    
                                                    System.out.println("Zadaj svoj email: ");
                                                    String cestMail = sc.next();
                                                    
                                                    System.out.println("Zadaj svoj telefon: ");
                                                    String cestTel = sc.next();
                                                    
                                                    System.out.println("Zadaj svoje id dokladu: ");
                                                    int cestID = sc.nextInt();
                                                    
                                                    System.out.println("Zadaj svoju krajinu: ");
                                                    String cestKraj = sc.next();
                                                    
                                                    System.out.println("Zadaj pocet jazykov, ktore poznas: ");
                                                    int cestPJaz = sc.nextInt();
                                                    
                                                    Cestovatel cest = new Cestovatel(cestMeno, cestMail, cestTel, cestID, cestKraj, cestPJaz);
                                                    for(int i=0; i<cest.getJazyky().length; i++){
                                                        System.out.println("Zadaj jazyk ktory poznas: ");
                                                        String cestJaz = sc.next();
                                                        if(cest.getJazyky()[i]==null){
                                                            cest.getJazyky()[i]=cestJaz;
                                                        }
                                                    }
                                                    
                                                    System.out.println("Zadaj pocet osob: ");
                                                    int rezPocetOs = sc.nextInt();
                                                    
                                                    System.out.println("Chcete zaplatit teraz?");
                                                    String zaplOdp = sc.next();
                                                    boolean zapl;
                                                    if(zaplOdp.equals("ano")){
                                                        zapl=true;
                                                    }
                                                    else{
                                                        zapl=false;
                                                    }
                                                    
                                                    Rezervacia rez = new Rezervacia (cest, rezPocetOs, vybranyZajazd, zapl);
                                                    kancelaria.addRezervacia(rez);
                                                    vybranyZajazd.setPocetVolnychMiestM(rezPocetOs);
                                                    System.out.println("Vasa rezervacia: " + rez.getInfo() + ". Platba: " + rez.getPlatba());
                                                }
                                                else{
                                                    System.out.println("Nepodarilo sa urobit rezervaciu");
                                                }
                                            }
                                            else{
                                                break;
                                            }
                                            break;
                                            
                                        case 2:
                                            Zajazd [] relZaj = kancelaria.relaxacneZajazdy();
                                            for(int i=0; i<relZaj.length; i++){
                                                if(relZaj[i]!=null){
                                                    System.out.println((i+1) + ". " + relZaj[i].getInfo());
                                                }
                                            }
                                            
                                            System.out.println("Chcete rezervovat nejaky zajazd z tychto?");
                                            String odpovedTRZ = sc.next();
                                            
                                            if(odpovedTRZ.equals("ano")){
                                                System.out.println("Zadajte cislo zajazdu, ktory chcete rezervovat: ");
                                                int vybrZajTRRez = sc.nextInt()-1;
                                                
                                                if(vybrZajTRRez>=0 && vybrZajTRRez<relZaj.length && relZaj[vybrZajTRRez]!=null && relZaj[vybrZajTRRez].getPocetVolnychMiest()!=0 && relZaj[vybrZajTRRez].getRezervovany()==false ){
                                                    Zajazd vybranyZajazd = relZaj[vybrZajTRRez];
                                                    
                                                    System.out.println("Zadaj svoje meno: ");
                                                    String cestMeno = sc.next();
                                                    
                                                    System.out.println("Zadaj svoj email: ");
                                                    String cestMail = sc.next();
                                                    
                                                    System.out.println("Zadaj svoj telefon: ");
                                                    String cestTel = sc.next();
                                                    
                                                    System.out.println("Zadaj svoje id dokladu: ");
                                                    int cestID = sc.nextInt();
                                                    
                                                    System.out.println("Zadaj svoju krajinu: ");
                                                    String cestKraj = sc.next();
                                                    
                                                    System.out.println("Zadaj pocet jazykov, ktore poznas: ");
                                                    int cestPJaz = sc.nextInt();
                                                    
                                                    Cestovatel cest = new Cestovatel(cestMeno, cestMail, cestTel, cestID, cestKraj, cestPJaz);
                                                    for(int i=0; i<cest.getJazyky().length; i++){
                                                        System.out.println("Zadaj jazyk ktory poznas: ");
                                                        String cestJaz = sc.next();
                                                        if(cest.getJazyky()[i]==null){
                                                            cest.getJazyky()[i]=cestJaz;
                                                        }
                                                    }
                                                    
                                                    System.out.println("Zadaj pocet osob: ");
                                                    int rezPocetOs = sc.nextInt();
                                                    
                                                    System.out.println("Chcete zaplatit teraz?");
                                                    String zaplOdp = sc.next();
                                                    boolean zapl;
                                                    if(zaplOdp.equals("ano")){
                                                        zapl=true;
                                                    }
                                                    else{
                                                        zapl=false;
                                                    }
                                                    
                                                    Rezervacia rez = new Rezervacia (cest, rezPocetOs, vybranyZajazd, zapl);
                                                    kancelaria.addRezervacia(rez);
                                                    vybranyZajazd.setPocetVolnychMiestM(rezPocetOs);
                                                    System.out.println("Vasa rezervacia: " + rez.getInfo() + ". Platba: " + rez.getPlatba());
                            
                                                    break;
                                                }
                                                else{
                                                    System.out.println("Nepodarilo sa urobit rezervaciu");
                                                }
                                            }
                                            else{
                                                break;
                                            }
                                            break;
                                            
                                        case 3:
                                            Zajazd [] detsZaj = kancelaria.detskeZajazdy();
                                            for(int i=0; i<detsZaj.length; i++){
                                                if(detsZaj[i]!=null){
                                                    System.out.println((i+1) + ". " + detsZaj[i].getInfo());
                                                }
                                            }
                                            
                                            System.out.println("Chcete rezervovat nejaky zajazd z tychto?");
                                            String odpovedTDZ = sc.next();
                                            
                                            if(odpovedTDZ.equals("ano")){
                                                System.out.println("Zadajte cislo zajazdu, ktory chcete rezervovat: ");
                                                int vybrZajTDRez = sc.nextInt()-1;
                                                
                                                if(vybrZajTDRez>=0 && vybrZajTDRez<detsZaj.length && detsZaj[vybrZajTDRez]!=null && detsZaj[vybrZajTDRez].getPocetVolnychMiest()!=0 && detsZaj[vybrZajTDRez].getRezervovany()==false ){
                                                    Zajazd vybranyZajazd = detsZaj[vybrZajTDRez];
                                                    
                                                    System.out.println("Zadaj svoje meno: ");
                                                    String cestMeno = sc.next();
                                                    
                                                    System.out.println("Zadaj svoj email: ");
                                                    String cestMail = sc.next();
                                                    
                                                    System.out.println("Zadaj svoj telefon: ");
                                                    String cestTel = sc.next();
                                                    
                                                    System.out.println("Zadaj svoje id dokladu: ");
                                                    int cestID = sc.nextInt();
                                                    
                                                    System.out.println("Zadaj svoju krajinu: ");
                                                    String cestKraj = sc.next();
                                                    
                                                    System.out.println("Zadaj pocet jazykov, ktore poznas: ");
                                                    int cestPJaz = sc.nextInt();
                                                    
                                                    Cestovatel cest = new Cestovatel(cestMeno, cestMail, cestTel, cestID, cestKraj, cestPJaz);
                                                    for(int i=0; i<cest.getJazyky().length; i++){
                                                        System.out.println("Zadaj jazyk ktory poznas: ");
                                                        String cestJaz = sc.next();
                                                        if(cest.getJazyky()[i]==null){
                                                            cest.getJazyky()[i]=cestJaz;
                                                        }
                                                    }
                                                    
                                                    System.out.println("Zadaj pocet osob: ");
                                                    int rezPocetOs = sc.nextInt();
                                                    
                                                    System.out.println("Chcete zaplatit teraz?");
                                                    String zaplOdp = sc.next();
                                                    boolean zapl;
                                                    if(zaplOdp.equals("ano")){
                                                        zapl=true;
                                                    }
                                                    else{
                                                        zapl=false;
                                                    }
                                                    
                                                    Rezervacia rez = new Rezervacia (cest, rezPocetOs, vybranyZajazd, zapl);
                                                    kancelaria.addRezervacia(rez);
                                                    vybranyZajazd.setPocetVolnychMiestM(rezPocetOs);
                                                    System.out.println("Vasa rezervacia: " + rez.getInfo() + ". Platba: " + rez.getPlatba());
                            
                                                    break;
                                                }
                                                else{
                                                    System.out.println("Nepodarilo sa urobit rezervaciu");
                                                }
                                            }
                                            else{
                                                break;
                                            }
                                            break;
                                    }
                                    break;
                                
                                case 6:
                                    Rezervacia [] rezervacie = kancelaria.getPoleRezervacii();
                                    for(int i=0; i<rezervacie.length; i++){
                                        if(rezervacie[i]!=null){
                                            System.out.println((i+1) + ". " + rezervacie[i].getInfo() + ". Platba: " + rezervacie[i].getPlatba());
                                        }
                                    }
                                    
                                    System.out.println("1. Stiahnut zoznam rezervacii");
                                    System.out.println("2. Pridat rezervaciu");
                                    System.out.println("3. Zrusit rezervaciu");
                                    System.out.println("4. Zaplatit rezervaciu");
                                    
                                    int volbaPreRez = sc.nextInt();
                                    
                                    switch(volbaPreRez){
                                        case 1:
                                            kancelaria.writeRez(rezervacie);
                                            break;
                                            
                                        case 2:
                                            break;
                                            
                                        case 3:
                                            System.out.println("Ktoru rezervaciu chcete zrusit?");
                                            
                                            int ciRez = sc.nextInt()-1;
                                            if(ciRez>=0 && ciRez<rezervacie.length && rezervacie[ciRez]!=null){
                                                rezervacie[ciRez]=null;
                                                Zajazd rezZaj = rezervacie[ciRez].getVybrzajazd();
                                                rezZaj.setPocetVolnychMiestM(rezervacie[ciRez].getPocetOsob());
                                            }
                                            else{
                                                System.out.println("Nespravna volba rezervacie");
                                            }
                                            break;
                                            
                                        case 4:
                                            System.out.println("Za ktoru rezervaciu chcete zaplatit?");
                                            int vyberRezZap = sc.nextInt();
                                            
                                            if(vyberRezZap>=0 && vyberRezZap<rezervacie.length && rezervacie[vyberRezZap]!=null){
                                                
                                                if(true){
                                                    rezervacie[vyberRezZap].zaplatit();
                                                }
                                                else{
                                                    System.out.println("Rezervacia uz bola zaplatena");
                                                }
                                            }
                                    }
                                    break;
                                }
                    } 
                }
                else{
                        System.out.println("Neznama osoba");
                }
                } 
                else if (zacatok.equals("end")){
                        System.out.println("Program sa ukončuje.");
                        break;
                }
            }
            catch (Exception e) {
                 if (e instanceof java.util.NoSuchElementException) {
                    continue;
                } else {
                    System.out.println("Nastala chyba: " + e.getMessage());
                }
            }
        } 
        sc.close();
    }
}
