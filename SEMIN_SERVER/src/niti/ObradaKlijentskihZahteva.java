/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import domen.Klijent;
import domen.Mesto;
import domen.Racun;
import domen.StavkaRacuna;
import domen.Stomatolog;
import domen.StrSprema;
import domen.Usluga;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.Odgovor;
import static komunikacija.Operacija.UCITAJ_KLIJENTE;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;

/**
 *
 * @author LC230822
 */
public class ObradaKlijentskihZahteva extends Thread {
    
    Socket socket;
    Posiljalac posiljalac; //sender
    Primalac primalac;     //receiver
    boolean kraj = false;
    
    
    public ObradaKlijentskihZahteva(Socket socket) {
        this.socket = socket;
        posiljalac = new Posiljalac(socket);
        primalac = new Primalac(socket);
    }

   
    
    @Override
    public void run() {
        while (!kraj) {
            try {
                Zahtev zahtev = (Zahtev) primalac.primi();
                Odgovor odgovor = new Odgovor();

                switch (zahtev.getOperacija()) {
                    case LOGIN:
                        Stomatolog s = (Stomatolog) zahtev.getParametar();
                        s = controller.Controller.getInstance().login(s);
                        odgovor.setOdgovor(s);
                        break;
                    case UCITAJ_KLIJENTE:
                        List<Klijent> klijenti = controller.Controller.getInstance().ucitajListuKlijenata();
                        odgovor.setOdgovor(klijenti);
                        break;
                    case OBRISI_KLIJENTA:
                        try{
                            Klijent k = (Klijent) zahtev.getParametar();
                            controller.Controller.getInstance().obrisiKlijenta(k);
                            odgovor.setOdgovor(null);
                        }catch(Exception e){
                            odgovor.setOdgovor(e);
                        }
                        break;
                    
                    case UCITAJ_RACUNE:
                        List<Racun> racuni = controller.Controller.getInstance().ucitajListuRacuna();
                        odgovor.setOdgovor(racuni);
                        break;
                    case UCITAJ_STAVKE:
                        List<StavkaRacuna> stavke = controller.Controller.getInstance().ucitajListuStavki((int) zahtev.getParametar());
                        odgovor.setOdgovor(stavke);
                        break;
                    case KREIRAJ_KLIJENTA:
                        Klijent k = (Klijent) zahtev.getParametar();
                        controller.Controller.getInstance().kreirajKlijenta(k);
                        odgovor.setOdgovor(null);
                        break;
                    case PROMENI_KLIJENTA:
                        Klijent klijent = (Klijent) zahtev.getParametar();
                        controller.Controller.getInstance().promeniKlijenta(klijent);
                        odgovor.setOdgovor(null);
                        break;
                    case UCITAJ_MESTA:
                        List<Mesto> mesta = controller.Controller.getInstance().ucitajListuMesta();
                        odgovor.setOdgovor(mesta);
                        break;
                    case KREIRAJ_MESTO:
                        Mesto m = (Mesto) zahtev.getParametar();
                        controller.Controller.getInstance().kreirajMesto(m);
                        odgovor.setOdgovor(null);
                        break;
                    case UBACI_SS:
                        StrSprema ss = (StrSprema) zahtev.getParametar();
                        controller.Controller.getInstance().ubaciSS(ss);
                        odgovor.setOdgovor(null);
                        break;
                    case UCITAJ_USLUGE:
                        List<Usluga> usluge = controller.Controller.getInstance().ucitajListuUsluga();
                        odgovor.setOdgovor(usluge);
                        break;
                    case KREIRAJ_RACUN:
                        Racun r = (Racun) zahtev.getParametar();
                        controller.Controller.getInstance().kreirajRacun(r);
                        odgovor.setOdgovor(null);
                        break;
                    case PROMENI_RACUN:
                        Racun ra = (Racun) zahtev.getParametar();
                        controller.Controller.getInstance().promeniRacun(ra);
                        odgovor.setOdgovor(null);
                        break;
                    case KREIRAJ_STOMATOLOG:
                        Stomatolog st = (Stomatolog) zahtev.getParametar();
                        controller.Controller.getInstance().kreirajStomatolog(st);
                        odgovor.setOdgovor(null);
                        break;
                    case UCITAJ_STOMATOLOG:
                        List<Stomatolog> sviSt = controller.Controller.getInstance().ucitajListuStomatologa();
                        odgovor.setOdgovor(sviSt);
                        break;
                    case OBRISI_STOMATOLOGA:
                        try{
                            Stomatolog sto = (Stomatolog) zahtev.getParametar();
                            controller.Controller.getInstance().obrisiStomatologa(sto);
                            odgovor.setOdgovor(null);
                        }catch(Exception e){
                            odgovor.setOdgovor(e);
                        }
                        break;  
                    case PROMENI_STOMATOLOGA:
                        Stomatolog stom = (Stomatolog) zahtev.getParametar();
                        controller.Controller.getInstance().promeniStomatologa(stom);
                        odgovor.setOdgovor(null);
                        break;
                    case KREIRAJ_USLUGU:
                        Usluga u = (Usluga) zahtev.getParametar();
                        controller.Controller.getInstance().kreirajUslugu(u);
                        odgovor.setOdgovor(null);
                        break;
                    case PROMENI_USLUGU:
                        Usluga us = (Usluga) zahtev.getParametar();
                        controller.Controller.getInstance().promeniUslugu(us);
                        odgovor.setOdgovor(null);
                        break;
                    case OBRISI_USLUGU:
                        try{
                            Usluga usl = (Usluga) zahtev.getParametar();
                            controller.Controller.getInstance().obrisiUslugu(usl);
                            odgovor.setOdgovor(null);
                        }catch(Exception e){
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case PROMENI_MESTO:
                        Mesto me = (Mesto) zahtev.getParametar();
                        controller.Controller.getInstance().promeniMesto(me);
                        odgovor.setOdgovor(null);
                        break;
                    case OBRISI_MESTO:
                        try{
                            Mesto mesto = (Mesto) zahtev.getParametar();
                            controller.Controller.getInstance().obrisiMesto(mesto);
                            odgovor.setOdgovor(null);
                        }catch(Exception e){
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case UCITAJ_STRSPREME:
                        List<StrSprema> lista = controller.Controller.getInstance().ucitajListuStrSprema();
                        odgovor.setOdgovor(lista);
                        break;
                    case OBRISI_STRSPREMU:
                        try{
                            StrSprema sts = (StrSprema) zahtev.getParametar();
                            controller.Controller.getInstance().obrisiStrSpremu(sts);
                            odgovor.setOdgovor(null);
                        }catch(Exception e){
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case PROMENI_STRSPREMU:
                        StrSprema strsprema = (StrSprema) zahtev.getParametar();
                        controller.Controller.getInstance().promeniStrSpremu(strsprema);
                        odgovor.setOdgovor(null);
                        break;
                    default:
                        System.out.println("Greska, ne postoji ta operacija.");
                }

                posiljalac.posalji(odgovor);
            } catch (Exception ex) {
                Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    
    public void prekini(){
        kraj = true;
        try {
            socket.close();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
        interrupt();
    }
    
}
