/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Mesto;
import forme.FormaMod;
import forme.KreirajMestoForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author LC230822
 */
public class KreirajMestoController {
    
    private final KreirajMestoForma kmf;

    public KreirajMestoController(KreirajMestoForma kmf) {
        this.kmf = kmf;
        addActionListener();
    }

    private void addActionListener() {

        kmf.kreirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kreiraj(e);
            }
            

            private void kreiraj(ActionEvent e) {
                String naziv = kmf.getjTextFieldNaziv().getText();
                String drzava = kmf.getjTextFieldDrzava().getText();
                
                Mesto m = new Mesto(-1, naziv, drzava);
                
                try {
                        komunikacija.Komunikacija.getInstance().kreirajMesto(m);
                        JOptionPane.showMessageDialog(kmf, "Sistem je kreirao mesto", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                        kmf.dispose();
                    } catch (Exception exe) {
                        JOptionPane.showMessageDialog(kmf, "Sistem ne može da kreira mesto", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    }
            }
        });
        
        kmf.promeniAddActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                promeni(e);
             }
             

            private void promeni(ActionEvent e) {
                    int idMesto = Integer.parseInt(kmf.getjTextFieldID().getText());
                    String naziv = kmf.getjTextFieldNaziv().getText().trim();
                    String drzava = kmf.getjTextFieldDrzava().getText().trim();
                    
                    Mesto m = new Mesto(idMesto, naziv, drzava);

                    try {
                        komunikacija.Komunikacija.getInstance().promeniMesto(m);
                        JOptionPane.showMessageDialog(kmf, "Sistem je izmenio mesto", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                        kmf.dispose();
                    } catch (Exception exe) {
                        exe.printStackTrace();
                        JOptionPane.showMessageDialog(kmf, "Sistem ne može da izmeni mesto", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    }
                
            }
        });

    }

    public void otvoriFormu(FormaMod formaMod) {
        pripremiFormu(formaMod);
        kmf.setVisible(true);
    }

    private void pripremiFormu(FormaMod formaMod) {
        switch (formaMod) {
            case KREIRAJ:
                kmf.getjButtonPromeni().setVisible(false);
                kmf.getjButtonKreiraj().setVisible(true);
                kmf.getjButtonKreiraj().setEnabled(true);
                kmf.getjTextFieldID().setEnabled(false);
                break;
            case IZMENI:
                kmf.getjButtonPromeni().setVisible(true);
                kmf.getjButtonPromeni().setEnabled(true);
                kmf.getjButtonKreiraj().setVisible(false);

                Mesto m = (Mesto) cordinator.Cordinator.getInstance().vratiParam("mesto");
                kmf.getjTextFieldNaziv().setText(m.getNaziv());
                kmf.getjTextFieldDrzava().setText(m.getDrzava());
                kmf.getjTextFieldID().setText(m.getIdMesto() + "");
                
                break;
        }
    }
                

}
    
    
    

