/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import domen.Adresa;
import domen.Gradjanin;
import domen.GradjaninDetalji;
import domen.GradjaninOsnovno;
import domen.LicnaKarta;
import domen.OsnovaOsiguranja;
import domen.PotvrdaOsiguranja;
import domen.PrijavaZaPosao;
import domen.Primalac;
import domen.RadnoMesto;
import domen.TipOsiguranja;
import domen.Ugovor;
import domen.Zanimanje;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Struct;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import mapper.AdresaResultSetMapper;
import mapper.GradjaninDetaljiResultSetMapper;
import mapper.GradjaninOsnovnoResultSetMapper;
import mapper.GradjaninResultSetMapper;
import mapper.LicnaKartaResultMapper;
import mapper.PrijavaZaPosaoResultMapper;
import mapper.RadnoMestoResultMapper;
import mapper.UgovorResultSetMapper;
//import oracle.jdbc.OracleTypeMetaData.Struct;
import tipovi.LicniPodaci;

/**
 *
 * @author radule
 */
public class DBBroker {

    private Connection konekcija;

    public DBBroker() {
    }

    public void otvoriKonekciju() throws ClassNotFoundException, SQLException {
        System.out.println("USAO U OTVORI KONEKCIJU");
        Class.forName("oracle.jdbc.driver.OracleDriver");
        konekcija = DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/XEPDB1", "jelisaveta", "Oracle123"); // izmeni
        konekcija.setAutoCommit(false);

        System.out.println("KONEKCIJA OTVORENA");
    }

    public void zatvoriKonekciju() throws SQLException {
        konekcija.close();
    }

    public void commit() throws SQLException {
        konekcija.commit();
    }

    public void rollback() throws SQLException {
        konekcija.rollback();
    }

    public List<Gradjanin> selectAllGradjani() {
        List<Gradjanin> lista = new ArrayList<>();
        String selectQuery
                = "SELECT "
                + " g.JMBG AS JMBG, "
                + " g.Ime AS Ime, "
                + " g.Prezime AS Prezime, "
                + " g.DatumRodjenja AS DatumRodjenja, "
                + " g.DatumPromene AS DatumPromene, "
                + " g.LicniPodaci.get_ime_roditelja() AS ImeRoditelja, "
                + " g.LicniPodaci.get_pol() AS Pol, "
                + " a.SifraDrzave AS SifraDrzave, "
                + " a.SifraGrada AS SifraGrada, "
                + " a.SifraOpstine AS SifraOpstine, "
                + " a.SifraAdrese AS SifraAdrese "
                + "FROM Gradjanin g "
                + "JOIN Adresa a ON g.SifraAdrese = a.SifraAdrese";

        try (
                 PreparedStatement preparedStatement = konekcija.prepareStatement(selectQuery);  ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Gradjanin g = GradjaninResultSetMapper.mapGradjaninResultSetMapper(resultSet);
                lista.add(g);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }

        return lista;
    }

    public List<LicnaKarta> selectAllLK() {
        List<LicnaKarta> lista = new ArrayList<>();

        String selectQuery = "SELECT * FROM LicnaKarta";
        try (
                 PreparedStatement preparedStatement = konekcija.prepareStatement(selectQuery);  ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                LicnaKarta lk = LicnaKartaResultMapper.mapResultSetToLicnaKarta(resultSet);
                lista.add(lk);
            }

        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }

