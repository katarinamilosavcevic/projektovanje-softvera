/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;


import domen.StrSprema;
import forme.PrikazStrSpremeForma;
import forme.model.ModelTabeleStomatolozi;
import forme.model.ModelTabeleStrSprema;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author LC230822
 */
public class PrikazStrSpremeController {
    
    private final PrikazStrSpremeForma pssf;

    public PrikazStrSpremeController(PrikazStrSpremeForma pssf) {
        this.pssf = pssf;
        addActionListeners();
    }

    public void otvoriFormu() {
        pripremiFormu();
        pssf.setVisible(true);
    }

    public void pripremiFormu() {
        List<StrSprema> lista = komunikacija.Komunikacija.getInstance().ucitajListuStrSprema();
        ModelTabeleStrSprema mts = new ModelTabeleStrSprema(lista);
        pssf.getjTableStrSpreme().setModel(mts);
        
    }

    private void addActionListeners() {
         pssf.btnObrisiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pssf.getjTableStrSpreme().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(pssf, "Sistem ne može da obriše stručnu spremu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleStrSprema mtss = (ModelTabeleStrSprema) pssf.getjTableStrSpreme().getModel();
                    StrSprema ss = mtss.getLista().get(red);
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiStrSpremu(ss);
                        JOptionPane.showMessageDialog(pssf, "Sistem je obrisao stručnu spremu.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(pssf, "Sistem ne može da obriše stručnu spremu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                    
                }
            }
        });
        
        
        pssf.btnPromeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pssf.getjTableStrSpreme().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(pssf, "Sistem ne može da nadje stručnu spremu.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleStrSprema mtss = (ModelTabeleStrSprema) pssf.getjTableStrSpreme().getModel();
                    StrSprema ss = mtss.getLista().get(red);
                    cordinator.Cordinator.getInstance().dodajParam("strsprema", ss);
                    cordinator.Cordinator.getInstance().otvoriIzmeniStrSpremuFormu();
                }
            }
        });
        
        
         pssf.btnPretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String naziv = pssf.getjTextFieldNaziv().getText().trim();
                
                ModelTabeleStrSprema mtss = (ModelTabeleStrSprema) pssf.getjTableStrSpreme().getModel();
                mtss.pretrazi(naziv);
                
            }
        });
         
         pssf.btnResetujAddActionListener(new ActionListener() {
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
