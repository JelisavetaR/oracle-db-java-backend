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
public class Grad {
    private Drzava Drzava;
    private String SifraGrada;
    private String NazivGrada;

    public Grad() {
    }
    
    public Grad(Drzava Drzava, String SifraGrada) {
        this.Drzava = Drzava;
        this.SifraGrada = SifraGrada;
    }

    public Grad(Drzava Drzava, String SifraGrada, String NazivGrada) {
        this.Drzava = Drzava;
        this.SifraGrada = SifraGrada;
        this.NazivGrada = NazivGrada;
    }

    public Drzava getDrzava() {
        return Drzava;
    }

    public void setDrzava(Drzava Drzava) {
        this.Drzava = Drzava;
    }

    public String getSifraGrada() {
        return SifraGrada;
    }

    public void setSifraGrada(String SifraGrada) {
        this.SifraGrada = SifraGrada;
    }

    public String getNazivGrada() {
        return NazivGrada;
    }

    public void setNazivGrada(String NazivGrada) {
        this.NazivGrada = NazivGrada;
    }

    @Override
    public String toString() {
        return "Grad{" + "Drzava=" + Drzava + ", SifraGrada=" + SifraGrada + ", NazivGrada=" + NazivGrada + '}';
    }
    
    

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 19 * hash + Objects.hashCode(this.Drzava);
        //hash = 19 * hash + this.SifraGrada;
        hash = 19 * hash + Objects.hashCode(this.NazivGrada);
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
        final Grad other = (Grad) obj;
        if (!this.SifraGrada.equals(other.SifraGrada)) {
            return false;
        }
        if (!Objects.equals(this.NazivGrada, other.NazivGrada)) {
            return false;
        }
        return Objects.equals(this.Drzava, other.Drzava);
    }
    
    
}
