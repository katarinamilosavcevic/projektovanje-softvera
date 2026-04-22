/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Mesto;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LC230822
 */
public class ModelTabeleMesta extends AbstractTableModel {
    
    List<Mesto> lista;
    String[] kolone = {"idMesto","naziv", "drzava"};

    
    public ModelTabeleMesta(List<Mesto> lista) {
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
        Mesto m = lista.get(rowIndex);
        
        switch (columnIndex) {
            case 0:
                return m.getIdMesto();
            case 1:
                return m.getNaziv();
            case 2:
                return m.getDrzava();
            
            default:
                return "NA";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Mesto> getLista() {
        return lista;
    }

    public void pretrazi(String naziv, String drzava) {
        
        List<Mesto> filteredList = lista.stream()
                .filter(m ->(naziv == null || naziv.isEmpty() || m.getNaziv().toLowerCase().contains(naziv.toLowerCase())))
                .filter(m -> (drzava == null || drzava.isEmpty() 
                    || m.getDrzava().toLowerCase().contains(drzava.toLowerCase())))
            .collect(Collectors.toList());
        this.lista = filteredList;
        fireTableDataChanged();
        
    }
    
}
