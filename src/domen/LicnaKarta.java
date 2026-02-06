/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.time.LocalDate;
import java.util.Objects;

/**
 *
 * @author radule
 */
public class LicnaKarta {
    private Gradjanin gradjanin;
    private String BrojDokumenta;
    private LocalDate DatumIzdavanja;
    private LocalDate VaziDo;
    private PolicijskaStanica ps;
    private String ime;

    public LicnaKarta() {
    }

    public LicnaKarta(Gradjanin gradjanin, String BrojDokumenta, LocalDate DatumIzdavanja, LocalDate VaziDo, PolicijskaStanica ps) {
        this.gradjanin = gradjanin;
        this.BrojDokumenta = BrojDokumenta;
        this.DatumIzdavanja = DatumIzdavanja;
        this.VaziDo = VaziDo;
        this.ps = ps;
    }

    public LicnaKarta(Gradjanin gradjanin, String BrojDokumenta, LocalDate DatumIzdavanja, LocalDate VaziDo, PolicijskaStanica ps, String ime) {
        this.gradjanin = gradjanin;
        this.BrojDokumenta = BrojDokumenta;
        this.DatumIzdavanja = DatumIzdavanja;
        this.VaziDo = VaziDo;
        this.ps = ps;
        this.ime = ime;
    }
    

    public Gradjanin getGradjanin() {
        return gradjanin;
    }

    public void setGradjanin(Gradjanin JMBG) {
        this.gradjanin = JMBG;
    }

    public String getBrojDokumenta() {
        return BrojDokumenta;
    }

    public void setBrojDokumenta(String BrojDokumenta) {
        this.BrojDokumenta = BrojDokumenta;
    }

    public LocalDate getDatumIzdavanja() {
        return DatumIzdavanja;
    }

    public void setDatumIzdavanja(LocalDate DatumIzdavanja) {
        this.DatumIzdavanja = DatumIzdavanja;
    }

    public LocalDate getVaziDo() {
        return VaziDo;
    }

    public void setVaziDo(LocalDate VaziDo) {
        this.VaziDo = VaziDo;
    }

    public PolicijskaStanica getPs() {
        return ps;
    }

    public void setPs(PolicijskaStanica ps) {
        this.ps = ps;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }
    

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 29 * hash + Objects.hashCode(this.gradjanin);
        hash = 29 * hash + Objects.hashCode(this.BrojDokumenta);
        hash = 29 * hash + Objects.hashCode(this.DatumIzdavanja);
        hash = 29 * hash + Objects.hashCode(this.VaziDo);
        hash = 29 * hash + Objects.hashCode(this.ps);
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
        final LicnaKarta other = (LicnaKarta) obj;
        if (!Objects.equals(this.gradjanin, other.gradjanin)) {
            return false;
        }
        if (!Objects.equals(this.BrojDokumenta, other.BrojDokumenta)) {
            return false;
        }
        if (!Objects.equals(this.DatumIzdavanja, other.DatumIzdavanja)) {
            return false;
        }
        if (!Objects.equals(this.VaziDo, other.VaziDo)) {
            return false;
        }
        return Objects.equals(this.ps, other.ps);
    }

    @Override
    public String toString() {
        return "LicnaKarta{" + "gradjanin=" + gradjanin + ", BrojDokumenta=" + BrojDokumenta + ", DatumIzdavanja=" + DatumIzdavanja + ", VaziDo=" + VaziDo + ", ps=" + ps + ", ime=" + ime + '}';
    }

    
    
}
