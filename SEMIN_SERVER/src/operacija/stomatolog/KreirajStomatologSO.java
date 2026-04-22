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
public class KreirajStomatologSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof Stomatolog)){
            throw new Exception("Sistem ne može da zapamti stomatologa."); 
        }
        Stomatolog s = (Stomatolog) param;
        
        if(s.getIme() == null || s.getPrezime()== null || s.getKorisnickoIme()==null || s.getSifra()==null ){
            throw new Exception("Sistem ne može da zapamti stomatologa."); 
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((Stomatolog) param);
    }
    
}
