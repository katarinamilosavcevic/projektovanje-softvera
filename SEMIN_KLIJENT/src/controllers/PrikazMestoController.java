/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Mesto;
import forme.PrikazMestoForma;
import forme.model.ModelTabeleMesta;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author LC230822
 */
public class PrikazMestoController {
    
    private final PrikazMestoForma pmf;

    public PrikazMestoController(PrikazMestoForma pmf) {
        this.pmf = pmf;
        addActionListeners();
    }

    public void otvoriFormu() {
        pripremiFormu();
        pmf.setVisible(true);
    }

    public void pripremiFormu() {
        List<Mesto> lista = komunikacija.Komunikacija.getInstance().ucitajListuMesta();
        ModelTabeleMesta mtm = new ModelTabeleMesta(lista);
        pmf.getjTableMesto().setModel(mtm);
        
    }

    private void addActionListeners() {
       pmf.btnObrisiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pmf.getjTableMesto().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(pmf, "Sistem ne može da obriše mesto.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleMesta mtm = (ModelTabeleMesta) pmf.getjTableMesto().getModel();
                    Mesto m = mtm.getLista().get(red);
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiMesto(m);
                        JOptionPane.showMessageDialog(pmf, "Sistem je obrisao mesto.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(pmf, "Sistem ne može da obriše mesto.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                    
                }
            }
        });
        
        
        pmf.btnPromeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pmf.getjTableMesto().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(pmf, "Sistem ne može da nadje mesto.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleMesta mtm = (ModelTabeleMesta) pmf.getjTableMesto().getModel();
                    Mesto m = mtm.getLista().get(red);
                    cordinator.Cordinator.getInstance().dodajParam("mesto", m);
                    cordinator.Cordinator.getInstance().otvoriIzmeniMestoFormu();
                }
            }
        });
        
        
         pmf.btnPretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String naziv = pmf.getjTextFieldNaziv().getText().trim();
                String drzava = pmf.getjTextFieldDrzava().getText().trim();
                ModelTabeleMesta mtm = (ModelTabeleMesta) pmf.getjTableMesto().getModel();
                mtm.pretrazi(naziv,drzava);
                
            }
        });
         
         pmf.btnResetujAddActionListener(new ActionListener() {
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
