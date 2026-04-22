/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Usluga;
import forme.FormaMod;
import forme.KreirajUsluguForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import javax.swing.JOptionPane;

/**
 *
 * @author LC230822
 */
public class KreirajUsluguController {
    
    private final KreirajUsluguForma kuf;

    public KreirajUsluguController(KreirajUsluguForma kuf) {
        this.kuf = kuf;
        addActionListener();
    }

    public void otvoriFormu(FormaMod mod){
        pripremiFormu(mod);
        kuf.setVisible(true);
    }

    private void pripremiFormu(FormaMod mod) {
        switch (mod) {
            case KREIRAJ:
                kuf.getjButtonPromeni().setVisible(false);
                kuf.getjTextFieldID().setEnabled(false);
                kuf.getjButtonKreiraj().setVisible(true);
                kuf.getjButtonKreiraj().setEnabled(true);
                break;
            case IZMENI:
                kuf.getjButtonPromeni().setVisible(true);
                kuf.getjButtonPromeni().setEnabled(true);
                kuf.getjButtonKreiraj().setVisible(false);

                Usluga u = (Usluga) cordinator.Cordinator.getInstance().vratiParam("usluga");
                kuf.getjTextFieldID().setText(u.getIdUsluga() + "");
                kuf.getjTextFieldNaziv().setText(u.getNaziv());
                kuf.getjTextFieldCena().setText(u.getCena() + "");

                break;
            default:
                throw new AssertionError();
        }
    }

    private void addActionListener() {
        kuf.kreirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kreiraj(e);
            }

            private void kreiraj(ActionEvent e) {
                String naziv = kuf.getjTextFieldNaziv().getText().trim();
                String cenaStr = kuf.getjTextFieldCena().getText().trim();

                if (naziv.isEmpty()) {
                    JOptionPane.showMessageDialog(kuf, "Naziv ne sme biti prazan.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Double cena;
                try {
                    cena = Double.parseDouble(cenaStr);
                    if (cena < 0) {
                        JOptionPane.showMessageDialog(kuf, "Cena ne sme biti negativna.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(kuf, "Cena mora biti broj.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usluga u = new Usluga(-1, naziv, cena);
                try {
                    komunikacija.Komunikacija.getInstance().kreirajUslugu(u);
                    JOptionPane.showMessageDialog(kuf, "Sistem je kreirao uslugu", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                    kuf.dispose();
                } catch (Exception exe) {
                    JOptionPane.showMessageDialog(kuf, "Sistem ne može da kreira uslugu", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }

            }
        });

        kuf.promeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                promeni(e);
            }
 

            private void promeni(ActionEvent e) {
                String idStr = kuf.getjTextFieldID().getText().trim();
                String naziv = kuf.getjTextFieldNaziv().getText().trim();
                String cenaStr = kuf.getjTextFieldCena().getText().trim();

                int idKlijent;
                try {
                    idKlijent = Integer.parseInt(idStr);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(kuf, "ID mora biti broj.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (naziv.isEmpty()) {
                    JOptionPane.showMessageDialog(kuf, "Naziv ne sme biti prazan.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Double cena;
                try {
                    cena = Double.parseDouble(cenaStr);
                    if (cena < 0) {
                        JOptionPane.showMessageDialog(kuf, "Cena ne sme biti negativna.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(kuf, "Cena mora biti broj.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usluga u = new Usluga(idKlijent, naziv, cena);
                try {
                    komunikacija.Komunikacija.getInstance().promeniUslugu(u);
                    JOptionPane.showMessageDialog(kuf, "Sistem je izmenio uslugu", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                    kuf.dispose();
                } catch (Exception exe) {
                    JOptionPane.showMessageDialog(kuf, "Sistem ne može da izmeni uslugu", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }

        });
    }
    
}
