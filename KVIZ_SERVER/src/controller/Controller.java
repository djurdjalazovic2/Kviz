/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.List;
import model.Korisnik;
import model.Pitanje;
import server.ObradaKlijentskihZahteva;

/**
 *
 * @author admin
 */
public class Controller {

    private static Controller instance;
    private int limit = 0;
    private List<Korisnik> korisnici = new ArrayList<>();
    private List<ObradaKlijentskihZahteva> prijavljeni = new ArrayList<>();
    private List<Korisnik> uspesnoPrijavljeni = new ArrayList<>();
    private List<Pitanje> pitanja = new ArrayList<>();

    private Controller() {
        Korisnik k1 = new Korisnik("pera", "pera");
        Korisnik k2 = new Korisnik("Mika", "Mika");
        korisnici.add(k2);
        korisnici.add(k1);

        Korisnik k3 = new Korisnik("Maja", "Maja");
        Korisnik k4 = new Korisnik("Mera", "Mera");
        korisnici.add(k3);
        korisnici.add(k4);
        List<String> ponudjeniOdgovori = new ArrayList<>();
        String a = "5";
        String b= "55";
        String c = "5555";
        ponudjeniOdgovori.add(a);
        ponudjeniOdgovori.add(c);
        ponudjeniOdgovori.add(b);
        Pitanje p1 = new Pitanje("GODINE?", ponudjeniOdgovori, 1);
        Pitanje p2 = new Pitanje("GODINE?", ponudjeniOdgovori, 2);
        Pitanje p3 = new Pitanje("GODINE?", ponudjeniOdgovori, 3);
        
        pitanja.add(p1);
        pitanja.add(p2);
        pitanja.add(p3);
    }

    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public List<Korisnik> getKorisnici() {
        return korisnici;
    }

    public void setKorisnici(List<Korisnik> korisnici) {
        this.korisnici = korisnici;
    }

    public List<ObradaKlijentskihZahteva> getPrijavljeni() {
        return prijavljeni;
    }

    public void setPrijavljeni(List<ObradaKlijentskihZahteva> prijavljeni) {
        this.prijavljeni = prijavljeni;
    }


    public List<Korisnik> getUspesnoPrijavljeni() {
        return uspesnoPrijavljeni;
    }

    public void setUspesnoPrijavljeni(List<Korisnik> uspesnoPrijavljeni) {
        this.uspesnoPrijavljeni = uspesnoPrijavljeni;
    }

    public boolean prijavi(Korisnik k) {

        for(Korisnik p: uspesnoPrijavljeni){
            if(p!=null && p.equals(k))
                return false;
        }
        for(Korisnik p: korisnici){
            if(p!=null && p.equals(k)){
                uspesnoPrijavljeni.add(p);
                return true;
            }
        }
        return false;
    }

    public List<Pitanje> getPitanja() {
        return pitanja;
    }

    public void setPitanja(List<Pitanje> pitanja) {
        this.pitanja = pitanja;
    }

}