        return lista;
    }

    public void insertLicnaKarta(LicnaKarta lk) throws SQLException {
        String sql = "INSERT INTO LicnaKarta (JMBG, BrojDokumenta, DatumIzdavanja,VaziDo,SifraPS, Ime) VALUES (?, ?, ?,?,?,?)";

        PreparedStatement preparedStatement = konekcija.prepareStatement(sql);
        preparedStatement.setString(1, lk.getGradjanin().getJMBG());
        preparedStatement.setString(2, lk.getBrojDokumenta());
        preparedStatement.setDate(3, Date.valueOf(lk.getDatumIzdavanja()));
        preparedStatement.setDate(4, Date.valueOf(lk.getVaziDo()));
        preparedStatement.setInt(5, lk.getPs().getSifraPS());
        preparedStatement.setString(6, lk.getIme());
        preparedStatement.executeUpdate();
    }

    public void updateLicnaKarta(LicnaKarta lk) throws SQLException {
        List<LicnaKarta> lista = selectAllLK();
        LicnaKarta staraLK = nadjiLKPreizmene(lista, lk);

        StringBuilder sql = new StringBuilder("UPDATE LicnaKarta SET ");
        List<Object> parametri = new ArrayList<>();

        if (!staraLK.getBrojDokumenta().equals(lk.getBrojDokumenta())) {
            sql.append("BrojDokumenta = ?, ");
            parametri.add(lk.getBrojDokumenta());
        }
        if (!staraLK.getDatumIzdavanja().equals(lk.getDatumIzdavanja())) {
            sql.append("DatumIzdavanja = ?, ");
            parametri.add(Date.valueOf(lk.getDatumIzdavanja()));
        }
        if (!staraLK.getVaziDo().equals(lk.getVaziDo())) {
            sql.append("VaziDo = ?, ");
            parametri.add(Date.valueOf(lk.getVaziDo()));
        }
        if (staraLK.getPs().getSifraPS() != lk.getPs().getSifraPS()) {
            sql.append("SifraPS = ?, ");
            parametri.add(lk.getPs().getSifraPS());
        }
        if (!staraLK.getIme().equals(lk.getIme())) {
            sql.append("Ime = ?, ");
            parametri.add(lk.getIme());
        }

        sql.setLength(sql.length() - 2);
        sql.append(" WHERE JMBG = ?");
        parametri.add(lk.getGradjanin().getJMBG());

        PreparedStatement ps = konekcija.prepareStatement(sql.toString());
        for (int i = 0; i < parametri.size(); i++) {
            ps.setObject(i + 1, parametri.get(i));
        }

        ps.executeUpdate();
    }

    public boolean updateJMBG(LicnaKarta lk) {
        String sql = "UPDATE LicnaKarta SET JMBG = ? WHERE BrojDokumenta = ?";

        try ( PreparedStatement preparedStatement = konekcija.prepareStatement(sql)) {
            preparedStatement.setString(1, lk.getGradjanin().getJMBG());
            preparedStatement.setString(2, lk.getBrojDokumenta());
            preparedStatement.executeUpdate();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    private LicnaKarta nadjiLKPreizmene(List<LicnaKarta> lista, LicnaKarta lk) {
        for (LicnaKarta licna : lista) {
            if (licna.getGradjanin().getJMBG().equals(lk.getGradjanin().getJMBG())) {
                return licna;
            }
        }
        return null;
    }

    public List<Adresa> selectAllAdrese() {
        List<Adresa> lista = new ArrayList<>();
        String selectQuery = "SELECT *"
                + "FROM Adresa a "
                + "JOIN Opstina o ON a.sifraOpstine = o.sifraOpstine "
                + "JOIN Grad g ON a.sifraGrada = g.sifraGrada "
                + "JOIN Drzava d ON g.SifraDrzave=d.SifraDrzave";

        try (
                 PreparedStatement preparedStatement = konekcija.prepareStatement(selectQuery);  ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Adresa a = AdresaResultSetMapper.mapToResultAdresa(resultSet);
                lista.add(a);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }

        return lista;
    }

    public void deleteGradjanin(Gradjanin gradjanin) throws SQLException {
        String sql = "DELETE FROM Gradjanin WHERE JMBG = ? ";
        PreparedStatement preparedStatement = konekcija.prepareStatement(sql);
        preparedStatement.setObject(1, gradjanin.getJMBG());
        preparedStatement.executeUpdate();

    }

    public void updateGradjanin(Gradjanin g) throws SQLException {
        String sql = "UPDATE Gradjanin SET Ime = ?, Prezime=?, LicniPodaci=?, DatumRodjenja=?, DatumPromene=?, SifraDrzave=?, SifraGrada=?, SifraOpstine=?, SifraDrzave1=?, SifraGrada1=?, SifraOpstine1=?, SifraAdrese=?"
                + " WHERE JMBG = ? ";

        PreparedStatement preparedStatement = konekcija.prepareStatement(sql);
        LicniPodaci lp = g.getLicnipodaci();
        preparedStatement.setString(1, g.getIme());
        preparedStatement.setString(2, g.getPrezime());
        preparedStatement.setObject(3, lp.toDatum(konekcija), java.sql.Types.STRUCT);
        preparedStatement.setDate(4, Date.valueOf(g.getDatumRodjenja()));
        preparedStatement.setDate(5, Date.valueOf(g.getDatumPromene()));
        preparedStatement.setString(6, g.getAdresa().getSifraDrzave().getSifraDrzave());
        preparedStatement.setString(7, g.getAdresa().getSifraGrada().getSifraGrada());
        preparedStatement.setString(8, g.getAdresa().getSifraOpstine().getSifraOpstine());
        preparedStatement.setString(9, g.getAdresa().getSifraDrzave().getSifraDrzave());
        preparedStatement.setString(10, g.getAdresa().getSifraGrada().getSifraGrada());
        preparedStatement.setString(11, g.getAdresa().getSifraOpstine().getSifraOpstine());
        preparedStatement.setString(12, g.getAdresa().getSifraAdrese());
        preparedStatement.setString(13, g.getJMBG());
        preparedStatement.executeUpdate();
    }

    public void insertGradjanin(Gradjanin g) throws SQLException {
        String sql = "INSERT INTO Gradjanin (JMBG,Ime,Prezime,LicniPodaci,DatumRodjenja,DatumPromene,SifraDrzave,SifraGrada,SifraOpstine,SifraDrzave1,SifraGrada1,SifraOpstine1,sifraAdrese) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

        PreparedStatement preparedStatement = konekcija.prepareStatement(sql);
        preparedStatement.setString(1, g.getJMBG());
        preparedStatement.setString(2, g.getIme());
        preparedStatement.setString(3, g.getPrezime());
        LicniPodaci lp = g.getLicnipodaci();
        preparedStatement.setObject(4, lp.toDatum(konekcija), java.sql.Types.STRUCT);
        preparedStatement.setDate(5, Date.valueOf(g.getDatumRodjenja()));
        preparedStatement.setDate(6, Date.valueOf(g.getDatumPromene()));
        preparedStatement.setString(7, g.getAdresa().getSifraDrzave().getSifraDrzave());
        preparedStatement.setString(8, g.getAdresa().getSifraGrada().getSifraGrada());
        preparedStatement.setString(9, g.getAdresa().getSifraOpstine().getSifraOpstine());
        preparedStatement.setString(10, g.getAdresa().getSifraDrzave().getSifraDrzave());
        preparedStatement.setString(11, g.getAdresa().getSifraGrada().getSifraGrada());
        preparedStatement.setString(12, g.getAdresa().getSifraOpstine().getSifraOpstine());
        preparedStatement.setString(13, g.getAdresa().getSifraAdrese());

        preparedStatement.executeUpdate();

    }

    public List<PrijavaZaPosao> selectAllPrijavaZaPosao() {
        List<PrijavaZaPosao> lista = new ArrayList<>();
        String selectQuery = "SELECT * FROM PrijavaZaPosao";
        try (
                 PreparedStatement preparedStatement = konekcija.prepareStatement(selectQuery);  ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                PrijavaZaPosao pzp = PrijavaZaPosaoResultMapper.mapResultSetToPrijavaZaPosao(resultSet);
                lista.add(pzp);
            }

        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }

        return lista;
    }

    public void deletePrijavaZaPosao(PrijavaZaPosao p) throws SQLException {
        String deleteQuery = "DELETE FROM PrijavaZaPosao WHERE SifraPrijave=? AND DatumPrijave = ?";

        PreparedStatement preparedStatement = konekcija.prepareStatement(deleteQuery);
        preparedStatement.setString(1, p.getSifraPrijave());
        preparedStatement.setObject(2, p.getDatumPrijave());

        preparedStatement.executeUpdate();

    }

    public void updatePrijavaZaPosao(PrijavaZaPosao pzp) throws SQLException {
        List<PrijavaZaPosao> lista = selectAllPrijavaZaPosao();
        PrijavaZaPosao stara = nadjiPrijavuPreIzmene(lista, pzp);

        StringBuilder sql = new StringBuilder("UPDATE PrijavaZaPosao SET ");
        List<Object> parametri = new ArrayList<>();

        if (!stara.getDatumPrijave().getDatumPrijave()
                .equals(pzp.getDatumPrijave().getDatumPrijave())) {
            sql.append("DatumPrijave = ?, ");
            parametri.add(pzp.getDatumPrijave());
        }

        if (!stara.getPrijavaDo().equals(pzp.getPrijavaDo())) {
            sql.append("PrijavaDo = ?, ");
            parametri.add(java.sql.Date.valueOf(pzp.getPrijavaDo()));
        }

        if (!stara.getGradjanin().getJMBG().equals(pzp.getGradjanin().getJMBG())) {
            sql.append("JMBG = ?, ");
            parametri.add(pzp.getGradjanin().getJMBG());
        }

        if (!stara.getRadnja().getRadnjaID().equals(pzp.getRadnja().getRadnjaID())) {
            sql.append("RadnjaID = ?, ");
            parametri.add(pzp.getRadnja().getRadnjaID());
        }

        if (!stara.getRadnoMesto().getSifraRadnogMesta()
                .equals(pzp.getRadnoMesto().getSifraRadnogMesta())) {
            sql.append("SifraRadnogMesta = ?, ");
            parametri.add(pzp.getRadnoMesto().getSifraRadnogMesta());
        }

        if (!stara.getRadnoMesto().getNazivRM()
                .equals(pzp.getRadnoMesto().getNazivRM())) {
            sql.append("NazivRM = ?, ");
            parametri.add(pzp.getRadnoMesto().getNazivRM());
        }

        if (parametri.isEmpty()) {
            return;
        }

        sql.setLength(sql.length() - 2);
        sql.append(" WHERE SifraPrijave = ?");
        parametri.add(pzp.getSifraPrijave());

        PreparedStatement ps = konekcija.prepareStatement(sql.toString());
        for (int i = 0; i < parametri.size(); i++) {
            ps.setObject(i + 1, parametri.get(i));
        }

        ps.executeUpdate();

    }

    public void insertPrijavaZaPosao(PrijavaZaPosao pzp) throws SQLException {
        String sql = "INSERT INTO PrijavaZaPosao (SifraPrijave,DatumPrijave,PrijavaDo,JMBG,RadnjaID,SifraRadnogMesta,NazivRM) VALUES (?,?,?,?,?,?,?)";

        try ( PreparedStatement preparedStatement = konekcija.prepareStatement(sql)) {
            preparedStatement.setString(1, pzp.getSifraPrijave());
            preparedStatement.setObject(2, pzp.getDatumPrijave());
            LocalDate datumLocal = pzp.getPrijavaDo();
            java.sql.Date datumSQL = null;
            if (datumLocal != null) {
                datumSQL = java.sql.Date.valueOf(datumLocal);
            }
            preparedStatement.setDate(3, datumSQL);
            preparedStatement.setString(4, pzp.getGradjanin().getJMBG());
            preparedStatement.setString(5, pzp.getRadnja().getRadnjaID());
            preparedStatement.setString(6, pzp.getRadnoMesto().getSifraRadnogMesta());
            preparedStatement.setString(7, pzp.getRadnoMesto().getNazivRM());

            preparedStatement.executeUpdate();
        }
    }

    private PrijavaZaPosao nadjiPrijavuPreIzmene(List<PrijavaZaPosao> lista, PrijavaZaPosao p) {
        for (PrijavaZaPosao prijava : lista) {
            if (prijava.getGradjanin().getJMBG().equals(p.getGradjanin().getJMBG())) {
                return prijava;
            }
        }
        return null;
    }

    public List<RadnoMesto> selectAllRM() {
        List<RadnoMesto> lista = new ArrayList<>();

        String selectQuery = "SELECT * FROM RadnoMesto";
        try (
                 PreparedStatement preparedStatement = konekcija.prepareStatement(selectQuery);  ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                RadnoMesto rm = RadnoMestoResultMapper.mapToResultSetRadnoMesto(resultSet);
                lista.add(rm);
            }

        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }

        return lista;
    }

    public void updateRadnoMesto(RadnoMesto rm) throws SQLException {
        String sql = "UPDATE RadnoMesto SET NazivRM = ?" + " WHERE SifraRadnogMesta = ? ";
        PreparedStatement preparedStatement = konekcija.prepareStatement(sql);
        preparedStatement.setString(1, rm.getNazivRM());
        preparedStatement.setString(2, rm.getSifraRadnogMesta());
        preparedStatement.executeUpdate();
    }

    public List<PrijavaZaPosao> selectAllPrijavaZaPosaoByDatumPr(String datumprijave) {
        List<PrijavaZaPosao> lista = new ArrayList<>();
        String selectQuery = "SELECT * FROM PrijavaZaPosao PARTITION (" + datumprijave + ")";

        try (
                 PreparedStatement preparedStatement = konekcija.prepareStatement(selectQuery);  ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                PrijavaZaPosao pr = PrijavaZaPosaoResultMapper.mapResultSetToPrijavaZaPosao(resultSet);
                lista.add(pr);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }

        return lista;
    }

    public List<GradjaninOsnovno> vratiGradjneOsnovno() {
        List<GradjaninOsnovno> lista = new ArrayList<>();

        String selectQuery = "SELECT * FROM GRADJANIN_OSNOVNEINFO";
        try ( PreparedStatement preparedStatement = konekcija.prepareStatement(selectQuery);  ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                GradjaninOsnovno g = GradjaninOsnovnoResultSetMapper.mapToResultSetGradjaninOsnovno(resultSet);
                lista.add(g);
            }

        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }

        return lista;
    }

    public List<GradjaninDetalji> vratiGradjaneDetalji() {
        List<GradjaninDetalji> lista = new ArrayList<>();
        String selectQuery
                = "SELECT "
                + " g.JMBG AS JMBG, "
                + " g.DatumRodjenja AS DatumRodjenja, "
                + " g.DatumPromene AS DatumPromene, "
                + " g.LicniPodaci.get_ime_roditelja() AS ImeRoditelja, "
                + " g.LicniPodaci.get_pol() AS Pol, "
                + " a.SifraDrzave AS SifraDrzave, "
                + " a.SifraGrada AS SifraGrada, "
                + " a.SifraOpstine AS SifraOpstine, "
                + " a.SifraAdrese AS SifraAdrese "
                + "FROM GRADJANIN_DETALJI g "
                + "JOIN Adresa a ON g.SifraAdrese = a.SifraAdrese";

        try (
                 PreparedStatement preparedStatement = konekcija.prepareStatement(selectQuery);  ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                GradjaninDetalji g = GradjaninDetaljiResultSetMapper.mapToResultSetGradjaninDetalji(resultSet);
                lista.add(g);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }

        return lista;
    }

    public Gradjanin vratiGradjaninPoJmbg(String jmbg) {
        Gradjanin g = null;
        String selectQuery = "SELECT "
                + " g.JMBG AS JMBG, "
                + " g.Ime AS Ime, "
                + " g.Prezime AS Prezime, "
                + " g.DatumRodjenja AS DatumRodjenja, "
                + " g.DatumPromene AS DatumPromene, "
                + " g.LicniPodaci.get_ime_roditelja() AS ImeRoditelja, "
                + " g.LicniPodaci.get_pol() AS Pol, "
                + " a.SifraDrzave AS SifraDrzave, "
                + " a.SifraGrada AS SifraGrada, "
                + " a.SifraOpstine AS SifraOpstine, "
                + " a.SifraAdrese AS SifraAdrese "
                + "FROM GRADJANIN_VIEW g "
                + "JOIN Adresa a ON g.SifraAdrese = a.SifraAdrese "
                + "WHERE g.JMBG = ?";

        try ( PreparedStatement ps = konekcija.prepareStatement(selectQuery)) {
            ps.setString(1, jmbg);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                g = GradjaninResultSetMapper.mapGradjaninResultSetMapper(rs);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return g;
    }

    public boolean updateGradjaninVertikalno(Gradjanin g) {
        String sql = "UPDATE GRADJANIN_VIEW SET Ime = ?, Prezime=?, LicniPodaci=?, DatumRodjenja=?, DatumPromene=?, SifraDrzave=?, SifraGrada=?, SifraOpstine=?, SifraDrzave1=?, SifraGrada1=?, SifraOpstine1=?, SifraAdrese=?"
                + " WHERE JMBG = ? ";

        try ( PreparedStatement preparedStatement = konekcija.prepareStatement(sql)) {
            LicniPodaci lp = g.getLicnipodaci();
            preparedStatement.setString(1, g.getIme());
            preparedStatement.setString(2, g.getPrezime());
            preparedStatement.setObject(3, lp.toDatum(konekcija), java.sql.Types.STRUCT);
            preparedStatement.setDate(4, Date.valueOf(g.getDatumRodjenja()));
            preparedStatement.setDate(5, Date.valueOf(g.getDatumPromene()));
            preparedStatement.setString(6, g.getAdresa().getSifraDrzave().getSifraDrzave());
            preparedStatement.setString(7, g.getAdresa().getSifraGrada().getSifraGrada());
            preparedStatement.setString(8, g.getAdresa().getSifraOpstine().getSifraOpstine());
            preparedStatement.setString(9, g.getAdresa().getSifraDrzave().getSifraDrzave());
            preparedStatement.setString(10, g.getAdresa().getSifraGrada().getSifraGrada());
            preparedStatement.setString(11, g.getAdresa().getSifraOpstine().getSifraOpstine());
            preparedStatement.setString(12, g.getAdresa().getSifraAdrese());
            preparedStatement.setString(13, g.getJMBG());

            preparedStatement.executeUpdate();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public boolean insertGradjaninVertikalno(Gradjanin g) {
        String insertQuery = "INSERT INTO GRADJANIN_VIEW (JMBG,Ime,Prezime,LicniPodaci,DatumRodjenja,DatumPromene,SifraDrzave,SifraGrada,SifraOpstine,SifraDrzave1,SifraGrada1,SifraOpstine1,sifraAdrese) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try ( PreparedStatement preparedStatement = konekcija.prepareStatement(insertQuery)) {
            preparedStatement.setString(1, g.getJMBG());
            preparedStatement.setString(2, g.getIme());
            preparedStatement.setString(3, g.getPrezime());
            LicniPodaci lp = g.getLicnipodaci();
            preparedStatement.setObject(4, lp.toDatum(konekcija), java.sql.Types.STRUCT);
            preparedStatement.setDate(5, Date.valueOf(g.getDatumRodjenja()));
            preparedStatement.setDate(6, Date.valueOf(g.getDatumPromene()));
            preparedStatement.setString(7, g.getAdresa().getSifraDrzave().getSifraDrzave());
            preparedStatement.setString(8, g.getAdresa().getSifraGrada().getSifraGrada());
            preparedStatement.setString(9, g.getAdresa().getSifraOpstine().getSifraOpstine());
            preparedStatement.setString(10, g.getAdresa().getSifraDrzave().getSifraDrzave());
            preparedStatement.setString(11, g.getAdresa().getSifraGrada().getSifraGrada());
            preparedStatement.setString(12, g.getAdresa().getSifraOpstine().getSifraOpstine());
            preparedStatement.setString(13, g.getAdresa().getSifraAdrese());

            preparedStatement.executeUpdate();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public boolean deleteGradjaninVertikalno(String jmbg) {
        String deleteQuery = "DELETE FROM GRADJANIN_VIEW WHERE jmbg = ?";

        try ( PreparedStatement preparedStatement = konekcija.prepareStatement(deleteQuery)) {
            preparedStatement.setString(1, jmbg);

            preparedStatement.executeUpdate();
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public List<Ugovor> vratiSveUgovore() {
        List<Ugovor> lista = new ArrayList<>();

        String selectQuery = "SELECT * FROM UGOVOR";
        try ( PreparedStatement preparedStatement = konekcija.prepareStatement(selectQuery);  ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Ugovor u = UgovorResultSetMapper.mapToResultSetUgovor(resultSet);
                lista.add(u);
            }

        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }

        return lista;
    }

    public void insertUgovor(Ugovor ug) throws SQLException {
        String sql = "INSERT INTO Ugovor (BrUgovora, Datum, PIB, TipUgovora, JMBG, SifraMesta, SifraPrijave) VALUES (?,?,?,?,?,?,?)";

        try ( PreparedStatement preparedStatement = konekcija.prepareStatement(sql)) {
            preparedStatement.setString(1, ug.getBrUgovora());

            LocalDate datumLocal = ug.getDatum();
            java.sql.Date datumSQL = null;
            if (datumLocal != null) {
                datumSQL = java.sql.Date.valueOf(datumLocal);
            }
            preparedStatement.setDate(2, datumSQL);
            preparedStatement.setObject(3, ug.getPib());
            preparedStatement.setString(4, ug.getTipUgovora());
            preparedStatement.setString(5, ug.getGradjanin().getJMBG());
            preparedStatement.setString(6, ug.getMesto().getSiframesta());
            preparedStatement.setString(7, ug.getPrijava().getSifraPrijave());

            preparedStatement.executeUpdate();
        }
    }

    public List<PotvrdaOsiguranja> vratiSvePotvrdeOsiguranja() {
        List<PotvrdaOsiguranja> lista = new ArrayList<>();

        String sql = "SELECT DelovodniBroj, VremeZavodjenja, DatumPocetka, RadnoVreme, "
                + "VrstaZaposlenja, DatumPodnosenja, SifraPrimaoca, SifraTipa, "
                + "SifraOsnove, SifraZanimanja, JMBG, JMBG1, BrUgovora, "
                + "SlikaDokazaPrva, SlikaDokazaDruga, SlikaDokazaTreca "
                + "FROM PotvrdaOsiguranja";
        try {
            PreparedStatement ps = konekcija.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String delovodniBroj = rs.getString("DelovodniBroj");
                LocalDate vremeZavodjenja = rs.getDate("VremeZavodjenja").toLocalDate();
                LocalDate datumPocetka = rs.getDate("DatumPocetka").toLocalDate();
                String radnoVreme = rs.getString("RadnoVreme");
                String vrstaZaposlenja = rs.getString("VrstaZaposlenja");
                LocalDate datumPodnosenja = rs.getDate("DatumPodnosenja").toLocalDate();

                String sifraPrimaoca = rs.getString("SifraPrimaoca");
                String sifraTipa = rs.getString("SifraTipa");
                String sifraOsnove = rs.getString("SifraOsnove");
                String sifraZanimanja = rs.getString("SifraZanimanja");

                String jmbg = rs.getString("JMBG");
                String jmbg1 = rs.getString("JMBG1");
                String brUgovora = rs.getString("BrUgovora");

                byte[] slika1 = rs.getBytes("SlikaDokazaPrva");
                byte[] slika2 = rs.getBytes("SlikaDokazaDruga");
                byte[] slika3 = rs.getBytes("SlikaDokazaTreca");

                Gradjanin g1 = new Gradjanin(jmbg, null, null, null, null, null, null);
                Gradjanin g2 = new Gradjanin(jmbg1, null, null, null, null, null, null);
                Ugovor ug = new Ugovor(brUgovora, null, null, null, null, null, null);
                Primalac primalac = new Primalac(sifraPrimaoca, null);
                TipOsiguranja tip = new TipOsiguranja(sifraTipa, null);
                OsnovaOsiguranja osnova = new OsnovaOsiguranja(sifraOsnove, null);
                Zanimanje zanimanje = new Zanimanje(sifraZanimanja, null);

                PotvrdaOsiguranja p = new PotvrdaOsiguranja(
                        delovodniBroj,
                        vremeZavodjenja,
                        datumPocetka,
                        radnoVreme,
                        vrstaZaposlenja,
                        datumPodnosenja,
                        primalac,
                        tip,
                        osnova,
                        zanimanje,
                        g1,
                        g2,
                        ug,
                        slika1,
                        slika2,
                        slika3
                );

                lista.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public void insertPotvrdaOsiguranja(PotvrdaOsiguranja p) throws SQLException {
        String sql = "INSERT INTO PotvrdaOsiguranja ("
                + "DelovodniBroj, VremeZavodjenja, DatumPocetka, RadnoVreme, VrstaZaposlenja, DatumPodnosenja, "
                + "SifraPrimaoca, SifraTipa, SifraOsnove, SifraZanimanja, "
                + "JMBG, JMBG1, BrUgovora, SlikaDokazaPrva, SlikaDokazaDruga, SlikaDokazaTreca) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = konekcija.prepareStatement(sql);

        ps.setString(1, p.getDelovodniBroj());
        ps.setDate(2, java.sql.Date.valueOf(p.getVremeZavodjenja()));
        ps.setDate(3, java.sql.Date.valueOf(p.getDatumPocetka()));
        ps.setString(4, p.getRadnoVreme());
        ps.setString(5, p.getVrstaZaposlenja());
        ps.setDate(6, java.sql.Date.valueOf(p.getDatumPodnosenja()));

        ps.setString(7, p.getPrimalac().getSifraPrimaoca());
        ps.setString(8, p.getTip().getSifraTipa());
        ps.setString(9, p.getOsnova().getSifraOsnove());
        ps.setString(10, p.getZanimanje().getSifraZanimanja());

        ps.setString(11, p.getGradjanin().getJMBG());
        ps.setString(12, p.getPoslodavac().getJMBG());
        ps.setString(13, p.getUgovor().getBrUgovora());

        ps.setBytes(14, p.getSlika1());
        ps.setBytes(15, p.getSlika2());
        ps.setBytes(16, p.getSlika3());

        ps.executeUpdate();
        ps.close();
    }
}
