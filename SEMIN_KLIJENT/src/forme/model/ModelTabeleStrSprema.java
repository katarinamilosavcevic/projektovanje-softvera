/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.StrSprema;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LC230822
 */
public class ModelTabeleStrSprema extends AbstractTableModel {
    
    List<StrSprema> lista;
    String[] kolone = {"id","naziv"};

    
    public ModelTabeleStrSprema(List<StrSprema> lista) {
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
        StrSprema ss = lista.get(rowIndex);
        
        switch (columnIndex) {
            case 0:
                return ss.getIdStrucnaSprema();
            case 1:
                return ss.getNaziv();
            
            default:
                return "NA";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<StrSprema> getLista() {
        return lista;
    }

    public void pretrazi(String naziv) {
        
        List<StrSprema> filteredList = lista.stream()
                .filter(ss ->(naziv == null || naziv.isEmpty() || ss.getNaziv().toLowerCase().contains(naziv.toLowerCase())))  
            .collect(Collectors.toList());
        this.lista = filteredList;
        fireTableDataChanged();
        
    }
    
}
