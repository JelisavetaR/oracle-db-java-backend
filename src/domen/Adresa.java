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
public class Adresa {

    private Drzava SifraDrzave;
    private Grad SifraGrada;
    private Opstina SifraOpstine;
    private String SifraAdrese;
    private String NazivUlice;
    private String Broj;

    public Adresa() {
    }

    public Adresa(Drzava SifraDrzave, Grad SifraGrada, Opstina SifraOpstine, String SifraAdrese, String NazivUlice, String Broj) {
        this.SifraDrzave = SifraDrzave;
        this.SifraGrada = SifraGrada;
        this.SifraOpstine = SifraOpstine;
        this.SifraAdrese = SifraAdrese;
        this.NazivUlice = NazivUlice;
        this.Broj = Broj;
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

    public Opstina getSifraOpstine() {
        return SifraOpstine;
    }

    public void setSifraOpstine(Opstina SifraOpstine) {
        this.SifraOpstine = SifraOpstine;
    }

    public String getSifraAdrese() {
        return SifraAdrese;
    }

    public void setSifraAdrese(String SifraAdrese) {
        this.SifraAdrese = SifraAdrese;
    }

    public String getNazivUlice() {
        return NazivUlice;
    }

    public void setNazivUlice(String NazivUlice) {
        this.NazivUlice = NazivUlice;
    }

    public String getBroj() {
        return Broj;
    }

    public void setBroj(String Broj) {
        this.Broj = Broj;
    }

    @Override
    public String toString() {
        String drzavaStr = SifraDrzave != null ? SifraDrzave.getSifraDrzave() : "";
        String gradStr = SifraGrada != null ? SifraGrada.getSifraGrada() : "";
        String opstinaStr = SifraOpstine != null ? SifraOpstine.getSifraOpstine() : "";
        String sifra = SifraAdrese != null ? SifraAdrese : "";
        String ulicaStr = NazivUlice != null ? NazivUlice : "";
        String brojStr = Broj != null ? Broj : "";

        return drzavaStr + " " + gradStr + " " + opstinaStr + " "
                + sifra + " " + ulicaStr + " " + brojStr;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 71 * hash + Objects.hashCode(this.SifraDrzave);
        hash = 71 * hash + Objects.hashCode(this.SifraGrada);
        hash = 71 * hash + Objects.hashCode(this.SifraOpstine);
        hash = 71 * hash + Objects.hashCode(this.NazivUlice);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Adresa other = (Adresa) obj;

        return Objects.equals(this.SifraDrzave, other.SifraDrzave)
                && Objects.equals(this.SifraGrada, other.SifraGrada)
                && Objects.equals(this.SifraOpstine, other.SifraOpstine)
                && Objects.equals(this.SifraAdrese, other.SifraAdrese);
    }
}
