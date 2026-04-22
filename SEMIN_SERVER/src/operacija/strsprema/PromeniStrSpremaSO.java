/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.strsprema;

import domen.StrSprema;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author LC230822
 */
public class PromeniStrSpremaSO extends ApstraktnaGenerickaOperacija {
    
     @Override
    protected void preduslovi(Object param) throws Exception {
        if(param== null || !(param instanceof StrSprema)){
            throw new Exception("Sistem ne može da zapamti strucnu spremu."); 
        }
        
         StrSprema ss = (StrSprema) param;
        if(ss.getNaziv() == null){
            throw new Exception("Sistem ne može da zapamti strucnu spremu."); 
        }}

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.edit((StrSprema) param);
    }
    
    
}
