/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import db.DBBroker;
import domen.Adresa;
import domen.Gradjanin;
import domen.GradjaninDetalji;
import domen.GradjaninOsnovno;
import domen.LicnaKarta;
import domen.Mesto;
import domen.OsnovaOsiguranja;
import domen.PolicijskaStanica;
import domen.PotvrdaOsiguranja;
import domen.PrijavaZaPosao;
import domen.Primalac;
import domen.Radnja;
import domen.RadnoMesto;
import domen.TipOsiguranja;
import domen.Ugovor;
import domen.Zanimanje;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import tipovi.DatumPrijave;
import tipovi.LicniPodaci;

/**
 *
 * @author radule
 */
public class Kontroler {

    public static Kontroler instance;
    DBBroker db;

    private Kontroler() {
        db = new DBBroker();
    }

    public static Kontroler getInstance() {
        if (instance == null) {
            instance = new Kontroler();
        }
        return instance;
    }

    public List<LicnaKarta> vratiSveLK() {
        List<LicnaKarta> lista = new ArrayList<>();
        try {
            db.otvoriKonekciju();
            lista = db.selectAllLK();
            db.zatvoriKonekciju();
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public List<Gradjanin> vratiSveGradjane() {
        List<Gradjanin> lista = new ArrayList<>();
        try {
            db.otvoriKonekciju();
            lista = db.selectAllGradjani();
            db.zatvoriKonekciju();
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public void insertLicnaKarta(String jmbg, String brDok, String datizd, String vazido, String sifraPS, String ime) throws SQLException, ClassNotFoundException {
        boolean uspesno = false;
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate datizdavanja = LocalDate.parse(datizd, formater);
        LocalDate datvazido = LocalDate.parse(vazido, formater);

        PolicijskaStanica policSt = new PolicijskaStanica(Integer.parseInt(sifraPS), null);

        Gradjanin g = new Gradjanin(jmbg, null, null, null, null, null, null);

        LicnaKarta lk = new LicnaKarta(g, brDok, datizdavanja, datvazido, policSt, ime);

        db.otvoriKonekciju();
        db.insertLicnaKarta(lk);
        db.commit();
        db.zatvoriKonekciju();
    }

    public void updateLicnaKarta(String jmbgG, String imeG, String brDok, String datizd, String vazido, int polst) throws ClassNotFoundException, SQLException {
        Gradjanin g = new Gradjanin(jmbgG, imeG, null, null, null, null, null);
        PolicijskaStanica ps = new PolicijskaStanica(polst, null);

        DateTimeFormatter formater = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate datizdavanja = LocalDate.parse(datizd, formater);

        LocalDate datvazido = LocalDate.parse(vazido, formater);

        LicnaKarta lk = new LicnaKarta(g, brDok, datizdavanja, datvazido, ps, imeG);

        db.otvoriKonekciju();
        db.updateLicnaKarta(lk);
        db.commit();
        db.zatvoriKonekciju();
    }

    public boolean updateJMBG(LicnaKarta lk) {
        boolean uspesno = false;
        try {
            db.otvoriKonekciju();
            uspesno = db.updateJMBG(lk);
            db.commit();
            db.zatvoriKonekciju();
        } catch (SQLException | ClassNotFoundException ex) {
            //Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return uspesno;
    }

    public List<Adresa> vratiSveAdrese() {
        List<Adresa> lista = new ArrayList<>();
        try {
            db.otvoriKonekciju();
            lista = db.selectAllAdrese();
            db.zatvoriKonekciju();
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public void deleteGradjanin(Gradjanin gradjanin) throws SQLException, ClassNotFoundException {
        db.otvoriKonekciju();
        db.deleteGradjanin(gradjanin);
        db.commit();
        db.zatvoriKonekciju();
    }

    public void updateGradjanin(String jmbg, String ime, String prezime, String datrodjstr, String datprString, Adresa adresa, String imeRoditelja, String pol) throws ClassNotFoundException, SQLException {
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate datrodjD = LocalDate.parse(datrodjstr, formater);
        LocalDate datprD = LocalDate.parse(datprString, formater);

        LicniPodaci lp = new LicniPodaci(imeRoditelja, pol);

        Gradjanin g = new Gradjanin(jmbg, ime, prezime, datrodjD, datprD, adresa, lp);

        db.otvoriKonekciju();
        db.updateGradjanin(g);
        db.commit();
        db.zatvoriKonekciju();
    }

    public void insertGradjanin(String jmbg, String ime, String prezime, String datrodjstr, String datprString, Adresa adresa, String imeRoditelja, String pol) throws ClassNotFoundException, SQLException {
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate datrodjD = LocalDate.parse(datrodjstr, formater);
        LocalDate datprD = LocalDate.parse(datprString, formater);

        LicniPodaci lp = new LicniPodaci(imeRoditelja, pol);

        Gradjanin g = new Gradjanin(jmbg, ime, prezime, datrodjD, datprD, adresa, lp);

        db.otvoriKonekciju();
        db.insertGradjanin(g);
        db.commit();
        db.zatvoriKonekciju();

    }

    public List<PrijavaZaPosao> vratiSvePrijaveZaPosao() throws SQLException, ClassNotFoundException {
        List<PrijavaZaPosao> lista = new ArrayList<>();
        db.otvoriKonekciju();
        lista = db.selectAllPrijavaZaPosao();
        db.zatvoriKonekciju();

        return lista;
    }

    public void deletePrijavaZaPosao(PrijavaZaPosao p) throws SQLException, ClassNotFoundException {
        db.otvoriKonekciju();
        db.deletePrijavaZaPosao(p);
        db.commit();
        db.zatvoriKonekciju();

    }

    public void updatePrijavaZaPosao(String sifra, DatumPrijave dp, String prijdostr, Gradjanin g, String radnjaid, String rmid, String nazivrm) throws ClassNotFoundException, SQLException {
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate pridodat = LocalDate.parse(prijdostr, formater);

        Radnja radnja = new Radnja(radnjaid, null);

        RadnoMesto rm = new RadnoMesto(rmid, nazivrm);

        PrijavaZaPosao pzp = new PrijavaZaPosao(sifra, dp, pridodat, g, radnja, rm);

        db.otvoriKonekciju();
        db.updatePrijavaZaPosao(pzp);
        db.commit();
        db.zatvoriKonekciju();

    }

    public void insertPrijavaZaPosao(String sifra, DatumPrijave dp, String prijdostr, Gradjanin g, String radnjaid, String rmid, String nazivrm) throws ClassNotFoundException, SQLException {
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate pridodat = LocalDate.parse(prijdostr, formater);

        Radnja radnja = new Radnja(radnjaid, null);

        RadnoMesto rm = new RadnoMesto(rmid, nazivrm);

        PrijavaZaPosao pzp = new PrijavaZaPosao(sifra, dp, pridodat, g, radnja, rm);

        db.otvoriKonekciju();
        db.insertPrijavaZaPosao(pzp);
        db.commit();
        db.zatvoriKonekciju();

    }

    public List<RadnoMesto> vratiSvaRadnaMesta() throws ClassNotFoundException, SQLException {
        List<RadnoMesto> lista = new ArrayList<>();

        db.otvoriKonekciju();
        lista = db.selectAllRM();
        db.zatvoriKonekciju();

        return lista;
    }

    public void updateRadnoMesto(String txtsifra, String txtnaziv) throws ClassNotFoundException, SQLException {
        RadnoMesto rm = new RadnoMesto(txtsifra, txtnaziv);

        db.otvoriKonekciju();
        db.updateRadnoMesto(rm);
        db.commit();
        db.zatvoriKonekciju();

    }

    public List<PrijavaZaPosao> vratiSvePrijaveZaPosaoByDatumPr(String datumprijave) throws ClassNotFoundException, SQLException {
        List<PrijavaZaPosao> lista = new ArrayList<>();

        db.otvoriKonekciju();
        lista = db.selectAllPrijavaZaPosaoByDatumPr(datumprijave);
        db.zatvoriKonekciju();

        return lista;
    }

    public List<GradjaninOsnovno> vratiSveGradjaneOsnovno() {
        List<GradjaninOsnovno> lista = new ArrayList<>();
        try {
            db.otvoriKonekciju();
            lista = db.vratiGradjneOsnovno();
            db.zatvoriKonekciju();
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public List<GradjaninDetalji> vratiSveGradjneDetalji() {
        List<GradjaninDetalji> lista = new ArrayList<>();
        try {
            db.otvoriKonekciju();
            lista = db.vratiGradjaneDetalji();
            db.zatvoriKonekciju();
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public Gradjanin vratiGradjaninaPoJMBG(String jmbg) {
        Gradjanin g = new Gradjanin();
        try {
            db.otvoriKonekciju();
            g = db.vratiGradjaninPoJmbg(jmbg);
            db.zatvoriKonekciju();
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return g;
    }

    public boolean updateGradjaninVertikalno(String jmbg, String ime, String prezime, String datrodjstr, String datprString, Adresa adresa, String imeRoditelja, String pol) {
        boolean uspesno = false;
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate datrodj = LocalDate.parse(datrodjstr, formater);
        LocalDate datpr = LocalDate.parse(datprString, formater);

        LicniPodaci lp = new LicniPodaci(imeRoditelja, pol);

        Gradjanin g = new Gradjanin(jmbg, ime, prezime, datrodj, datpr, adresa, lp);

        try {
            db.otvoriKonekciju();
            uspesno = db.updateGradjaninVertikalno(g);
            db.commit();
            db.zatvoriKonekciju();
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return uspesno;
    }

    public boolean insertGradjaninVertikalno(String jmbg, String ime, String prezime, String datrodjstr, String datprString, Adresa adresa, String imeRoditelja, String pol) {
        boolean uspesno = false;
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate datrodj = LocalDate.parse(datrodjstr, formater);
        LocalDate datpr = LocalDate.parse(datprString, formater);

        LicniPodaci lp = new LicniPodaci(imeRoditelja, pol);

        Gradjanin g = new Gradjanin(jmbg, ime, prezime, datrodj, datpr, adresa, lp);

        try {
            db.otvoriKonekciju();
            uspesno = db.insertGradjaninVertikalno(g);
            db.commit();
            db.zatvoriKonekciju();
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);

        }
        return uspesno;
    }

    public boolean deleteGradjaninVertikalno(String jmbg) {
        boolean uspesno = false;
        try {
            db.otvoriKonekciju();
            uspesno = db.deleteGradjaninVertikalno(jmbg);
            db.commit();
            db.zatvoriKonekciju();
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return uspesno;
    }

    public List<Ugovor> vratiSveUgovore() {
        List<Ugovor> lista = new ArrayList<>();
        try {
            db.otvoriKonekciju();
            lista = db.vratiSveUgovore();
            db.zatvoriKonekciju();
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public void insertUgovor(String jmbg, String brug, String pib, String mesto, String datrodjstr, String prijava, String tipug) throws ClassNotFoundException, SQLException {
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate dat = LocalDate.parse(datrodjstr, formater);

        Gradjanin g = new Gradjanin(jmbg, null, null, null, null, null, null);
        Mesto m = new Mesto(mesto, null);
        PrijavaZaPosao p = new PrijavaZaPosao(prijava, null, null, g, null, null);

        Ugovor ug = new Ugovor(brug, dat, tipug, pib, g, m, p);

        db.otvoriKonekciju();
        db.insertUgovor(ug);
        db.commit();
        db.zatvoriKonekciju();
    }

    public List<PotvrdaOsiguranja> vratiSvePotvrdeOsiguranja() {
        List<PotvrdaOsiguranja> lista = new ArrayList<>();
        try {
            db.otvoriKonekciju();
            lista = db.vratiSvePotvrdeOsiguranja();
            db.zatvoriKonekciju();
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public void insertPotvrdaOsiguranja(String delovodniBroj, String vrzav, String datpoc, String radnoVreme,
            String vrstaZaposlenja, String datpodn, String primalac, String tip, String osnova,
            String zanimanje, String gradjanin, String poslodavac, String ugovor,
            byte[] slika1, byte[] slika2, byte[] slika3) throws ClassNotFoundException, SQLException {

        DateTimeFormatter formater = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        LocalDate vremeZavodjenja = LocalDate.parse(vrzav, formater);
        LocalDate datumPocetka = LocalDate.parse(datpoc, formater);

        LocalDate datumPodnosenja = LocalDate.parse(datpodn, formater);

        Primalac primalacO = new Primalac();
        primalacO.setSifraPrimaoca(primalac);

        TipOsiguranja tipO = new TipOsiguranja();
        tipO.setSifraTipa(tip);

        OsnovaOsiguranja osnovaO = new OsnovaOsiguranja();
        osnovaO.setSifraOsnove(osnova);

        Zanimanje zanimanjeO = new Zanimanje();
        zanimanjeO.setSifraZanimanja(zanimanje);

        Gradjanin gradjaninO = new Gradjanin();
        gradjaninO.setJMBG(gradjanin);

        Gradjanin poslodavacO = new Gradjanin();
        poslodavacO.setJMBG(poslodavac);

        Ugovor ugovorO = new Ugovor();
        ugovorO.setBrUgovora(ugovor);

        PotvrdaOsiguranja potvrda = new PotvrdaOsiguranja();
        potvrda.setDelovodniBroj(delovodniBroj);
        potvrda.setVremeZavodjenja(vremeZavodjenja);
        potvrda.setDatumPocetka(datumPocetka);
        potvrda.setRadnoVreme(radnoVreme);
        potvrda.setVrstaZaposlenja(vrstaZaposlenja);
        potvrda.setDatumPodnosenja(datumPodnosenja);

        potvrda.setPrimalac(primalacO);
        potvrda.setTip(tipO);
        potvrda.setOsnova(osnovaO);
        potvrda.setZanimanje(zanimanjeO);

        potvrda.setGradjanin(gradjaninO);
        potvrda.setPoslodavac(poslodavacO);
        potvrda.setUgovor(ugovorO);

        potvrda.setSlika1(slika1);
        potvrda.setSlika2(slika2);
        potvrda.setSlika3(slika3);

        db.otvoriKonekciju();
        db.insertPotvrdaOsiguranja(potvrda);
        db.commit();
        db.zatvoriKonekciju();
    }
}
