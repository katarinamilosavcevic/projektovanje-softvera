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
public class StavkaRacuna implements ApstraktniDomenskiObjekat{
    
    private int racunID;
    private int rb;
    private double iznos;
    private int kolicina;
    private double cenaUsluge;
    private Usluga usluga;

    public StavkaRacuna() {
    }

    public StavkaRacuna(int rb, double iznos, int kolicina, double cenaUsluge, Usluga usluga) {
        this.rb = rb;
        this.iznos = iznos;
        this.kolicina = kolicina;
        this.cenaUsluge = cenaUsluge;
        this.usluga = usluga;
    }

    public int getRacunID() {
        return racunID;
    }

    public void setRacunID(int racunID) {
        this.racunID = racunID;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public double getIznos() {
        return iznos;
    }

    public void setIznos(double iznos) {
        this.iznos = iznos;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public double getCenaUsluge() {
        return cenaUsluge;
    }

    public void setCenaUsluge(double cenaUsluge) {
        this.cenaUsluge = cenaUsluge;
    }

    public Usluga getUsluga() {
        return usluga;
    }

    public void setUsluga(Usluga usluga) {
        this.usluga = usluga;
    }

    @Override
    public String toString() {
        return "StavkaRacuna{" + "rb=" + rb + ", iznos=" + iznos + ", kolicina=" + kolicina + ", cenaUsluge=" + cenaUsluge + ", usluga=" + usluga + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 31 * hash + this.racunID;
        hash = 31 * hash + this.rb;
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
        final StavkaRacuna other = (StavkaRacuna) obj;
        if (this.racunID != other.racunID) {
            return false;
        }
        return this.rb == other.rb;
    }

   

    @Override
    public String vratiNazivTabele() {
       return "stavkaRacuna";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
       
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while(rs.next()){
            int rb = rs.getInt("stavkaracuna.rb");
            double iznos = rs.getDouble("stavkaracuna.iznos");
            int kolicina = rs.getInt("stavkaracuna.kolicina");
            double cenaUsluge = rs.getDouble("stavkaracuna.cenaUsluge");
            
            int idUsluga = rs.getInt("stavkaracuna.usluga");
            String naziv = rs.getString("usluga.naziv");
            double cena = rs.getDouble("usluga.cena");
            
            Usluga usluga = new Usluga(idUsluga, naziv, cena);
            StavkaRacuna sr = new StavkaRacuna(rb, iznos, kolicina, cenaUsluge, usluga);
            
            lista.add(sr);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
          
        return "racun,iznos,kolicina,cenaUsluge,usluga";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
            
        return   racunID+","+ iznos+","+kolicina+","+cenaUsluge+","+usluga.getIdUsluga();
    }

    @Override
    public String vratiPrimarniKljuc() {
               
        return "racun=" + racunID + " AND rb=" + rb;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "iznos="+iznos+", kolicina="+kolicina+", cenaUsluge="+cenaUsluge+", usluga="+usluga.getIdUsluga()+" WHERE "+vratiPrimarniKljuc();
    }
    
    
    
}
