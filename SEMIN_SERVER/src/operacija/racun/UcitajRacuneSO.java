/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.racun;

import domen.Racun;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author LC230822
 */
public class UcitajRacuneSO extends ApstraktnaGenerickaOperacija {
    
    List<Racun> racuni;

    @Override
    protected void preduslovi(Object param) throws Exception {
        //
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        racuni = broker.getAll(new Racun(), " r JOIN stomatolog s ON r.stomatolog = s.idStomatolog JOIN klijent k ON r.klijent = k.idKlijent JOIN mesto m ON k.mesto = m.idMesto");    
    }

    public List<Racun> getRacuni() {
        return racuni;
    }
    
    
}
