/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Racun;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LC230822
 */
public class ModelTabeleRacun extends AbstractTableModel {

    List<Racun> lista;
    String[] kolone = {"idRacun", "datum", "ukupanIznos", "stomatolog", "klijent"};

    
    public ModelTabeleRacun(List<Racun> lista) {
        this.lista = lista;
    }
   
    
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
       return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Racun r = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return r.getIdRacun();
            case 1:
                return r.getDatum();  // proveri
            case 2:
                return r.getUkupanIznos();
            case 3:
                return r.getStomatolog().getIme();
            case 4: 
                return r.getKlijent().getImePrezime();
            default:
                return "NA";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    
    
    
   
    public List<Racun> getLista() {
        return lista;
    }

    public void setLista(List<Racun> lista) {
        this.lista = lista;
    }
    
    
    
     public void pretrazi(String klijent, String stomatolog, Date datum, String usluga) {
        
        List<Racun> filteredList = lista.stream()
                .filter(r ->(klijent == null || klijent.isEmpty() || r.getKlijent().getImePrezime().toLowerCase().contains(klijent.toLowerCase())))
                .filter(r -> (stomatolog == null || stomatolog.isEmpty() 
                    || r.getStomatolog().getIme().toLowerCase().contains(stomatolog.toLowerCase())))
                .filter(r -> (datum == null 
                    || (r.getDatum()!= null && r.getDatum().equals(datum))))
                .filter(r -> (usluga == null || usluga.isEmpty() ||
                r.getStavke().stream().anyMatch(
                    s -> s.getUsluga().getNaziv().toLowerCase().contains(usluga.toLowerCase())
                )))
            .collect(Collectors.toList());
        this.lista = filteredList;
        fireTableDataChanged();
        
    }
    
    
}
