/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import domen.Klijent;
import domen.Mesto;
import domen.Racun;
import domen.StavkaRacuna;
import domen.Stomatolog;
import domen.StrSprema;
import domen.Usluga;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;


/**
 *
 * @author LC230822
 */
public class Komunikacija {
    
    private Socket soket;
    private static Komunikacija instance;
    private Posiljalac posiljalac;
    private Primalac primalac;

    private Komunikacija() {
    }
    
    public static Komunikacija getInstance(){
        if(instance == null){
            instance = new Komunikacija();
        }
        
        return instance;
    }
    
    
    public void konekcija(){
        try {
            soket = new Socket("localhost", 9000);
            posiljalac = new Posiljalac(soket);
            primalac = new Primalac(soket);
        } catch (IOException ex) {
            System.out.println("Server nije povezan. "+ex);
        }
    }

    public Stomatolog login(String korisnickoIme, String sifra) {
        Stomatolog s = new Stomatolog(0, null, null, korisnickoIme, sifra);
        Zahtev z = new Zahtev(Operacija.LOGIN, s);
        
        posiljalac.posalji(z);
        Odgovor odg = (Odgovor) primalac.primi();
        s = (Stomatolog) odg.getOdgovor();
        return s;
    }

    public List<Klijent> ucitajListuKlijenata() {
        Zahtev z = new Zahtev(Operacija.UCITAJ_KLIJENTE, null);
        List<Klijent> klijenti = new ArrayList<>();
        
        posiljalac.posalji(z);
        Odgovor odg = (Odgovor) primalac.primi();
        klijenti = (List<Klijent>) odg.getOdgovor();
        
        return klijenti;
    }

