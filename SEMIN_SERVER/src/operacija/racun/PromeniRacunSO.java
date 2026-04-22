/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.racun;

import domen.Racun;
import domen.StavkaRacuna;
import domen.Usluga;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import operacija.ApstraktnaGenerickaOperacija;
import repository.db.DbConnectionFactory;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;


/**
 *
 * @author LC230822
 */
public class PromeniRacunSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Racun)) {
            throw new Exception("Sistem ne može da zapamti racun.");
        }

        Racun r = (Racun) param;

        if (r.getDatum() == null || r.getUkupanIznos() < 0 || r.getStomatolog() == null || r.getKlijent() == null) {
            throw new Exception("Sistem ne može da zapamti racun.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Racun r = (Racun) param;
        Connection conn = DbConnectionFactory.getInstance().getConnection();

        try {
            // update računa
            broker.edit(r);

            // ucitavanje starih stavki 
            List<StavkaRacuna> stareStavke = ucitajStareStavkeRacuna(r.getIdRacun());

            Map<StavkaRacuna, StavkaRacuna> stareMap = new HashMap<>();
            for (StavkaRacuna s : stareStavke) {
                stareMap.put(s, s);
            }

            //nove stavke
            for (StavkaRacuna nova : r.getStavke()) {
                nova.setRacunID(r.getIdRacun());

                StavkaRacuna stara = stareMap.remove(nova);
                if (stara == null) {
                    broker.add(nova);
                } else {
                    boolean izmenjena = stara.getKolicina() != nova.getKolicina()
                            || Double.compare(stara.getCenaUsluge(), nova.getCenaUsluge()) != 0
                            || Double.compare(stara.getIznos(), nova.getIznos()) != 0
                            || (stara.getUsluga() != null && nova.getUsluga() != null
                            && stara.getUsluga().getIdUsluga() != nova.getUsluga().getIdUsluga());

                    if (izmenjena) {
                        broker.edit(nova);
                    }
                }
            }

            // brisanje stavki koje više ne postoje
            for (StavkaRacuna obrisana : stareMap.values()) {
                broker.delete(obrisana);
            }

            // commit transakcije
            conn.commit();

        } catch (Exception ex) {
            conn.rollback();
            throw new Exception("Greška prilikom izmene računa: " + ex.getMessage(), ex);
        }
    }
  
    private List<StavkaRacuna> ucitajStareStavkeRacuna(int racunID) throws Exception {
        String upit = "SELECT s.*, u.naziv AS nazivUsluge, u.cena AS cenaU "
                + "FROM stavkaRacuna s "
                + "JOIN usluga u ON u.idUsluga = s.usluga "
                + "WHERE s.racun = " + racunID;

        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
        ResultSet rs = st.executeQuery(upit);

        List<StavkaRacuna> lista = new java.util.ArrayList<>();
        while (rs.next()) {
            
            int rb = rs.getInt("rb");
            int kolicina = rs.getInt("kolicina");
            double iznos = rs.getDouble("iznos");
            double cenaUsluge = rs.getDouble("cenaUsluge");
            int idUsluga = rs.getInt("usluga");

            
            String naziv = rs.getString("nazivUsluge");
            double cena = rs.getDouble("cenaU");

            Usluga usluga = new Usluga(idUsluga, naziv, cena);
            StavkaRacuna sr = new StavkaRacuna(rb, iznos, kolicina, cenaUsluge, usluga);
            sr.setRacunID(racunID);
            lista.add(sr);
        }

        rs.close();
        st.close();

        return lista;
    }

}
