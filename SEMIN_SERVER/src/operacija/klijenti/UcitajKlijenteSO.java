/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.klijenti;

import domen.Klijent;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author LC230822
 */
public class UcitajKlijenteSO extends ApstraktnaGenerickaOperacija {

    List<Klijent> klijenti;
    
    @Override
    protected void preduslovi(Object param) throws Exception {
       //
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        klijenti = broker.getAll(new Klijent(), " k JOIN mesto m ON k.mesto = m.idMesto");   //(Klijent) param
    }

    
    
    
    public List<Klijent> getKlijenti() {
        return klijenti;
    }
    
    
    
    
}