    public void obrisiKlijenta(Klijent k) throws Exception {
        Zahtev z = new Zahtev(Operacija.OBRISI_KLIJENTA, k);
        
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je obrisao klijenta.");
        }else{
            System.out.println("Sistem ne može da obriše klijenta.");
            ((Exception) odg.getOdgovor()).printStackTrace();
            throw new Exception("GREŠKA.");
        }
    }

    public void kreirajUslugu(Usluga u) {
        Zahtev z = new Zahtev(Operacija.KREIRAJ_USLUGU, u);
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je kreirao uslugu.");
        }else{
            System.out.println("Sistem ne može da kreira uslugu.");
        }
    }

    public List<Racun> ucitajListuRacuna() {
       
        Zahtev z = new Zahtev(Operacija.UCITAJ_RACUNE, null);
        List<Racun> racuni = new ArrayList<>();
        
        posiljalac.posalji(z);
        Odgovor odg = (Odgovor) primalac.primi();
        racuni = (List<Racun>) odg.getOdgovor();
        
        return racuni;
    }

    public List<StavkaRacuna> ucitajListuStavki(int idRacun) {
       
        Zahtev z = new Zahtev(Operacija.UCITAJ_STAVKE, idRacun);
        List<StavkaRacuna> stavke = new ArrayList<>();
        
        posiljalac.posalji(z);
        Odgovor odg = (Odgovor) primalac.primi();
        stavke = (List<StavkaRacuna>) odg.getOdgovor();
        
        return stavke;
    }

    public void kreirajKlijenta(Klijent k) {
        Zahtev z = new Zahtev(Operacija.KREIRAJ_KLIJENTA, k);
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        
        if(odg.getOdgovor() == null){
            JOptionPane.showMessageDialog(null, "Sistem je kreirao klijenta", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
            
        }else{
            JOptionPane.showMessageDialog(null, "Sistem ne može da kreira klijenta", "GREŠKA", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void promeniKlijenta(Klijent k) {
        Zahtev z = new Zahtev(Operacija.PROMENI_KLIJENTA, k);
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je zapamtio klijenta.");   
            
        }else{
            System.out.println("Sistem ne može da zapamti klijenta.");
        }
    }

    public List<Mesto> ucitajListuMesta() {
       
        Zahtev z = new Zahtev(Operacija.UCITAJ_MESTA,null );
        List<Mesto> mesta = new ArrayList<>();
        
        posiljalac.posalji(z);
        Odgovor odg = (Odgovor) primalac.primi();
        mesta = (List<Mesto>) odg.getOdgovor();
        
        return mesta;
        
        
    }

    public void kreirajMesto(Mesto m) {
        Zahtev z = new Zahtev(Operacija.KREIRAJ_MESTO, m);
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je zapamtio mesto.");   
        }else{
            System.out.println("Sistem ne može da zapamti mesto.");
        }
    }

    public void ubaciStrSpremu(StrSprema ss) {
        Zahtev z = new Zahtev(Operacija.UBACI_SS, ss);
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je zapamtio strucnu spremu.");   
        }else{
            System.out.println("Sistem ne može da zapamti strucnu spremu.");
        }
        
    }

    public List<Usluga> ucitajListuUsluga() {
        Zahtev z = new Zahtev(Operacija.UCITAJ_USLUGE, null);
        List<Usluga> usluge = new ArrayList<>();
        
        posiljalac.posalji(z);
        Odgovor odg = (Odgovor) primalac.primi();
        usluge = (List<Usluga>) odg.getOdgovor();
        
        return usluge;
        
        
    }

    public void kreirajRacun(Racun r) {
        Zahtev z = new Zahtev(Operacija.KREIRAJ_RACUN, r);
        posiljalac.posalji(z);

        Odgovor odg = (Odgovor) primalac.primi();

        if (odg.getOdgovor() == null) {
            JOptionPane.showMessageDialog(null, "Sistem je kreirao račun", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE); 
        } else {
            JOptionPane.showMessageDialog(null, "Sistem ne može da kreira račun", "GREŠKA", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void promeniRacun(Racun r) {
        Zahtev z = new Zahtev(Operacija.PROMENI_RACUN, r);
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je zapamtio racun.");   
            
        }else{
            JOptionPane.showMessageDialog(null, "Sistem ne može da zapamti račun", "GREŠKA", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void kreirajStomatologa(Stomatolog s) {
        Zahtev z = new Zahtev(Operacija.KREIRAJ_STOMATOLOG, s);
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je kreirao stomatologa.");
        }else{
            JOptionPane.showMessageDialog(null, "Sistem ne može da kreira stomatologa", "GREŠKA", JOptionPane.ERROR_MESSAGE);
        }
    }

    public List<Stomatolog> ucitajListuStomatologa() {
        Zahtev z = new Zahtev(Operacija.UCITAJ_STOMATOLOG, null);
        List<Stomatolog> sviSt = new ArrayList<>();
        
        posiljalac.posalji(z);
        Odgovor odg = (Odgovor) primalac.primi();
        sviSt = (List<Stomatolog>) odg.getOdgovor();
        
        return sviSt;
    }

    public void obrisiStomatologa(Stomatolog s) throws Exception {
        Zahtev z = new Zahtev(Operacija.OBRISI_STOMATOLOGA, s);
        
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je obrisao stomatologa.");
        }else{
            System.out.println("Sistem ne može da obriše stomatologa.");
            ((Exception) odg.getOdgovor()).printStackTrace();
            throw new Exception("GREŠKA.");
        }
    }

    public void promeniStomatologa(Stomatolog s) {
        Zahtev z = new Zahtev(Operacija.PROMENI_STOMATOLOGA, s);
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je zapamtio stomatologa.");   
            
        }else{
            System.out.println("Sistem ne može da zapamti stomatologa.");
        }
    }

    public void promeniUslugu(Usluga u) {
        Zahtev z = new Zahtev(Operacija.PROMENI_USLUGU, u);
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je zapamtio uslugu.");   
            
        }else{
            System.out.println("Sistem ne može da zapamti uslugu.");
        }
    }

    public void obrisiUslugu(Usluga u) throws Exception {
       Zahtev z = new Zahtev(Operacija.OBRISI_USLUGU, u);
        
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je obrisao uslugu.");
        }else{
            System.out.println("Sistem ne može da obriše uslugu.");
            ((Exception) odg.getOdgovor()).printStackTrace();
            throw new Exception("GREŠKA.");
        }
    }

    public void promeniMesto(Mesto m) {
        Zahtev z = new Zahtev(Operacija.PROMENI_MESTO, m);
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je zapamtio mesto.");   
            
        }else{
            System.out.println("Sistem ne može da zapamti mesto.");
        }
    }

    public void obrisiMesto(Mesto m) throws Exception {
        Zahtev z = new Zahtev(Operacija.OBRISI_MESTO, m);
        
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je obrisao mesto.");
        }else{
            System.out.println("Sistem ne može da obriše mesto.");
            ((Exception) odg.getOdgovor()).printStackTrace();
            throw new Exception("GREŠKA.");
        }
    }

    public List<StrSprema> ucitajListuStrSprema() {
        Zahtev z = new Zahtev(Operacija.UCITAJ_STRSPREME, null);
        List<StrSprema> lista = new ArrayList<>();
        
        posiljalac.posalji(z);
        Odgovor odg = (Odgovor) primalac.primi();
        lista = (List<StrSprema>) odg.getOdgovor();
        
        return lista;
    }

    public void obrisiStrSpremu(StrSprema ss) throws Exception {
        Zahtev z = new Zahtev(Operacija.OBRISI_STRSPREMU, ss);
        
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je obrisao strucnu spremu.");
        }else{
            System.out.println("Sistem ne može da obriše strucnu spremu.");
            ((Exception) odg.getOdgovor()).printStackTrace();
            throw new Exception("GREŠKA.");
        }
    }

    public void promeniStrSpremu(StrSprema ss) {
        Zahtev z = new Zahtev(Operacija.PROMENI_STRSPREMU, ss);
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        
        if(odg.getOdgovor() == null){
            System.out.println("Sistem je zapamtio strucnu spremu.");   
            
        }else{
            System.out.println("Sistem ne može da zapamti strucnu spremu.");
        }
    }

    

    
    
}
