/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Stomatolog;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LC230822
 */
public class ModelTabeleStomatolozi extends AbstractTableModel {

    List<Stomatolog> lista;
    String[] kolone = {"id","ime", "prezime", "korisnicko ime"};

    public ModelTabeleStomatolozi(List<Stomatolog> lista) {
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
       Stomatolog s = lista.get(rowIndex);
        
        switch (columnIndex) {
            case 0:
                return s.getIdStomatolog();
            case 1:
                return s.getIme();
            case 2:
                return s.getPrezime();
            case 3:
                return s.getKorisnickoIme();
            
            default:
                return "NA";
        }
    }

    @Override
    public String getColumnName(int column) {
         return kolone[column];
    }

    public List<Stomatolog> getLista() {
        return lista;
    }

    public void setLista(List<Stomatolog> lista) {
        this.lista = lista;
    }

    public void pretrazi(String ime, String prezime, String korIme) {
       List<Stomatolog> filteredList = lista.stream()
                .filter(s ->(ime == null || ime.isEmpty() || s.getIme().toLowerCase().contains(ime.toLowerCase())))
                .filter(s -> (prezime == null || prezime.isEmpty() 
                    || s.getPrezime().toLowerCase().contains(prezime.toLowerCase())))
            .filter(s -> (korIme == null || korIme.isEmpty() 
                    || (s.getKorisnickoIme()!= null && s.getKorisnickoIme().toLowerCase().contains(korIme.toLowerCase()))))
            .collect(Collectors.toList());
        this.lista = filteredList;
        fireTableDataChanged();
    }
    
    
    
    
    
}
