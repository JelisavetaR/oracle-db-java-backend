/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.time.LocalDate;

/**
 *
 * @author radule
 */
public class Ugovor {
    private String brUgovora;
    private LocalDate datum;
    private String tipUgovora;
    private String pib;
    private Gradjanin gradjanin;
    private Mesto mesto;
    private PrijavaZaPosao prijava;

    public Ugovor() {
    }

    public Ugovor(String brUgovora, LocalDate datum, String tipUgovora, String pib, Gradjanin gradjanin, Mesto mesto, PrijavaZaPosao prijava) {
        this.brUgovora = brUgovora;
        this.datum = datum;
        this.tipUgovora = tipUgovora;
        this.pib = pib;
        this.gradjanin = gradjanin;
        this.mesto = mesto;
        this.prijava = prijava;
    }

    public String getBrUgovora() {
        return brUgovora;
    }

    public void setBrUgovora(String brUgovora) {
        this.brUgovora = brUgovora;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public String getTipUgovora() {
        return tipUgovora;
    }

    public void setTipUgovora(String tipUgovora) {
        this.tipUgovora = tipUgovora;
    }

    public String getPib() {
        return pib;
    }

    public void setPib(String pib) {
        this.pib = pib;
    }

    public Gradjanin getGradjanin() {
        return gradjanin;
    }

    public void setGradjanin(Gradjanin gradjanin) {
        this.gradjanin = gradjanin;
    }

    public Mesto getMesto() {
        return mesto;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }

    public PrijavaZaPosao getPrijava() {
        return prijava;
    }

    public void setPrijava(PrijavaZaPosao prijava) {
        this.prijava = prijava;
    }
    
    

}
