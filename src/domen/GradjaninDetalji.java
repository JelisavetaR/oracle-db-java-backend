/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.time.LocalDate;
import tipovi.LicniPodaci;

/**
 *
 * @author radule
 */
public class GradjaninDetalji {
    private String jmbg;
    private LicniPodaci licnipod;
    private LocalDate datumRodjenja;
    private LocalDate datumPromene;
    private Adresa Adresa;

    public GradjaninDetalji() {
    }

    public GradjaninDetalji(String jmbg, LicniPodaci licnipod, LocalDate datumRodjenja, LocalDate datumPromene, Adresa Adresa) {
        this.jmbg = jmbg;
        this.licnipod = licnipod;
        this.datumRodjenja = datumRodjenja;
        this.datumPromene = datumPromene;
        this.Adresa = Adresa;
    }

    public String getJmbg() {
        return jmbg;
    }

    public void setJmbg(String jmbg) {
        this.jmbg = jmbg;
    }

    public LicniPodaci getLicnipod() {
        return licnipod;
    }

    public void setLicnipod(LicniPodaci licnipod) {
        this.licnipod = licnipod;
    }

    public LocalDate getDatumRodjenja() {
        return datumRodjenja;
    }

    public void setDatumRodjenja(LocalDate datumRodjenja) {
        this.datumRodjenja = datumRodjenja;
    }

    public LocalDate getDatumPromene() {
        return datumPromene;
    }

    public void setDatumPromene(LocalDate datumPromene) {
        this.datumPromene = datumPromene;
    }

    public Adresa getAdresa() {
        return Adresa;
    }

    public void setAdresa(Adresa Adresa) {
        this.Adresa = Adresa;
    }
    
    
    
    
}
