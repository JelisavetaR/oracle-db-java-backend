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
public class PolicijskaStanica {
    private int SifraPS;
    private String NazivPS;

    public PolicijskaStanica() {
    }

    public PolicijskaStanica(int SifraPS, String NazivPS) {
        this.SifraPS = SifraPS;
        this.NazivPS = NazivPS;
    }

    public int getSifraPS() {
        return SifraPS;
    }

    public void setSifraPS(int SifraPS) {
        this.SifraPS = SifraPS;
    }

    public String getNazivPS() {
        return NazivPS;
    }

    public void setNazivPS(String NazivPS) {
        this.NazivPS = NazivPS;
    }

    @Override
    public String toString() {
        return "PolicijskaStanica{" + "SifraPS=" + SifraPS + ", NazivPS=" + NazivPS + '}';
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 59 * hash + this.SifraPS;
        hash = 59 * hash + Objects.hashCode(this.NazivPS);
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
        final PolicijskaStanica other = (PolicijskaStanica) obj;
        if (this.SifraPS != other.SifraPS) {
            return false;
        }
        return Objects.equals(this.NazivPS, other.NazivPS);
    }
    
    
}
