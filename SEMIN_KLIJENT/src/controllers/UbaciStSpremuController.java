/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Mesto;
import domen.StrSprema;
import forme.FormaMod;
import static forme.FormaMod.IZMENI;
import static forme.FormaMod.KREIRAJ;
import forme.UbaciStSpremaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author LC230822
 */
public class UbaciStSpremuController {
    
    private final UbaciStSpremaForma usf;

    public UbaciStSpremuController(UbaciStSpremaForma usf) {
        this.usf = usf;
        addActionListener();
    }

    public void otvoriFormu(FormaMod mod) {
        pripremiFormu(mod);
        usf.setVisible(true);
        
    }

    private void addActionListener() {
        usf.ubaciAddActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                ubaci(e);
            }

            private void ubaci(ActionEvent e) {
                String naziv = usf.getjTextFieldNaziv().getText();

                if (naziv == null || naziv.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(usf, "Sistem ne može da zapamti stručnu spremu", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                naziv = naziv.trim();

                try {
                    List<StrSprema> sveSpreme = komunikacija.Komunikacija.getInstance().ucitajListuStrSprema();
                    for (StrSprema s : sveSpreme) {
                        if (s.getNaziv().equalsIgnoreCase(naziv)) {
                            JOptionPane.showMessageDialog(usf, "Stručna sprema sa tim nazivom već postoji!", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }

                    StrSprema ss = new StrSprema(-1, naziv);

                    komunikacija.Komunikacija.getInstance().ubaciStrSpremu(ss);
                    JOptionPane.showMessageDialog(usf, "Sistem je zapamtio strucnu spremu", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                    usf.dispose();
                } catch (Exception exe) {
                    JOptionPane.showMessageDialog(usf, "Sistem ne može da zapamti strucnu spremu", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }

        });
        
        usf.promeniAddActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                promeni(e);
             }
             

            private void promeni(ActionEvent e) {
                    int idMesto = Integer.parseInt(usf.getjTextFieldID().getText());
                    String naziv = usf.getjTextFieldNaziv().getText().trim();
                    
                    StrSprema ss = new StrSprema(idMesto, naziv);

                    try {
                        komunikacija.Komunikacija.getInstance().promeniStrSpremu(ss);
                        JOptionPane.showMessageDialog(usf, "Sistem je izmenio strucnu spremu", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                        usf.dispose();
                    } catch (Exception exe) {
                        exe.printStackTrace();
                        JOptionPane.showMessageDialog(usf, "Sistem ne može da izmeni strucnu spremu", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    }
                
            }
        });
        
    }

    private void pripremiFormu(FormaMod mod) {
        switch (mod) {
            case KREIRAJ:
                usf.getjButtonPromeni().setVisible(false);
                usf.getjButtonUbaci().setVisible(true);
                usf.getjButtonUbaci().setEnabled(true);
                usf.getjTextFieldID().setEnabled(false);
                break;
            case IZMENI:
                usf.getjButtonPromeni().setVisible(true);
                usf.getjButtonPromeni().setEnabled(true);
                usf.getjButtonUbaci().setVisible(false);

                StrSprema ss = (StrSprema) cordinator.Cordinator.getInstance().vratiParam("strsprema");
                usf.getjTextFieldNaziv().setText(ss.getNaziv());
                usf.getjTextFieldID().setText(ss.getIdStrucnaSprema() + "");
                
                break;
        }
    }

    
    
}
