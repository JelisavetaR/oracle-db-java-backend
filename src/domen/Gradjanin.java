/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.time.LocalDate;
import java.util.Objects;
import tipovi.LicniPodaci;

/**
 *
 * @author radule
 */
public class Gradjanin {

    private String JMBG;
    private String Ime;
    private String Prezime;
    //private String ImeRoditelja;
    private LocalDate DatumRodjenja;
    private LocalDate DatumPromene;
    //private char Pol;
    private Adresa Adresa;
    private LicniPodaci licnipodaci;

    public Gradjanin() {
    }

    public Gradjanin(String JMBG, String Ime, String Prezime, LocalDate DatumRodjenja, LocalDate DatumPromene, Adresa Adresa, LicniPodaci licnipodaci) {
        this.JMBG = JMBG;
        this.Ime = Ime;
        this.Prezime = Prezime;
        this.DatumRodjenja = DatumRodjenja;
        this.DatumPromene = DatumPromene;
        this.Adresa = Adresa;
        this.licnipodaci = licnipodaci;
    }

    public String getJMBG() {
        return JMBG;
    }

    public void setJMBG(String JMBG) {
        this.JMBG = JMBG;
    }

    public String getIme() {
        return Ime;
    }

    public void setIme(String Ime) {
        this.Ime = Ime;
    }

    public String getPrezime() {
        return Prezime;
    }

    public void setPrezime(String Prezime) {
        this.Prezime = Prezime;
    }

    public LocalDate getDatumRodjenja() {
        return DatumRodjenja;
    }

    public void setDatumRodjenja(LocalDate DatumRodjenja) {
        this.DatumRodjenja = DatumRodjenja;
    }

    public LocalDate getDatumPromene() {
        return DatumPromene;
    }

    public void setDatumPromene(LocalDate DatumPromene) {
        this.DatumPromene = DatumPromene;
    }
    public Adresa getAdresa() {
        return Adresa;
    }

    public void setAdresa(Adresa Adresa) {
        this.Adresa = Adresa;
    }

    public LicniPodaci getLicnipodaci() {
        return licnipodaci;
    }

    public void setLicnipodaci(LicniPodaci licnipodaci) {
        this.licnipodaci = licnipodaci;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 59 * hash + Objects.hashCode(this.JMBG);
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
        final Gradjanin other = (Gradjanin) obj;
        return Objects.equals(this.JMBG, other.JMBG);
    }
    
    

    @Override
    public String toString() {
        return Ime + " " + Prezime + " (" + JMBG + ")";
    }

}
