/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Stomatolog;
import forme.PrikazStomatologaForma;
import forme.model.ModelTabeleStomatolozi;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author LC230822
 */
public class PrikazStomatologaController {
    private final PrikazStomatologaForma psf;

    public PrikazStomatologaController(PrikazStomatologaForma psf) {
        this.psf = psf;
        addActionListeners();
    }

    public void otvoriFormu() {
        pripremiFormu();
        psf.setVisible(true);
    }

    public void pripremiFormu() {
        List<Stomatolog> lista = komunikacija.Komunikacija.getInstance().ucitajListuStomatologa();
        ModelTabeleStomatolozi mts = new ModelTabeleStomatolozi(lista);
        psf.getjTableStomatolozi().setModel(mts);
        
    }

    private void addActionListeners() {
        
        psf.btnObrisiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = psf.getjTableStomatolozi().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(psf, "Sistem ne može da obriše stomatologa.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleStomatolozi mts = (ModelTabeleStomatolozi) psf.getjTableStomatolozi().getModel();
                    Stomatolog s = mts.getLista().get(red);
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiStomatologa(s);
                        JOptionPane.showMessageDialog(psf, "Sistem je obrisao stomatologa.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(psf, "Sistem ne može da obriše stomatologa.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    }
                    
                }
            }
        });
        
        
        psf.btnPromeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = psf.getjTableStomatolozi().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(psf, "Sistem ne može da nadje stomatologa.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleStomatolozi mts = (ModelTabeleStomatolozi) psf.getjTableStomatolozi().getModel();
                    Stomatolog s = mts.getLista().get(red);
                    cordinator.Cordinator.getInstance().dodajParam("stomatolog", s);
                    cordinator.Cordinator.getInstance().otvoriIzmeniStomatologaFormu();
                }
            }
        });
        
        
         psf.btnPretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime = psf.getjTextFieldIme().getText().trim();
                String prezime = psf.getjTextFieldPrezime().getText().trim();
                String korIme = psf.getjTextFieldKorIme().getText().trim();
                ModelTabeleStomatolozi mts = (ModelTabeleStomatolozi) psf.getjTableStomatolozi().getModel();
                mts.pretrazi(ime, prezime, korIme);
                
            }
        });
         
         psf.btnResetujAddActionListener(new ActionListener() {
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
