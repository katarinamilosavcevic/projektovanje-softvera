/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;


import domen.Usluga;
import forme.PrikazUslugaForma;
import forme.model.ModelTabeleUsluge;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author LC230822
 */
public class PrikazUslugaController {
    
    private final PrikazUslugaForma puf;

    public PrikazUslugaController(PrikazUslugaForma puf) {
        this.puf = puf;
        addActionListeners();
    }

    public void otvoriFormu() {
       pripremiFormu();
       puf.setVisible(true);
    }

    private void pripremiFormu() {
        List<Usluga> usluge = komunikacija.Komunikacija.getInstance().ucitajListuUsluga();
        ModelTabeleUsluge mtu = new ModelTabeleUsluge(usluge);
        puf.getjTableUsluge().setModel(mtu);
    }

    private void addActionListeners() {
        puf.btnObrisiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = puf.getjTableUsluge().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(puf, "Sistem ne može da obriše uslugu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleUsluge mtu = (ModelTabeleUsluge) puf.getjTableUsluge().getModel();
                    Usluga u = mtu.getLista().get(red);
                    try{
                        Komunikacija.getInstance().obrisiUslugu(u);
                        JOptionPane.showMessageDialog(puf, "Sistem je obrisao uslugu.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(puf, "Sistem ne može da obriše uslugu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                    
                }
            }
        });
        
        
        puf.btnPromeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = puf.getjTableUsluge().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(puf, "Sistem ne može da nadje uslugu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleUsluge mtu = (ModelTabeleUsluge) puf.getjTableUsluge().getModel();
                    Usluga u = mtu.getLista().get(red);
                    cordinator.Cordinator.getInstance().dodajParam("usluga", u);
                    cordinator.Cordinator.getInstance().otvoriIzmeniUslugaFormu();
                }
            }
        });
        
        
         puf.btnPretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String naziv = puf.getjTextFieldNaziv().getText().trim();

                    Double cena = null; 
                    String cenaText = puf.getjTextFieldCena().getText().trim();
                    if (!cenaText.isEmpty()) {
                        cena = Double.parseDouble(cenaText);
                    }

                    ModelTabeleUsluge mtu = (ModelTabeleUsluge) puf.getjTableUsluge().getModel();
                    mtu.pretrazi(naziv, cena);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(puf, "Cena mora biti broj!", "Greška", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    Logger.getLogger(PrikazKlijenataController.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
         
         puf.btnResetujAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                pripremiFormu();
            }
        });

    }
    
    
}
