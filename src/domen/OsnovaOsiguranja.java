/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

/**
 *
 * @author radule
 */
public class OsnovaOsiguranja {
    private String sifraOsnove;
    private String nazivOsnove;

    public OsnovaOsiguranja() {
    }

    public OsnovaOsiguranja(String sifraOsnove, String nazivOsnove) {
        this.sifraOsnove = sifraOsnove;
        this.nazivOsnove = nazivOsnove;
    }

    public String getSifraOsnove() {
        return sifraOsnove;
    }

    public void setSifraOsnove(String sifraOsnove) {
        this.sifraOsnove = sifraOsnove;
    }

    public String getNazivOsnove() {
        return nazivOsnove;
    }

    public void setNazivOsnove(String nazivOsnove) {
        this.nazivOsnove = nazivOsnove;
    }
    
    
}
