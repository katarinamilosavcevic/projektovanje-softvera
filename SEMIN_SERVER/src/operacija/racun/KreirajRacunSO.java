/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.racun;

import domen.ApstraktniDomenskiObjekat;
import domen.Racun;
import domen.StavkaRacuna;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author LC230822
 */
public class KreirajRacunSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Racun)) {
            throw new Exception("Sistem ne može da zapamti racun.");
        }

        Racun r = (Racun) param;

        if (r.getDatum() == null || r.getUkupanIznos() < 0 || r.getStomatolog() == null || r.getKlijent() == null) {
            throw new Exception("Sistem ne može da zapamti racun.");
        }
        String uslov = " WHERE datum = '" + new java.sql.Date(r.getDatum().getTime()) + "'"
                + " AND stomatolog = " + r.getStomatolog().getIdStomatolog()
                + " AND klijent = " + r.getKlijent().getIdKlijent()
                + " AND ukupanIznos = " + r.getUkupanIznos();

        List<ApstraktniDomenskiObjekat> lista = broker.getAll(new Racun(), uslov);
        
        if (!lista.isEmpty()) {
            throw new Exception("Račun već postoji.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Racun r = (Racun) param;
        
        int idRacuna = broker.addReturnKey(r);
        
        List<StavkaRacuna> stavke = r.getStavke();
        for (StavkaRacuna s : stavke) {
            s.setRacunID(idRacuna);
            broker.add(s);
        }
        
    }
    
}
