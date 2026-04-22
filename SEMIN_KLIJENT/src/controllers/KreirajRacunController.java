/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Klijent;
import domen.Racun;
import domen.StavkaRacuna;
import domen.Stomatolog;
import domen.Usluga;
import forme.FormaMod;
import forme.KreirajRacunForma;
import forme.model.ModelTabeleStavkeRacuna;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author LC230822
 */
public class KreirajRacunController {
    
    private final KreirajRacunForma krf;
    Stomatolog ulogovani;

    public KreirajRacunController(KreirajRacunForma krf) {
        this.krf = krf;
        addActionListener();
    }
    
    public void otvoriFormu(FormaMod mod){
        List<StavkaRacuna> praznaLista = new ArrayList<>();
        ModelTabeleStavkeRacuna mts = new ModelTabeleStavkeRacuna(praznaLista);
        krf.getjTableStavke().setModel(mts);
        pripremiFormu(mod);
        krf.setVisible(true);
        
    }

    public void setUlogovani(Stomatolog ulogovani) {
        this.ulogovani = ulogovani;
    }

    public Stomatolog getUlogovani() {
        return ulogovani;
    }

    
    
    private void addActionListener() {
        krf.kreirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                kreiraj(e);
            }

            private void kreiraj(ActionEvent e) {
                ModelTabeleStavkeRacuna mts = (ModelTabeleStavkeRacuna) krf.getjTableStavke().getModel();
                List<StavkaRacuna> lista = mts.getLista();
                Stomatolog s = getUlogovani();
                Klijent k = (Klijent) krf.getjComboBoxKlijent().getSelectedItem();
                String datumS = krf.getjTextFieldDatum().getText().trim();
                Date datum = null;
                if (!datumS.isEmpty()) {
                    try {
                        datum = (new SimpleDateFormat("dd.MM.yyyy")).parse(datumS);
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(krf, "Datum nije u ispravnom formatu (dd.MM.yyyy)", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } else {
                    JOptionPane.showMessageDialog(krf, "Morate uneti datum računa!", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                
                if (lista.isEmpty()) {
                    JOptionPane.showMessageDialog(krf, "Račun mora sadržati bar jednu stavku!", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double ukupanIznos = 0;
                for (StavkaRacuna sr : lista) {
                    ukupanIznos += sr.getIznos();
                }
                Racun r = new Racun(-1, datum, ukupanIznos, s, k);
                r.setStavke(lista);
                try {
                    komunikacija.Komunikacija.getInstance().kreirajRacun(r);
                    JOptionPane.showMessageDialog(krf, "Sistem je zapamtio racun", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                    krf.dispose();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(krf, "Sistem ne može da zapamti racun", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }

            }
        });
        
        krf.promeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                promeni(e);
            }

            private void promeni(ActionEvent e) {
                ModelTabeleStavkeRacuna mts = (ModelTabeleStavkeRacuna) krf.getjTableStavke().getModel();
                List<StavkaRacuna> lista = mts.getLista();
                Stomatolog s = getUlogovani();
                Klijent k = (Klijent) krf.getjComboBoxKlijent().getSelectedItem();
                String datumS = krf.getjTextFieldDatum().getText().trim();
                Date datum;
                try {
                    datum = (new SimpleDateFormat("dd.MM.yyyy")).parse(datumS);
                } catch (ParseException ex) {
                    JOptionPane.showMessageDialog(krf, "Datum nije u ispravnom formatu (dd.MM.yyyy)", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (lista.isEmpty()) {
                    JOptionPane.showMessageDialog(krf, "Račun mora imati bar jednu stavku!", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(krf.getjTextFieldID().getText());
                double ukupanIznos = 0;
                for (StavkaRacuna sr : lista) {
                    ukupanIznos += sr.getIznos();
                }
                Racun r = new Racun(id, datum, ukupanIznos, s, k);
                r.setStavke(lista);
                try {
                    komunikacija.Komunikacija.getInstance().promeniRacun(r);
                    JOptionPane.showMessageDialog(krf, "Sistem je zapamtio racun", "USPEŠNO", JOptionPane.INFORMATION_MESSAGE);
                    krf.dispose();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(krf, "Sistem ne može da zapamti racun", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
         krf.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj(e);
            }

            private void dodaj(ActionEvent e) {
                Usluga u = (Usluga) krf.getjComboBoxUsluga().getSelectedItem();
                int kolicina = Integer.parseInt(krf.getjTextFieldKolicina().getText());
                double cena = u.getCena();
                double iznos = kolicina*cena;
                
                StavkaRacuna sr = new StavkaRacuna(-1,iznos,kolicina,cena,u);
                
                ModelTabeleStavkeRacuna mts = (ModelTabeleStavkeRacuna) krf.getjTableStavke().getModel();
                mts.dodajStavku(sr);
                
            }
        });
         
         krf.obrisiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                obrisi(e);
            }

            private void obrisi(ActionEvent e) {
                int red = krf.getjTableStavke().getSelectedRow();
                if(red == -1){
                    JOptionPane.showMessageDialog(krf, "Morate izabrati stavku za brisanje.");
                }else{
                    ModelTabeleStavkeRacuna mts = (ModelTabeleStavkeRacuna) krf.getjTableStavke().getModel();
                    StavkaRacuna sr = mts.getLista().get(red);
                    mts.obrisi(sr);
                }
                
            }
        });
    }






    private void pripremiFormu(FormaMod mod) {
        
        switch (mod) {
            case KREIRAJ:
                krf.getjButtonPromeni().setVisible(false);
                krf.getjTextFieldID().setEnabled(false);
                krf.getjButtonKreiraj().setVisible(true);
                krf.getjButtonKreiraj().setEnabled(true);
                
                
                krf.getjTextFieldZaposleni().setEnabled(false);
                krf.getjTextFieldZaposleni().setText(ulogovani.getIme()+" "+ulogovani.getPrezime());
                //
                
                break;
            case IZMENI:
                krf.getjButtonPromeni().setVisible(true);
                krf.getjButtonPromeni().setEnabled(true);
                krf.getjButtonKreiraj().setVisible(false);
                krf.getjTextFieldID().setEnabled(false);
        
        
                Racun r = (Racun) cordinator.Cordinator.getInstance().vratiParam("racun_za_izmenu");
                
                
                ModelTabeleStavkeRacuna mts1 = new ModelTabeleStavkeRacuna(r.getStavke());
                krf.getjTableStavke().setModel(mts1);
                
                krf.getjTextFieldZaposleni().setText(ulogovani.getIme()+" "+ulogovani.getPrezime());
                krf.getjTextFieldID().setText(r.getIdRacun()+"");
                krf.getjComboBoxKlijent().setSelectedItem(r.getKlijent());
                SimpleDateFormat formater = new SimpleDateFormat("dd.MM.yyyy");
                String datumString = formater.format(r.getDatum());
                krf.getjTextFieldDatum().setText(datumString);
                
                break;
            default:
                throw new AssertionError();
        }
        
    }

   

    

}
