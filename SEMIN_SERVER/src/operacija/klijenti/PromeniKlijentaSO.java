/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.klijenti;

import domen.Klijent;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author LC230822
 */
public class PromeniKlijentaSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
       if(param==null || !(param instanceof Klijent)){
           throw new Exception("Sistem ne može da promeni klijenta."); 
       } 
       
       Klijent k = (Klijent) param;
       
       if(k.getImePrezime() == null || k.getImePrezime().isEmpty()){
           throw new Exception("Sistem ne može da promeni klijenta, greška pri unosu ime prezime."); 
       }
       if(k.getEmail() == null || !(k.getEmail().contains("@"))){                                                                     // sadrzi @  ?
           throw new Exception("Sistem ne može da promeni klijenta, greška pri unosu email."); 
       }
       if(k.getDatumRodjenja() == null){
           throw new Exception("Sistem ne može da promeni klijenta, greška pri unosu datuma."); 
       } }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.edit((Klijent)param);
    }
    
}
