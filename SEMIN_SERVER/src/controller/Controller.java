/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Klijent;
import domen.Mesto;
import domen.Racun;
import domen.StavkaRacuna;
import domen.Stomatolog;
import domen.StrSprema;
import domen.Usluga;
import java.util.List;
import operacija.klijenti.KreirajKlijentaSO;
import operacija.klijenti.ObrisiKlijentaSO;
import operacija.klijenti.PromeniKlijentaSO;
import operacija.login.LoginOperacija;
import operacija.klijenti.UcitajKlijenteSO;
import operacija.mesto.KreirajMestoSO;
import operacija.mesto.ObrisiMestoSO;
import operacija.mesto.PromeniMestoSO;
import operacija.mesto.UcitajMestaSO;
import operacija.racun.KreirajRacunSO;
import operacija.racun.PromeniRacunSO;
import operacija.racun.UcitajRacuneSO;
import operacija.racun.UcitajRacune;
import operacija.stomatolog.KreirajStomatologSO;
import operacija.stomatolog.ObrisiStomatologaSO;
import operacija.stomatolog.PromeniStomatologaSO;
import operacija.stomatolog.UcitajStomatologeSO;
import operacija.strsprema.ObrisiStrSpremuSO;
import operacija.strsprema.PromeniStrSpremaSO;
import operacija.strsprema.UbaciStrSpremaSO;
import operacija.strsprema.UcitajStrSpremaSO;
import operacija.usluga.KreirajUslugaSO;
import operacija.usluga.ObrisiUsluguSO;
import operacija.usluga.PromeniUsluguSO;
import operacija.usluga.UcitajUslugeSO;


/**
 *
 * @author LC230822
 */
public class Controller {
    
    private static Controller instance;

    private Controller() {
    }
    
    public static Controller getInstance(){
        if(instance == null){
            instance = new Controller();
        }
        
        return instance;
    }

    public Stomatolog login(Stomatolog s) throws Exception {
        LoginOperacija login = new LoginOperacija();
        login.izvrsi(s, null);
        //System.out.println("Klasa Controller login: "+login.getStomatolog());
        return login.getStomatolog();
    }

    public List<Klijent> ucitajListuKlijenata() throws Exception {
        UcitajKlijenteSO ucitajKlijenteSO = new UcitajKlijenteSO();
        ucitajKlijenteSO.izvrsi(null, null);
        return ucitajKlijenteSO.getKlijenti();
    }

    public void obrisiKlijenta(Klijent k) throws Exception {
        ObrisiKlijentaSO obrisiKlijenta = new ObrisiKlijentaSO();
        obrisiKlijenta.izvrsi(k, null);
    }

    

    public List<Racun> ucitajListuRacuna() throws Exception {
        UcitajRacuneSO ucitajRacuneSO = new UcitajRacuneSO();
        ucitajRacuneSO.izvrsi(null, null);
        return ucitajRacuneSO.getRacuni();
        
    }

    
    public List<StavkaRacuna> ucitajListuStavki(int id) throws Exception {
        UcitajRacune operacija = new UcitajRacune();
        operacija.izvrsi(id, null);
        return operacija.getStavke();
    }

    public void kreirajKlijenta(Klijent k) throws Exception {
        KreirajKlijentaSO kreirajKlijentaSO = new KreirajKlijentaSO();
        kreirajKlijentaSO.izvrsi(k, null);
    }

    public void promeniKlijenta(Klijent klijent) throws Exception {
        PromeniKlijentaSO promeniKSO = new PromeniKlijentaSO();
        promeniKSO.izvrsi(klijent, null);     
    }

    public List<Mesto> ucitajListuMesta() throws Exception {
        UcitajMestaSO ucitajMestaSO = new UcitajMestaSO();
        ucitajMestaSO.izvrsi(null, null);
        return ucitajMestaSO.getMesta();
    
    }

    public void kreirajMesto(Mesto m) throws Exception {
        KreirajMestoSO kreirajMestoSO = new KreirajMestoSO();
        kreirajMestoSO.izvrsi(m, null);
    }

    public void ubaciSS(StrSprema ss) throws Exception {
        UbaciStrSpremaSO ubaciSO = new UbaciStrSpremaSO();
        ubaciSO.izvrsi(ss, null);
    }

    public List<Usluga> ucitajListuUsluga() throws Exception {
        UcitajUslugeSO ucitajUslugeSO = new UcitajUslugeSO();
        ucitajUslugeSO.izvrsi(null, null);
        return ucitajUslugeSO.getUsluge();
    }

    public void kreirajRacun(Racun r) throws Exception {
        KreirajRacunSO kreirajRacunSO = new KreirajRacunSO();
        kreirajRacunSO.izvrsi(r, null);
    }

    public void promeniRacun(Racun ra) throws Exception {
        PromeniRacunSO promeniRacunSO = new PromeniRacunSO();
        promeniRacunSO.izvrsi(ra, null);
    }

    public void kreirajStomatolog(Stomatolog s)throws Exception {
        KreirajStomatologSO kreirajStomatologSO = new KreirajStomatologSO();
        kreirajStomatologSO.izvrsi(s, null);
    }

    public List<Stomatolog> ucitajListuStomatologa() throws Exception {
        UcitajStomatologeSO ucitajStomatologeSO = new UcitajStomatologeSO();
        ucitajStomatologeSO.izvrsi(null, null);
        return ucitajStomatologeSO.getLista();
    }

    public void obrisiStomatologa(Stomatolog sto) throws Exception {
       ObrisiStomatologaSO obrisiStomatologa = new ObrisiStomatologaSO();
       obrisiStomatologa.izvrsi(sto, null);
    }

    public void promeniStomatologa(Stomatolog stom) throws Exception {
        PromeniStomatologaSO promeniSSO = new PromeniStomatologaSO();
        promeniSSO.izvrsi(stom, null);  
    }

    public void kreirajUslugu(Usluga u) throws Exception {
        KreirajUslugaSO kreirajUSO = new KreirajUslugaSO();
        kreirajUSO.izvrsi(u, null);
    }

    public void promeniUslugu(Usluga us) throws Exception {
        PromeniUsluguSO promeniUSO = new PromeniUsluguSO();
        promeniUSO.izvrsi(us, null);
                
    }

    public void obrisiUslugu(Usluga usl) throws Exception {
        ObrisiUsluguSO obrisiUSO = new ObrisiUsluguSO();
        obrisiUSO.izvrsi(usl, null);
                
    }

    public void promeniMesto(Mesto me) throws Exception {
        PromeniMestoSO promeniMSO = new PromeniMestoSO();
        promeniMSO.izvrsi(me, null);
    }

    public void obrisiMesto(Mesto mesto) throws Exception {
        ObrisiMestoSO obrisiMSO = new ObrisiMestoSO();
        obrisiMSO.izvrsi(mesto, null);
    }

    public List<StrSprema> ucitajListuStrSprema() throws Exception {
        UcitajStrSpremaSO ucitajSS = new UcitajStrSpremaSO();
        ucitajSS.izvrsi(null, null);
        return ucitajSS.getLista();
    }

    public void obrisiStrSpremu(StrSprema sts) throws Exception {
        ObrisiStrSpremuSO obrisiSS = new ObrisiStrSpremuSO();
        obrisiSS.izvrsi(sts, null);
    }

   public void promeniStrSpremu(StrSprema ss) throws Exception{
       PromeniStrSpremaSO promeniSS = new PromeniStrSpremaSO();
       promeniSS.izvrsi(ss, null);
   }

}
