/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.usluga;

import domen.Usluga;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author LC230822
 */
public class KreirajUslugaSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param== null || !(param instanceof Usluga)){
            throw new Exception("Sistem ne može da zapamti uslugu."); 
        }
        
        Usluga u = (Usluga) param;
        if(u.getNaziv() == null || u.getCena() < 0 ){
            throw new Exception("Sistem ne može da zapamti uslugu."); 
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((Usluga) param);
    }
    
}
