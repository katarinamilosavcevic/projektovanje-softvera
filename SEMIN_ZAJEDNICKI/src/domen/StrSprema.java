/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author LC230822
 */
public class StrSprema implements ApstraktniDomenskiObjekat{
    
    private int idStrucnaSprema;
    private String naziv;

    public StrSprema() {
    }

    public StrSprema(int idStrucnaSprema, String naziv) {
        this.idStrucnaSprema = idStrucnaSprema;
        this.naziv = naziv;
    }

    public int getIdStrucnaSprema() {
        return idStrucnaSprema;
    }

    public void setIdStrucnaSprema(int idStrucnaSprema) {
        this.idStrucnaSprema = idStrucnaSprema;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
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
        final StrSprema other = (StrSprema) obj;
        if (this.idStrucnaSprema != other.idStrucnaSprema) {
            return false;
        }
        return Objects.equals(this.naziv, other.naziv);
    }

    @Override
    public String toString() {
        return  naziv ;
    }

    @Override
    public String vratiNazivTabele() {
        return "strSprema";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        
        while(rs.next()){
            int idStrucnaSprema = rs.getInt("strsprema.idStrucnaSprema");
            String naziv = rs.getString("strsprema.naziv");
            
            StrSprema ss = new StrSprema(idStrucnaSprema, naziv);
            lista.add(ss);
        }
    
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+naziv+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "idStrucnaSprema="+idStrucnaSprema;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "naziv='"+naziv+"' WHERE idStrucnaSprema="+idStrucnaSprema;
    }
    
    
    
    
    
}
