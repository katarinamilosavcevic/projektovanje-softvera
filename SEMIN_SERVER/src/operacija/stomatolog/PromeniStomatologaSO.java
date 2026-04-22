/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.stomatolog;

import domen.Stomatolog;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author LC230822
 */
public class PromeniStomatologaSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof Stomatolog)){
            throw new Exception("Sistem ne može da promeni stomatologa.");
        }
        Stomatolog s = (Stomatolog) param;
        if(s.getIme() == null || s.getIme().isEmpty()){
            throw new Exception("Sistem ne može da promeni stomatologa, greška pri unosu imena."); 
        }
        if(s.getPrezime() == null || s.getPrezime().isEmpty()){
            throw new Exception("Sistem ne može da promeni stomatologa, greška pri unosu prezimena."); 
        }
        if(s.getKorisnickoIme() == null || s.getKorisnickoIme().isEmpty()){
            throw new Exception("Sistem ne može da promeni stomatologa, greška pri unosu korisničkog imena."); 
        }
            
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
       broker.edit((Stomatolog) param);
    }
    
}
