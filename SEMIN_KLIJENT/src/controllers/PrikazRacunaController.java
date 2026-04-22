/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;


import domen.Racun;
import domen.StavkaRacuna;
import forme.PrikazRacunaForma;
import forme.model.ModelTabeleRacun;
import forme.model.ModelTabeleStavkeRacuna;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author LC230822
 */
public class PrikazRacunaController {
    
    private final PrikazRacunaForma prf;

    public PrikazRacunaController(PrikazRacunaForma prf) {
        this.prf = prf;
        addActionListeners();
        addMouseListener();
    }
    
    
    public void otvoriFormu() {
        pripremiFormu();
        prf.setVisible(true);
    }
    
    public void pripremiFormu() {
        List<Racun> racuni = komunikacija.Komunikacija.getInstance().ucitajListuRacuna();

        for (Racun r : racuni) {
            List<StavkaRacuna> stavke = Komunikacija.getInstance().ucitajListuStavki(r.getIdRacun());
            r.setStavke(stavke);
        }
        
        ModelTabeleRacun mtr = new ModelTabeleRacun(racuni);
        prf.getjTableRacun().setModel(mtr);

        List<StavkaRacuna> stavke = new ArrayList<>();
        ModelTabeleStavkeRacuna mtsr = new ModelTabeleStavkeRacuna(stavke);
        prf.getjTableStavkeRacuna().setModel(mtsr);
    }

    private void addActionListeners() {
        
       prf.btnPromeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = prf.getjTableRacun().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(prf, "Sistem ne može da nađe račun.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleRacun mtr = (ModelTabeleRacun) prf.getjTableRacun().getModel();
                    Racun r = mtr.getLista().get(red);
                    
                    List<StavkaRacuna> stavke = Komunikacija.getInstance().ucitajListuStavki(r.getIdRacun());
                    r.setStavke(stavke);
                    JOptionPane.showMessageDialog(prf, "Sistem je našao račun.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    cordinator.Cordinator.getInstance().dodajParam("racun_za_izmenu", r);
                    cordinator.Cordinator.getInstance().otvoriIzmeniRacunFormu();
                }
            }
        });
       
       
        prf.btnPretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String klijent = prf.getjTextFieldKlijent().getText().trim();
                String stomatolog = prf.getjTextFieldStomatolog().getText().trim();
                String usluga = prf.getjTextFieldUsluga().getText().trim();
                String datumS = prf.getjTextFieldDatum().getText().trim();
                Date datum = null;
                    if (!datumS.isEmpty()) {
    
                    try {
                        datum = (new SimpleDateFormat("dd.MM.yyyy")).parse(datumS);
                    } catch (ParseException ex) {
                        Logger.getLogger(PrikazRacunaController.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    }
                ModelTabeleRacun mtr = (ModelTabeleRacun) prf.getjTableRacun().getModel();
                mtr.pretrazi(klijent,stomatolog,datum, usluga);
                
                if (mtr.getRowCount() > 0) {
                    JOptionPane.showMessageDialog(prf, "Sistem je našao račune po zadatim kriterijumima.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(prf, "Sistem ne može da nađe račune po zadatim kriterijumima.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        
        prf.btnResetujAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                pripremiFormu();
            }
        });
         
        
    }

    private void addMouseListener() {
        
        prf.getjTableRacun().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int red = prf.getjTableRacun().getSelectedRow();
                if(red != -1){
                    ModelTabeleRacun mtr = (ModelTabeleRacun) prf.getjTableRacun().getModel();
                    Racun r = mtr.getLista().get(red);
                    List<StavkaRacuna> stavke = komunikacija.Komunikacija.getInstance().ucitajListuStavki(r.getIdRacun());
                    ModelTabeleStavkeRacuna mtsr = new ModelTabeleStavkeRacuna(stavke);
                    prf.getjTableStavkeRacuna().setModel(mtsr);
                }
            }
            
        });
        
    }
}
