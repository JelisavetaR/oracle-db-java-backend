/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mapper;

import domen.Gradjanin;
import domen.LicnaKarta;
import domen.PolicijskaStanica;
import domen.PrijavaZaPosao;
import domen.Radnja;
import domen.RadnoMesto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Struct;
import java.time.LocalDate;
import java.util.Date;
import java.util.Map;
import oracle.sql.DATE;
import tipovi.DatumPrijave;
import tipovi.LicniPodaci;

/**
 *
 * @author radule
 */
public class PrijavaZaPosaoResultMapper {

    public static PrijavaZaPosao mapResultSetToPrijavaZaPosao(ResultSet rs) throws SQLException {

        //peijava
        PrijavaZaPosao p = new PrijavaZaPosao();

        String sifraprijave = rs.getString("SifraPrijave");

        /*java.sql.Date sqlDatum = rs.getDate("DatumPrijave");
        LocalDate datumprijave = sqlDatum != null ? sqlDatum.toLocalDate() : null;*/
 /*Struct struct = (Struct) rs.getObject("DatumPrijave");
        Object[] attrs = struct.getAttributes(); // izvlači atribute iz OCENA_TIP
        LocalDate datumPrijave = ((LocalDate) attrs[0]); // u ovom slučaju imamo samo jedan atribut
        DatumPrijave dp = new DatumPrijave(datumPrijave);*/
//        DatumPrijave dp = rs.getObject("DatumPrijave", DatumPrijave.class);
        //java.sql.Date sqlDatum = rs.getDate("DatumPrijave");
        Struct struct = (Struct) rs.getObject("DatumPrijave");
        Object[] attrs = struct.getAttributes(); // izvlači atribute iz DatumPrijave
        //LocalDate datumPrijave = ((LocalDate) attrs[0]); // u ovom slučaju imamo samo jedan atribut
        Object o = attrs[0];
        LocalDate datumPrijave = null;

        if (o instanceof java.sql.Timestamp ts) {
            datumPrijave = ts.toLocalDateTime().toLocalDate();
        } else if (o instanceof java.sql.Date d) {
            datumPrijave = d.toLocalDate();
        }
        DatumPrijave dp = new DatumPrijave(datumPrijave);

        //LocalDate datumprijave=sqlDatum != null ? sqlDatum.toLocalDate() : null;
        //DatumPrijave dp=new DatumPrijave(datumprijave);
        java.sql.Date sqlDatum1 = rs.getDate("PrijavaDo");
        LocalDate prijavado = sqlDatum1 != null ? sqlDatum1.toLocalDate() : null;

        String jmbg = rs.getString("JMBG");

        String sifraradnje = rs.getString("RadnjaID");

        String sifrarm = rs.getString("SifraRadnogMesta");

        String nazivrm = rs.getString("NazivRM");

        //
        Gradjanin g = new Gradjanin(jmbg, null, null, null, null, null, null);
        Radnja radnja = new Radnja(sifraradnje, null);
        RadnoMesto rm = new RadnoMesto(sifrarm, nazivrm);

        p.setDatumPrijave(dp);
        p.setGradjanin(g);
        p.setPrijavaDo(prijavado);
        p.setRadnja(radnja);
        p.setRadnoMesto(rm);
        p.setSifraPrijave(sifraprijave);

        return p;
    }
}
