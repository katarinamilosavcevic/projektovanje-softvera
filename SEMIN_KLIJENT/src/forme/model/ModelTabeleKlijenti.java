/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Klijent;
import domen.Mesto;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LC230822
 */
public class ModelTabeleKlijenti extends AbstractTableModel {

    List<Klijent> lista;
    String[] kolone = {"idKlijent","imePrezime", "email", "datumRodjenja", "mesto"};

    
    public ModelTabeleKlijenti(List<Klijent> lista) {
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
        Klijent k = lista.get(rowIndex);
        
        switch (columnIndex) {
            case 0:
                return k.getIdKlijent();
            case 1:
                return k.getImePrezime();
            case 2:
                return k.getEmail();
            case 3:
                return k.getDatumRodjenja(); // Proveri 
            case 4:
                return k.getMesto().getNaziv();
            default:
                return "NA";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Klijent> getLista() {
        return lista;
    }

    public void pretrazi(String imePrezime, String email, Date datum, String mesto) {
        
        List<Klijent> filteredList = lista.stream()
                .filter(k ->(imePrezime == null || imePrezime.isEmpty() || k.getImePrezime().toLowerCase().contains(imePrezime.toLowerCase())))
                .filter(k -> (email == null || email.isEmpty() 
                    || k.getEmail().toLowerCase().contains(email.toLowerCase())))
            .filter(k -> (datum == null 
                    || (k.getDatumRodjenja() != null && k.getDatumRodjenja().equals(datum))))
            .filter(k -> (mesto == null || mesto.isEmpty() 
                    || (k.getMesto() != null && k.getMesto().getNaziv().toLowerCase().contains(mesto.toLowerCase()))))
            .collect(Collectors.toList());
        this.lista = filteredList;
        fireTableDataChanged();
        
    }
    
    
    
}
