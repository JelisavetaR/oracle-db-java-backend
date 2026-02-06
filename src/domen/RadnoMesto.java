/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

/**
 *
 * @author radule
 */
public class RadnoMesto {
    private String SifraRadnogMesta;
    private String NazivRM;

    public RadnoMesto() {
    }

    public RadnoMesto(String SifraRadnogMesta, String NazivRM) {
        this.SifraRadnogMesta = SifraRadnogMesta;
        this.NazivRM = NazivRM;
    }

    public String getSifraRadnogMesta() {
        return SifraRadnogMesta;
    }

    public void setSifraRadnogMesta(String SifraRadnogMesta) {
        this.SifraRadnogMesta = SifraRadnogMesta;
    }

    public String getNazivRM() {
        return NazivRM;
    }

    public void setNazivRM(String NazivRM) {
        this.NazivRM = NazivRM;
    }

    @Override
    public String toString() {
        return "RadnoMesto{" + "SifraRadnogMesta=" + SifraRadnogMesta + ", NazivRM=" + NazivRM + '}';
    }
    
    
}
