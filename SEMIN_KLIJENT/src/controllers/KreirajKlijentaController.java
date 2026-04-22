/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;


import domen.Klijent;
import domen.Mesto;
import forme.FormaMod;
import forme.KreirajKlijentaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author LC230822
 */
public class KreirajKlijentaController {
    
    private final KreirajKlijentaForma kkf;

    public KreirajKlijentaController(KreirajKlijentaForma kkf) {
        this.kkf = kkf;
        addActionListener();
    }
    
    public void otvoriFormu(FormaMod mod){
        pripremiFormu(mod);
        kkf.setVisible(true);
    }

    private void addActionListener() {
        kkf.kreirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               kreiraj(e);
            }

            private void kreiraj(ActionEvent e) {
                String imePrezime = kkf.getjTextFieldImePrezime().getText().trim();
                String email = kkf.getjTextFieldEmail().getText().trim();
                String datumS = kkf.getjTextFieldDatum().getText().trim();
                Date datum = null;
                if (!datumS.isEmpty()) {
                    try {
                        datum = (new SimpleDateFormat("dd.MM.yyyy")).parse(datumS);
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(kkf, "Sistem ne može da kreira klijenta", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                        Logger.getLogger(PrikazRacunaController.class.getName()).log(Level.SEVERE, null, ex);
                    }
                } else {
                    JOptionPane.showMessageDialog(kkf, "Morate uneti datum računa!", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Mesto izabranoMesto = (Mesto) kkf.getjComboBoxMesto().getSelectedItem();
                Klijent k = new Klijent(-1, imePrezime, email, datum, izabranoMesto);
                try {
                    komunikacija.Komunikacija.getInstance().kreirajKlijenta(k);
                    JOptionPane.showMessageDialog(kkf, "Sistem je zapamtio klijenta", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                    kkf.dispose();
                } catch (Exception exe) {
                    JOptionPane.showMessageDialog(kkf, "Sistem ne može da zapamti klijenta", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }

            }
        });
        
        
        kkf.promeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               promeni(e);
            }

            private void promeni(ActionEvent e) {
                int idKlijent = Integer.parseInt(kkf.getjTextFieldID().getText());
                String imePrezime = kkf.getjTextFieldImePrezime().getText().trim();
                String email = kkf.getjTextFieldEmail().getText().trim();
                String datumS = kkf.getjTextFieldDatum().getText().trim();
                Date datum = null;
                if (!datumS.isEmpty()) {
                    try {
                        datum = (new SimpleDateFormat("dd.MM.yyyy")).parse(datumS);
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(kkf, "Sistem ne može da kreira klijenta", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                        Logger.getLogger(PrikazRacunaController.class.getName()).log(Level.SEVERE, null, ex);
                    }
                } else {
                    JOptionPane.showMessageDialog(kkf, "Morate uneti datum računa!", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Mesto izabranoMesto = (Mesto) kkf.getjComboBoxMesto().getSelectedItem();
                Klijent k = new Klijent(idKlijent, imePrezime, email, datum, izabranoMesto);
                try {
                    komunikacija.Komunikacija.getInstance().promeniKlijenta(k);
                    JOptionPane.showMessageDialog(kkf, "Sistem je zapamtio klijenta", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                    kkf.dispose();
                } catch (Exception exe) {
                    JOptionPane.showMessageDialog(kkf, "Sistem ne može da zapamti klijenta", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    
    
    
    
    
    private void pripremiFormu(FormaMod mod) {
        switch (mod) {
            case KREIRAJ:
                kkf.getjButtonPromeni().setVisible(false);
                kkf.getjTextFieldID().setEnabled(false);
                kkf.getjButtonKreiraj().setVisible(true);
                kkf.getjButtonKreiraj().setEnabled(true);
                break;
            case IZMENI:
                kkf.getjButtonPromeni().setVisible(true);
                kkf.getjButtonPromeni().setEnabled(true);
                kkf.getjButtonKreiraj().setVisible(false);
                
                Klijent k = (Klijent) cordinator.Cordinator.getInstance().vratiParam("klijent");
                kkf.getjTextFieldImePrezime().setText(k.getImePrezime());
                kkf.getjTextFieldEmail().setText(k.getEmail());
                Date datum = k.getDatumRodjenja();
                String datumS = (new SimpleDateFormat("dd.MM.yyyy")).format(datum);  
                kkf.getjTextFieldDatum().setText(datumS);
                kkf.popuniComboBoxMesta();
                kkf.getjTextFieldID().setText(k.getIdKlijent()+"");
                break;
            default:
                throw new AssertionError();
        }
    }
    
    
}
