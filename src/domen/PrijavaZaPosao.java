/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.time.LocalDate;
import java.util.Objects;
import tipovi.DatumPrijave;

/**
 *
 * @author radule
 */
public class PrijavaZaPosao {
    private String SifraPrijave;
    private DatumPrijave DatumPrijave;
    private LocalDate PrijavaDo;
    private Gradjanin Gradjanin;
    private Radnja Radnja;
    private RadnoMesto RadnoMesto;

    public PrijavaZaPosao() {
    }

    public PrijavaZaPosao(String SifraPrijave, DatumPrijave DatumPrijave, LocalDate PrijavaDo, Gradjanin Gradjanin, Radnja Radnja, RadnoMesto RadnoMesto) {
        this.SifraPrijave = SifraPrijave;
        this.DatumPrijave = DatumPrijave;
        this.PrijavaDo = PrijavaDo;
        this.Gradjanin = Gradjanin;
        this.Radnja = Radnja;
        this.RadnoMesto = RadnoMesto;
    }

    public String getSifraPrijave() {
        return SifraPrijave;
    }

    public void setSifraPrijave(String SifraPrijave) {
        this.SifraPrijave = SifraPrijave;
    }

    public DatumPrijave getDatumPrijave() {
        return DatumPrijave;
    }

    public void setDatumPrijave(DatumPrijave DatumPrijave) {
        this.DatumPrijave = DatumPrijave;
    }

    public LocalDate getPrijavaDo() {
        return PrijavaDo;
    }

    public void setPrijavaDo(LocalDate PrijavaDo) {
        this.PrijavaDo = PrijavaDo;
    }

    public Gradjanin getGradjanin() {
        return Gradjanin;
    }

    public void setGradjanin(Gradjanin Gradjanin) {
        this.Gradjanin = Gradjanin;
    }

    public Radnja getRadnja() {
        return Radnja;
    }

    public void setRadnja(Radnja Radnja) {
        this.Radnja = Radnja;
    }

    public RadnoMesto getRadnoMesto() {
        return RadnoMesto;
    }

    public void setRadnoMesto(RadnoMesto RadnoMesto) {
        this.RadnoMesto = RadnoMesto;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        //hash = 23 * hash + this.SifraPrijave;
        hash = 23 * hash + Objects.hashCode(this.DatumPrijave);
        hash = 23 * hash + Objects.hashCode(this.PrijavaDo);
        hash = 23 * hash + Objects.hashCode(this.Gradjanin);
        hash = 23 * hash + Objects.hashCode(this.Radnja);
        hash = 23 * hash + Objects.hashCode(this.RadnoMesto);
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
        final PrijavaZaPosao other = (PrijavaZaPosao) obj;
        if (!this.SifraPrijave.equals(other.SifraPrijave)) {
            return false;
        }
        if (!Objects.equals(this.DatumPrijave, other.DatumPrijave)) {
            return false;
        }
        if (!Objects.equals(this.PrijavaDo, other.PrijavaDo)) {
            return false;
        }
        if (!Objects.equals(this.Gradjanin, other.Gradjanin)) {
            return false;
        }
        if (!Objects.equals(this.Radnja, other.Radnja)) {
            return false;
        }
        return Objects.equals(this.RadnoMesto, other.RadnoMesto);
    }

    @Override
    public String toString() {
        return "PrijavaZaPosao{" + "SifraPrijave=" + SifraPrijave + ", DatumPrijave=" + DatumPrijave + ", PrijavaDo=" + PrijavaDo + ", Gradjanin=" + Gradjanin + ", Radnja=" + Radnja + ", RadnoMesto=" + RadnoMesto + '}';
    }
}
