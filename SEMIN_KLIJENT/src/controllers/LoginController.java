/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import cordinator.Cordinator;
import domen.Stomatolog;
import forme.LoginForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author LC230822
 */
public class LoginController {
    
    private final LoginForma lf;

    public LoginController(LoginForma lf) {
        this.lf = lf;
        addActionListeners();
    }
    
    private void addActionListeners(){
        
        lf.loginAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               prijava(e);
            }

            private void prijava(ActionEvent e) {
                String korisnickoIme = lf.getjTextFieldUsername().getText().trim();
                String sifra = String.valueOf(lf.getjPasswordField1().getPassword());
                
                komunikacija.Komunikacija.getInstance().konekcija();
                Stomatolog ulogovani = komunikacija.Komunikacija.getInstance().login(korisnickoIme, sifra);
                
                if(ulogovani == null){
                    JOptionPane.showMessageDialog(lf, "Korisničko ime i šifra nisu ispravni.", "GREŠKA", JOptionPane.ERROR_MESSAGE);
                    JOptionPane.showMessageDialog(lf,"Ne može da se otvori glavna forma i meni.", "GREŠKA",JOptionPane.ERROR_MESSAGE);
                }else{
                    Cordinator.getInstance().setUlogovani(ulogovani);
                    JOptionPane.showMessageDialog(lf, "Korisničko ime i šifra su ispravni.", "USPESNO", JOptionPane.INFORMATION_MESSAGE);
                    Cordinator.getInstance().otvoriGlavnuFormu();
                    lf.dispose();
                }
            }
        });
        
    }

    public void otvoriFormu() {
        lf.setVisible(true);
    }
    
}
