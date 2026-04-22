/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Stomatolog;
import forme.FormaMod;
import forme.KreirajStomatologForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author LC230822
 */
public class KreirajStomatologController {
    
    
    private final KreirajStomatologForma ksf;

    public KreirajStomatologController(KreirajStomatologForma ksf) {
        this.ksf = ksf;
        addActionListener();
    }

    private void addActionListener() {
        
         ksf.kreirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               kreiraj(e);
            }

            private void kreiraj(ActionEvent e) {
                String ime = ksf.getjTextFieldIme().getText();
                String prezime = ksf.getjTextFieldPrezime().getText();
                String korIme = ksf.getjTextFieldKorIme().getText();
                String sifra = ksf.getjTextFieldSifra().getText();

                Stomatolog s = new Stomatolog(-1, ime, prezime, korIme, sifra);

                try {
                    komunikacija.Komunikacija.getInstance().kreirajStomatologa(s);
                    JOptionPane.showMessageDialog(ksf, "Sistem je kreirao stomatologa", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                    ksf.dispose();
                } catch (Exception exe) {
                    JOptionPane.showMessageDialog(ksf, "Sistem ne može da kreira stomatologa", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }
            });
            ksf.promeniAddActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                promeni(e);
             }
             

            private void promeni(ActionEvent e) {
                
                    int idStomatolog = Integer.parseInt(ksf.getjTextFieldId().getText());
                    String ime = ksf.getjTextFieldIme().getText().trim();
                    String prezime = ksf.getjTextFieldPrezime().getText().trim();
                    String korIme = ksf.getjTextFieldKorIme().getText().trim();
                    String sifra = ksf.getjTextFieldSifra().getText().trim();
                    
                    Stomatolog s = new Stomatolog(idStomatolog, ime, prezime, korIme, sifra);

                    try {
                        komunikacija.Komunikacija.getInstance().promeniStomatologa(s);
                        JOptionPane.showMessageDialog(ksf, "Sistem je izmenio stomatologa", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                        ksf.dispose();
                    } catch (Exception exe) {
                        exe.printStackTrace();
                        JOptionPane.showMessageDialog(ksf, "Sistem ne može da izmeni stomatologa", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    }
                
            }
        });

        
    }

    public void otvoriFormu(FormaMod formaMod) {
        pripremiFormu(formaMod);
        ksf.setVisible(true);
    }

    private void pripremiFormu(FormaMod formaMod) {
        switch (formaMod) {
            case KREIRAJ:
                ksf.getjButtonPromeni().setVisible(false);
                ksf.getjButtonKreiraj().setVisible(true);
                ksf.getjButtonKreiraj().setEnabled(true);
                ksf.getjTextFieldId().setEnabled(false);
                break;
            case IZMENI:
                ksf.getjButtonPromeni().setVisible(true);
                ksf.getjButtonPromeni().setEnabled(true);
                ksf.getjButtonKreiraj().setVisible(false);

                Stomatolog s = (Stomatolog) cordinator.Cordinator.getInstance().vratiParam("stomatolog");
                ksf.getjTextFieldIme().setText(s.getIme());
                ksf.getjTextFieldPrezime().setText(s.getPrezime());
                ksf.getjTextFieldKorIme().setText(s.getKorisnickoIme());
                ksf.getjTextFieldId().setText(s.getIdStomatolog() + "");
                ksf.getjTextFieldSifra().setText(s.getSifra());

                break;
        }
    }
    
    
    
}
