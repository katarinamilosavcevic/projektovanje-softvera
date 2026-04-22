/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author LC230822
 */
public class Racun implements ApstraktniDomenskiObjekat{
 
    private int idRacun;
    private Date datum;
    private double ukupanIznos;
    private Stomatolog stomatolog;
    private Klijent klijent;
    private List<StavkaRacuna> stavke = new ArrayList<>();

    public Racun() {
    }

    public Racun(int idRacun, Date datum, double ukupanIznos, Stomatolog stomatolog, Klijent klijent) {
        this.idRacun = idRacun;
        this.datum = datum;
        this.ukupanIznos = ukupanIznos;
        this.stomatolog = stomatolog;
        this.klijent = klijent;
    }

    public int getIdRacun() {
        return idRacun;
    }

    public void setIdRacun(int idRacun) {
        this.idRacun = idRacun;
    }

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public Stomatolog getStomatolog() {
        return stomatolog;
    }

    public void setStomatolog(Stomatolog stomatolog) {
        this.stomatolog = stomatolog;
    }

    public Klijent getKlijent() {
        return klijent;
    }

    public void setKlijent(Klijent klijent) {
        this.klijent = klijent;
    }

    public List<StavkaRacuna> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaRacuna> stavke) {
        this.stavke = stavke;
    }

    @Override
    public String toString() {
        return  datum + " " + ukupanIznos ;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Racun other = (Racun) obj;
        if (this.idRacun != other.idRacun) {
            return false;
        }
        if (Double.doubleToLongBits(this.ukupanIznos) != Double.doubleToLongBits(other.ukupanIznos)) {
            return false;
        }
        if (!Objects.equals(this.datum, other.datum)) {
            return false;
        }
        if (!Objects.equals(this.stomatolog, other.stomatolog)) {
            return false;
        }
        if (!Objects.equals(this.klijent, other.klijent)) {
            return false;
        }
        return Objects.equals(this.stavke, other.stavke);
    }

    @Override
    public String vratiNazivTabele() {
        return "racun";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        
        
        while(rs.next()){
            int idRacun = rs.getInt("r.idRacun");
            Date datum = rs.getDate("r.datum");
            double ukupanIznos = rs.getDouble("r.ukupanIznos");
            
            int idKlijent = rs.getInt("k.idKlijent");
            String imePrezime = rs.getString("k.imePrezime");
            String email = rs.getString("k.email");
            Date datumK = rs.getDate("k.datumRodjenja");
            
            
            int mestoId = rs.getInt("k.mesto");
            String naziv = rs.getString("m.naziv");
            String drzava = rs.getString("m.drzava");
            Mesto mesto = new Mesto(mestoId, naziv, drzava); // PROVERITI
            
            Klijent k = new Klijent(idKlijent, imePrezime, email, datumK, mesto);
            
            int idStomatolog = rs.getInt("s.idStomatolog");
            String ime = rs.getString("s.ime");
            String prezime = rs.getString("s.prezime");
            String korisnickoIme = rs.getString("s.korisnickoIme");
            String sifra = rs.getString("s.sifra");
            
            Stomatolog s = new Stomatolog(idStomatolog, ime, prezime, korisnickoIme, sifra);
            
           Racun r = new Racun(idRacun, datum, ukupanIznos, s, k);
            lista.add(r);
        }
        
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datum,ukupanIznos,stomatolog,klijent";
     }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String datumStr = sdf.format(datum);  

        return "'" + datumStr + "'," + ukupanIznos + "," + stomatolog.getIdStomatolog() + "," + klijent.getIdKlijent();
        
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idRacun="+idRacun;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String datumStr = sdf.format(datum); 
        
        return "datum='"+datumStr+"', ukupanIznos="+ukupanIznos+", stomatolog="+stomatolog.getIdStomatolog()+", klijent="+klijent.getIdKlijent()+" WHERE idRacun="+idRacun;
    }

    

    
}
