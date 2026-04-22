/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.racun;


import domen.StavkaRacuna;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author LC230822
 */
public class UcitajRacune extends ApstraktnaGenerickaOperacija {
    
    List<StavkaRacuna> stavke;

    @Override
    protected void preduslovi(Object param) throws Exception {
        //
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        String uslov = " JOIN USLUGA ON usluga.idUsluga=stavkaracuna.usluga WHERE RACUN= " +(int)param +" ";                             
        stavke = broker.getAll(new StavkaRacuna(), uslov);
    }

    public List<StavkaRacuna> getStavke() {
        return stavke;
    }
    
    
}