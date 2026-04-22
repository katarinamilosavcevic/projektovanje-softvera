/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.stomatolog;

import domen.Stomatolog;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author LC230822
 */
public class UcitajStomatologeSO extends ApstraktnaGenerickaOperacija {

    List<Stomatolog> lista;

    public List<Stomatolog> getLista() {
        return lista;
    }
    
    
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        //
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        lista = broker.getAll(new Stomatolog(), "");
    }
    
}
