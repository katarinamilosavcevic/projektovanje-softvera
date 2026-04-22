/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cordinator;

import controllers.GlavnaFormaController;
import controllers.KreirajKlijentaController;
import controllers.KreirajMestoController;
import controllers.KreirajRacunController;
import controllers.KreirajStomatologController;
import controllers.KreirajUsluguController;
import controllers.LoginController;
import controllers.PrikazKlijenataController;
import controllers.PrikazMestoController;
import controllers.PrikazRacunaController;
import controllers.PrikazStomatologaController;
import controllers.PrikazStrSpremeController;
import controllers.PrikazUslugaController;
import controllers.UbaciStSpremuController;
import domen.Stomatolog;
import forme.FormaMod;
import forme.LoginForma;
import forme.GlavnaForma;
import forme.KreirajKlijentaForma;
import forme.KreirajMestoForma;
import forme.KreirajRacunForma;
import forme.KreirajStomatologForma;
import forme.KreirajUsluguForma;
import forme.PrikazKlijenataForma;
import forme.PrikazMestoForma;
import forme.PrikazRacunaForma;
import forme.PrikazStomatologaForma;
import forme.PrikazStrSpremeForma;
import forme.PrikazUslugaForma;
import forme.UbaciStSpremaForma;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author LC230822
 */
public class Cordinator {
    
    private static Cordinator instance;
    private LoginController loginController;
    private GlavnaFormaController glavnaFormaController;
    private Stomatolog ulogovani;
    private PrikazKlijenataController pkController;
    
    private PrikazRacunaController prController;
    private KreirajKlijentaController kkController;
    private Map<String, Object> parametri;
         
    private UbaciStSpremuController ubaciController;
    private KreirajRacunController kreirajRacunController;
    private KreirajStomatologController ksController;
    private PrikazStomatologaController psController;
    private KreirajUsluguController kuController;
    private PrikazUslugaController puController;
    private KreirajMestoController kmController;
    private PrikazMestoController pmController;
    private PrikazStrSpremeController pssController;
    
    
    public Cordinator() {
        parametri = new HashMap<>();
    }

    public static Cordinator getInstance() {
        if(instance == null){
            instance = new Cordinator();
        }
        return instance;
    }

    
    public void dodajParam(String s, Object o){
        parametri.put(s, o);
    }
    
    public Object vratiParam(String s){
        return parametri.get(s);
    }
    
    
    public void setUlogovani(Stomatolog ulogovani) {
        this.ulogovani = ulogovani;
    }

    public Stomatolog getUlogovani() {
        return ulogovani;
    }

    
    public void otvoriLoginFormu() {
        loginController = new LoginController(new LoginForma());
        loginController.otvoriFormu();
    }

    public void otvoriGlavnuFormu() {
        glavnaFormaController = new GlavnaFormaController(new GlavnaForma());
        glavnaFormaController.otvoriFormu();
    }

    public void otvoriPrikazKlijenataFormu() {
        pkController = new PrikazKlijenataController(new PrikazKlijenataForma());
        pkController.otvoriFormu();
    }

   
    public void otvoriPrikazRacunaFormu() {
        prController = new PrikazRacunaController(new PrikazRacunaForma());
        prController.otvoriFormu();
    }

    public void otvoriKreirajKlijentaFormu() {
        kkController = new KreirajKlijentaController(new KreirajKlijentaForma());
        kkController.otvoriFormu(FormaMod.KREIRAJ);
    }

    public void otvoriIzmeniKlijentaFormu() {
        kkController = new KreirajKlijentaController(new KreirajKlijentaForma());
        kkController.otvoriFormu(FormaMod.IZMENI);
    }

    
    public void otvoriUbaciStSpremu() {
        ubaciController = new UbaciStSpremuController(new UbaciStSpremaForma());
        ubaciController.otvoriFormu(FormaMod.KREIRAJ);
    }

    public void otvoriKreirajRacunFormu() {
        kreirajRacunController = new KreirajRacunController(new KreirajRacunForma());
        kreirajRacunController.setUlogovani(ulogovani);
        kreirajRacunController.otvoriFormu(FormaMod.KREIRAJ);
        
    }

    public void otvoriIzmeniRacunFormu() {
        kreirajRacunController = new KreirajRacunController(new KreirajRacunForma());
        kreirajRacunController.setUlogovani(ulogovani);
        kreirajRacunController.otvoriFormu(FormaMod.IZMENI);
    }

    public void otvoriKreirajStomatologFormu() {
        ksController = new KreirajStomatologController(new KreirajStomatologForma());
        ksController.otvoriFormu(FormaMod.KREIRAJ);
    }

    public void otvoriPrikazStomatologaFormu() {
       psController = new PrikazStomatologaController(new PrikazStomatologaForma());
       psController.otvoriFormu();
    }

    public void otvoriIzmeniStomatologaFormu() {
        ksController = new KreirajStomatologController(new KreirajStomatologForma());
        ksController.otvoriFormu(FormaMod.IZMENI);
    }

    public void otvoriKreirajUsluguFormu() {
       kuController = new KreirajUsluguController(new KreirajUsluguForma());
       kuController.otvoriFormu(FormaMod.KREIRAJ);
    }

    public void otvoriPrikazUslugaForma() {
        puController = new PrikazUslugaController(new PrikazUslugaForma());
        puController.otvoriFormu();
    }

    public void otvoriIzmeniUslugaFormu() {
        kuController = new KreirajUsluguController(new KreirajUsluguForma());
       kuController.otvoriFormu(FormaMod.IZMENI);
    }

    public void otvoriKreirajMestoFormu() {
       kmController = new KreirajMestoController(new KreirajMestoForma());
       kmController.otvoriFormu(FormaMod.KREIRAJ);
    }

    public void otvoriIzmeniMestoFormu() {
        kmController = new KreirajMestoController(new KreirajMestoForma());
        kmController.otvoriFormu(FormaMod.IZMENI);
    }

    public void otvoriPrikazMestoFormu() {
        pmController = new PrikazMestoController(new PrikazMestoForma());
        pmController.otvoriFormu();
    }

    public void otvoriIzmeniStrSpremuFormu() {
        ubaciController = new UbaciStSpremuController(new UbaciStSpremaForma());
        ubaciController.otvoriFormu(FormaMod.IZMENI);
    }

    public void otvoriPrikazStrSpremeFormu() {
        pssController = new PrikazStrSpremeController(new PrikazStrSpremeForma());
        pssController.otvoriFormu();
    }
    
}
