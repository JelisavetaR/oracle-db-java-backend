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
public class PotvrdaOsiguranja {

    private String delovodniBroj;
    private LocalDate vremeZavodjenja;
    private LocalDate datumPocetka;
    private String radnoVreme;
    private String vrstaZaposlenja;
    private LocalDate datumPodnosenja;

    private Primalac primalac;       
    private TipOsiguranja tip;       
    private OsnovaOsiguranja osnova; 
    private Zanimanje zanimanje;    

    private Gradjanin gradjanin;    
    private Gradjanin poslodavac;   
    private Ugovor ugovor;         

    private byte[] slika1;
    private byte[] slika2;
    private byte[] slika3;

    public PotvrdaOsiguranja() {
    }

    public PotvrdaOsiguranja(String delovodniBroj, LocalDate vremeZavodjenja, LocalDate datumPocetka, String radnoVreme, String vrstaZaposlenja, LocalDate datumPodnosenja, Primalac primalac, TipOsiguranja tip, OsnovaOsiguranja osnova, Zanimanje zanimanje, Gradjanin gradjanin, Gradjanin poslodavac, Ugovor ugovor, byte[] slika1, byte[] slika2, byte[] slika3) {
        this.delovodniBroj = delovodniBroj;
        this.vremeZavodjenja = vremeZavodjenja;
        this.datumPocetka = datumPocetka;
        this.radnoVreme = radnoVreme;
        this.vrstaZaposlenja = vrstaZaposlenja;
        this.datumPodnosenja = datumPodnosenja;
        this.primalac = primalac;
        this.tip = tip;
        this.osnova = osnova;
        this.zanimanje = zanimanje;
        this.gradjanin = gradjanin;
        this.poslodavac = poslodavac;
        this.ugovor = ugovor;
        this.slika1 = slika1;
        this.slika2 = slika2;
        this.slika3 = slika3;
    }

    public String getDelovodniBroj() {
        return delovodniBroj;
    }

    public void setDelovodniBroj(String delovodniBroj) {
        this.delovodniBroj = delovodniBroj;
    }

    public LocalDate getVremeZavodjenja() {
        return vremeZavodjenja;
    }

    public void setVremeZavodjenja(LocalDate vremeZavodjenja) {
        this.vremeZavodjenja = vremeZavodjenja;
    }

    public LocalDate getDatumPocetka() {
        return datumPocetka;
    }

    public void setDatumPocetka(LocalDate datumPocetka) {
        this.datumPocetka = datumPocetka;
    }

    public String getRadnoVreme() {
        return radnoVreme;
    }

    public void setRadnoVreme(String radnoVreme) {
        this.radnoVreme = radnoVreme;
    }

    public String getVrstaZaposlenja() {
        return vrstaZaposlenja;
    }

    public void setVrstaZaposlenja(String vrstaZaposlenja) {
        this.vrstaZaposlenja = vrstaZaposlenja;
    }

    public LocalDate getDatumPodnosenja() {
        return datumPodnosenja;
    }

    public void setDatumPodnosenja(LocalDate datumPodnosenja) {
        this.datumPodnosenja = datumPodnosenja;
    }

    public Primalac getPrimalac() {
        return primalac;
    }

    public void setPrimalac(Primalac primalac) {
        this.primalac = primalac;
    }

    public TipOsiguranja getTip() {
        return tip;
    }

    public void setTip(TipOsiguranja tip) {
        this.tip = tip;
    }

    public OsnovaOsiguranja getOsnova() {
        return osnova;
    }

    public void setOsnova(OsnovaOsiguranja osnova) {
        this.osnova = osnova;
    }

    public Zanimanje getZanimanje() {
        return zanimanje;
    }

    public void setZanimanje(Zanimanje zanimanje) {
        this.zanimanje = zanimanje;
    }

    public Gradjanin getGradjanin() {
        return gradjanin;
    }

    public void setGradjanin(Gradjanin gradjanin) {
        this.gradjanin = gradjanin;
    }

    public Gradjanin getPoslodavac() {
        return poslodavac;
    }

    public void setPoslodavac(Gradjanin poslodavac) {
        this.poslodavac = poslodavac;
    }

    public Ugovor getUgovor() {
        return ugovor;
    }

    public void setUgovor(Ugovor ugovor) {
        this.ugovor = ugovor;
    }

    public byte[] getSlika1() {
        return slika1;
    }

    public void setSlika1(byte[] slika1) {
        this.slika1 = slika1;
    }

    public byte[] getSlika2() {
        return slika2;
    }

    public void setSlika2(byte[] slika2) {
        this.slika2 = slika2;
    }

    public byte[] getSlika3() {
        return slika3;
    }

    public void setSlika3(byte[] slika3) {
        this.slika3 = slika3;
    }

}
