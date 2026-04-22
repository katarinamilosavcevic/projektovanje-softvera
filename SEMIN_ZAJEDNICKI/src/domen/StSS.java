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
public class StSS implements ApstraktniDomenskiObjekat{
    
    private Stomatolog stomatolog;
    private StrSprema strucnaSprema;
    private Date datum;

    public StSS() {
    }

    public StSS(Stomatolog stomatolog, StrSprema strucnaSprema, Date datum) {
        this.stomatolog = stomatolog;
        this.strucnaSprema = strucnaSprema;
        this.datum = datum;
    }

    public Stomatolog getStomatolog() {
        return stomatolog;
    }

    public void setStomatolog(Stomatolog stomatolog) {
        this.stomatolog = stomatolog;
    }

    public StrSprema getStrucnaSprema() {
        return strucnaSprema;
    }

    public void setStrucnaSprema(StrSprema strucnaSprema) {
        this.strucnaSprema = strucnaSprema;
    }

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }

    @Override
    public int hashCode() {
        int hash = 3;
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
        final StSS other = (StSS) obj;
        if (!Objects.equals(this.stomatolog, other.stomatolog)) {
            return false;
        }
        if (!Objects.equals(this.strucnaSprema, other.strucnaSprema)) {
            return false;
        }
        return Objects.equals(this.datum, other.datum);
    }

    @Override
    public String toString() {
        return "StSS{" + "stomatolog=" + stomatolog + ", strucnaSprema=" + strucnaSprema + ", datum=" + datum + '}';
    }

  

    @Override
    public String vratiNazivTabele() {
        return "stss";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        
        while(rs.next()){
            
            int idStomatolog = rs.getInt("s.idStomatolog");
            String ime = rs.getString("s.ime");
            String prezime = rs.getString("s.prezime");
            String korisnickoIme = rs.getString("s.korisnickoIme");
            String sifra = rs.getString("s.sifra");
            Stomatolog s = new Stomatolog(idStomatolog, ime, prezime, korisnickoIme, sifra);
            
            int idStrucnaSprema = rs.getInt("strsprema.idStrucnaSprema");
            String naziv = rs.getString("strsprema.naziv");
            StrSprema ss = new StrSprema(idStrucnaSprema, naziv);
            
            Date datum = rs.getDate("stss.datum");
            StSS stss = new StSS(s, ss, datum);
            
            lista.add(stss);
        }
        
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "stomatolog,strucnaSprema,datum";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String datumStr = sdf.format(datum); 
        
        return stomatolog.getIdStomatolog()+","+strucnaSprema.getIdStrucnaSprema()+",'"+datumStr+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "stomatolog="+stomatolog.getIdStomatolog()+" AND strucnaSprema="+strucnaSprema.getIdStrucnaSprema();
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String datumStr = sdf.format(datum);                            
        
        return "stomatolog="+stomatolog.getIdStomatolog()+", strucnaSprema="+strucnaSprema.getIdStrucnaSprema()+", datum='"+datumStr+"' WHERE "+vratiPrimarniKljuc();
    }
            
    
}
