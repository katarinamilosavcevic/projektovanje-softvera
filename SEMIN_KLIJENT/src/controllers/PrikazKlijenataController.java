/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Klijent;
import domen.Mesto;
import forme.PrikazKlijenataForma;
import forme.model.ModelTabeleKlijenti;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author LC230822
 */
public class PrikazKlijenataController {
    
    private final PrikazKlijenataForma pkf;

    public PrikazKlijenataController(PrikazKlijenataForma pkf) {
        this.pkf = pkf;
        addActionListeners();
    }

    public void otvoriFormu() {
        pripremiFormu();
        pkf.setVisible(true);
    }

    public void pripremiFormu() {
        List<Klijent> klijenti = komunikacija.Komunikacija.getInstance().ucitajListuKlijenata();
        ModelTabeleKlijenti mtk = new ModelTabeleKlijenti(klijenti);
        pkf.getjTableKlijenti().setModel(mtk);
        
    }

    private void addActionListeners() {
        
        pkf.btnObrisiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pkf.getjTableKlijenti().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(pkf, "Sistem ne može da obriše klijenta.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleKlijenti mtk = (ModelTabeleKlijenti) pkf.getjTableKlijenti().getModel();
                    Klijent k = mtk.getLista().get(red);
                    JOptionPane.showMessageDialog(pkf, "Sistem je našao klijenta.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    try{
                        Komunikacija.getInstance().obrisiKlijenta(k);
                        JOptionPane.showMessageDialog(pkf, "Sistem je obrisao klijenta.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(pkf, "Sistem ne može da obriše klijenta.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                    
                }
            }
        });
        
        
        pkf.btnPromeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pkf.getjTableKlijenti().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(pkf, "Sistem ne može da nađe klijenta.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleKlijenti mtk = (ModelTabeleKlijenti) pkf.getjTableKlijenti().getModel();
                    Klijent k = mtk.getLista().get(red);
                    JOptionPane.showMessageDialog(pkf, "Sistem je našao klijenta.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    cordinator.Cordinator.getInstance().dodajParam("klijent", k);
                    cordinator.Cordinator.getInstance().otvoriIzmeniKlijentaFormu();
                }
            }
        });
       
        pkf.btnPretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String imePrezime = pkf.getjTextFieldImePrezime().getText().trim();
                String email = pkf.getjTextFieldemail().getText().trim();
                String datumS = pkf.getjTextFieldDatum().getText().trim();
                Date datum = null;

                if (!datumS.isEmpty()) {
                    try {
                        datum = new SimpleDateFormat("dd.MM.yyyy").parse(datumS);
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(pkf, "Datum nije u ispravnom formatu (dd.MM.yyyy).", "GRESKA", JOptionPane.ERROR_MESSAGE);
                        return; 
                    }
                }

                String naziv = pkf.getjTextFieldMesto().getText().trim();

                ModelTabeleKlijenti mtk = (ModelTabeleKlijenti) pkf.getjTableKlijenti().getModel();
                mtk.pretrazi(imePrezime, email, datum, naziv);

                if (mtk.getRowCount() > 0) {
                    JOptionPane.showMessageDialog(pkf, "Sistem je našao klijente po zadatim kriterijumima.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(pkf, "Sistem ne može da nađe klijente po zadatim kriterijumima.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        pkf.btnResetujAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                pripremiFormu();
            }
        });

    }

    public void osveziFormu() {
        pripremiFormu();
    }

   
    
    
    
}
