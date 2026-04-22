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
public class Klijent implements ApstraktniDomenskiObjekat{
 
    private int idKlijent;
    private String imePrezime;
    private String email;
    private Date datumRodjenja;
    private Mesto mesto;

    public Klijent() {
    }

    public Klijent(int idKlijent, String imePrezime, String email, Date datumRodjenja, Mesto mesto) {
        this.idKlijent = idKlijent;
        this.imePrezime = imePrezime;
        this.email = email;
        this.datumRodjenja = datumRodjenja;
        this.mesto = mesto;
    }

    public int getIdKlijent() {
        return idKlijent;
    }

    public void setIdKlijent(int idKlijent) {
        this.idKlijent = idKlijent;
    }

    public String getImePrezime() {
        return imePrezime;
    }

    public void setImePrezime(String imePrezime) {
        this.imePrezime = imePrezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getDatumRodjenja(){
        return datumRodjenja;
    }

    public void setDatumRodjenja(Date datumRodjenja) {
        this.datumRodjenja = datumRodjenja;
    }

    public Mesto getMesto() {
        return mesto;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }

    @Override
    public String toString() {
        return  imePrezime ;
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final Klijent other = (Klijent) obj;
        if (this.idKlijent != other.idKlijent) {
            return false;
        }
        if (!Objects.equals(this.imePrezime, other.imePrezime)) {
            return false;
        }
        if (!Objects.equals(this.email, other.email)) {
            return false;
        }
        if (!Objects.equals(this.datumRodjenja, other.datumRodjenja)) {
            return false;
        }
        return Objects.equals(this.mesto, other.mesto);
    }

    @Override
    public String vratiNazivTabele() {
        return "klijent";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
       List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        
        while(rs.next()){
            int idKlijent = rs.getInt("k.idKlijent");
            String imePrezime = rs.getString("k.imePrezime");
            String email = rs.getString("k.email");
            Date datum = rs.getDate("k.datumRodjenja");
            
            
            int mestoId = rs.getInt("k.mesto");
            String naziv = rs.getString("m.naziv");
            String drzava = rs.getString("m.drzava");
            Mesto mesto = new Mesto(mestoId, naziv, drzava); // PROVERITI
            
            Klijent k = new Klijent(idKlijent, imePrezime, email, datum, mesto);
            lista.add(k);
        }
        
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "imePrezime,email,datumRodjenja,mesto";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String datumStr = sdf.format(datumRodjenja); 

        return "'" + imePrezime + "','" + email + "','" + datumStr + "'," + mesto.getIdMesto();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idKlijent="+idKlijent;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String datumStr = sdf.format(datumRodjenja); 
        
        return "imePrezime='"+imePrezime+"', email='"+email+"', datumRodjenja='"+datumStr+"', mesto="+mesto.getIdMesto()+" WHERE idKlijent="+idKlijent;
    }
    
    
    
    
}
