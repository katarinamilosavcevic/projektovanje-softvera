/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.login;


import domen.Stomatolog;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author LC230822
 */
public class LoginOperacija extends ApstraktnaGenerickaOperacija {

    Stomatolog stomatolog;
    
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param==null || !(param instanceof Stomatolog)){
           throw new Exception("Korisničko ime i šifra nisu ispravni."); 
       }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        List<Stomatolog> sviStomatolozi = broker.getAll((Stomatolog) param, null);
        
        
        if (sviStomatolozi.contains((Stomatolog) param)) {
            for (Stomatolog s : sviStomatolozi) {
                if (s.equals((Stomatolog) param)) {
                    stomatolog = s;
                    return;
                }
            }
        }else{
            stomatolog = null;
        }
    }

    
    public Stomatolog getStomatolog() {
        return stomatolog;
    }
    
    
    
    
}
