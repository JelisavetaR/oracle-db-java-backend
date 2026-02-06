/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.util.Objects;

/**
 *
 * @author radule
 */
public class Opstina {
    private Drzava SifraDrzave;
    private Grad SifraGrada;
    private String SifraOpstine ;
    private String NazivOpstine;

    public Opstina() {
    }
    
    public Opstina(Drzava SifraDrzave, Grad SifraGrada, String SifraOpstine) {
        this.SifraDrzave = SifraDrzave;
        this.SifraGrada = SifraGrada;
        this.SifraOpstine = SifraOpstine;
    }

    public Opstina(Drzava SifraDrzave, Grad SifraGrada, String SifraOpstine, String NazivOpstine) {
        this.SifraDrzave = SifraDrzave;
        this.SifraGrada = SifraGrada;
        this.SifraOpstine = SifraOpstine;
        this.NazivOpstine = NazivOpstine;
    }

    public Drzava getSifraDrzave() {
        return SifraDrzave;
    }

    public void setSifraDrzave(Drzava SifraDrzave) {
        this.SifraDrzave = SifraDrzave;
    }

    public Grad getSifraGrada() {
        return SifraGrada;
    }

    public void setSifraGrada(Grad SifraGrada) {
        this.SifraGrada = SifraGrada;
    }

    public String getSifraOpstine() {
        return SifraOpstine;
    }

    public void setSifraOpstine(String SifraOpstine) {
        this.SifraOpstine = SifraOpstine;
    }

    public String getNazivOpstine() {
        return NazivOpstine;
    }

    public void setNazivOpstine(String NazivOpstine) {
        this.NazivOpstine = NazivOpstine;
    }

    @Override
    public String toString() {
        return "Opstina{" + "SifraDrzave=" + SifraDrzave + ", SifraGrada=" + SifraGrada + ", SifraOpstine=" + SifraOpstine + ", NazivOpstine=" + NazivOpstine + '}';
    }
    
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 67 * hash + Objects.hashCode(this.SifraDrzave);
        hash = 67 * hash + Objects.hashCode(this.SifraGrada);
        //hash = 67 * hash + this.SifraOpstine;
        hash = 67 * hash + Objects.hashCode(this.NazivOpstine);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Opstina other = (Opstina) obj;
        if (!this.SifraOpstine.equals(other.SifraOpstine)) {
            return false;
        }
        if (!Objects.equals(this.NazivOpstine, other.NazivOpstine)) {
            return false;
        }
        if (!Objects.equals(this.SifraDrzave, other.SifraDrzave)) {
            return false;
        }
        return Objects.equals(this.SifraGrada, other.SifraGrada);
    }
    
    
}
