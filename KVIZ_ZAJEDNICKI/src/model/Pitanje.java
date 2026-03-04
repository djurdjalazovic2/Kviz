/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author admin
 */
public class Pitanje implements Serializable{
    
    private String pitanje;
    private List<String> ponudjeniOdgovori;
    private int idTacan;
    private int sekunde;
    public Pitanje() {
    }

    public Pitanje(String pitanje, List<String> ponudjeniOdgovori, int idTacan) {
        this.pitanje = pitanje;
        this.ponudjeniOdgovori = ponudjeniOdgovori;
        this.idTacan = idTacan;
    }

    
    public String getPitanje() {
        return pitanje;
    }

    public void setPitanje(String pitanje) {
        this.pitanje = pitanje;
    }

    public List<String> getPonudjeniOdgovori() {
        return ponudjeniOdgovori;
    }

    public void setPonudjeniOdgovori(List<String> ponudjeniOdgovori) {
        this.ponudjeniOdgovori = ponudjeniOdgovori;
    }

    public int getIdTacan() {
        return idTacan;
    }

    public void setIdTacan(int idTacan) {
        this.idTacan = idTacan;
    }

    public int getSekunde() {
        return sekunde;
    }

    public void setSekunde(int sekunde) {
        this.sekunde = sekunde;
    }
    
    
    
}
