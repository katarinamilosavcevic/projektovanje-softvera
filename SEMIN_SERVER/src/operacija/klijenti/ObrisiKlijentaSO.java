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
public class ObrisiKlijentaSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
       if(param==null || !(param instanceof Klijent)){
           throw new Exception("Sistem ne može da obriše klijenta."); 
       }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
       broker.delete((Klijent) param);
    }
    
}
