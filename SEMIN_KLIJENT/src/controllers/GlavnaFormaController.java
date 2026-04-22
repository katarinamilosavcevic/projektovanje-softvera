/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Stomatolog;
import forme.GlavnaForma;

/**
 *
 * @author LC230822
 */
public class GlavnaFormaController {
    
    private final GlavnaForma gf;
    

    public GlavnaFormaController(GlavnaForma gf) {
        this.gf = gf;
        addActionListeners();
    }

    private void addActionListeners() {
       
        //TODO   
        
    }

    public void otvoriFormu() {
        Stomatolog ulogovani = cordinator.Cordinator.getInstance().getUlogovani();
        String imePrezime = ulogovani.getIme()+" "+ulogovani.getPrezime();
        gf.setVisible(true);
        gf.getjLabelUlogovani().setText(imePrezime);
    }
            
}
