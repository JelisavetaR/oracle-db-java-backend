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
public class Drzava {
    private String SifraDrzave; 
    private String NazivDrzave;

    public Drzava() {
    }

    public Drzava(String SifraDrzave) {
        this.SifraDrzave = SifraDrzave;
    }
    
    public Drzava(String SifraDrzave, String NazivDrzave) {
        this.SifraDrzave = SifraDrzave;
        this.NazivDrzave = NazivDrzave;
    }

    public String getSifraDrzave() {
        return SifraDrzave;
    }

    public void setSifraDrzave(String SifraDrzave) {
        this.SifraDrzave = SifraDrzave;
    }

    public String getNazivDrzave() {
        return NazivDrzave;
    }

    public void setNazivDrzave(String NazivDrzave) {
        this.NazivDrzave = NazivDrzave;
    }

    @Override
    public String toString() {
        return "Drzava{" + "SifraDrzave=" + SifraDrzave + ", NazivDrzave=" + NazivDrzave + '}';
    }

    
    @Override
    public int hashCode() {
        int hash = 7;
        //hash = 89 * hash + this.SifraDrzave;
        hash = 89 * hash + Objects.hashCode(this.NazivDrzave);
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
        final Drzava other = (Drzava) obj;
        if (!this.SifraDrzave.equals(other.SifraDrzave)) {
            return false;
        }
        return Objects.equals(this.NazivDrzave, other.NazivDrzave);
    }
    
    
}
