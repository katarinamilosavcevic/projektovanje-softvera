/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Usluga;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LC230822
 */
public class ModelTabeleUsluge extends AbstractTableModel {

    List<Usluga> lista;
    String[] kolone = {"idUsluga","naziv", "cena"};

    
    public ModelTabeleUsluge(List<Usluga> lista) {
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
        Usluga u = lista.get(rowIndex);
        
        switch (columnIndex) {
            case 0:
                return u.getIdUsluga();
            case 1:
                return u.getNaziv();
            case 2:
                return u.getCena();
            
            default:
                return "NA";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Usluga> getLista() {
        return lista;
    }

    public void pretrazi(String naziv, Double cena) {
        List<Usluga> filteredList = lista.stream()
                .filter(u ->(naziv == null || naziv.isEmpty() || u.getNaziv().toLowerCase().contains(naziv.toLowerCase())))
                .filter(u -> (cena == null || u.getCena() == cena))
            .collect(Collectors.toList());
        this.lista = filteredList;
        fireTableDataChanged();
    }
    
}
