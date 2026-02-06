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
public class Radnja {
    private String RadnjaID;
    private String NazivRadnje;

    public Radnja() {
    }

    public Radnja(String RadnjaID, String NazivRadnje) {
        this.RadnjaID = RadnjaID;
        this.NazivRadnje = NazivRadnje;
    }

    public String getRadnjaID() {
        return RadnjaID;
    }

    public void setRadnjaID(String RadnjaID) {
        this.RadnjaID = RadnjaID;
    }

    public String getNazivRadnje() {
        return NazivRadnje;
    }

    public void setNazivRadnje(String NazivRadnje) {
        this.NazivRadnje = NazivRadnje;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 97 * hash + Objects.hashCode(this.RadnjaID);
        hash = 97 * hash + Objects.hashCode(this.NazivRadnje);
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
        final Radnja other = (Radnja) obj;
        if (!Objects.equals(this.RadnjaID, other.RadnjaID)) {
            return false;
        }
        return Objects.equals(this.NazivRadnje, other.NazivRadnje);
    }

    @Override
    public String toString() {
        return "Radnja{" + "RadnjaID=" + RadnjaID + ", NazivRadnje=" + NazivRadnje + '}';
    }
}
