/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mapper;

import domen.Adresa;
import domen.Drzava;
import domen.Grad;
import domen.Gradjanin;
import domen.Mesto;
import domen.Opstina;
import domen.PrijavaZaPosao;
import domen.Ugovor;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import tipovi.LicniPodaci;

/**
 *
 * @author radule
 */
public class UgovorResultSetMapper {

    public static Ugovor mapToResultSetUgovor(ResultSet rs) throws SQLException {
        //Gradjanin gradjanin = new Gradjanin();
        //mozda ovako
        String brUg = rs.getString("BrUgovora");
        java.sql.Date sqlDatum = rs.getDate("Datum");
        LocalDate datum = sqlDatum != null ? sqlDatum.toLocalDate() : null;
        String PIB = rs.getString("PIB");
        String JMBG = rs.getString("JMBG");
        String sifraMesta = rs.getString("SifraMesta");
        String sifraPrijave = rs.getString("SifraPrijave");
        String tipUgovora = rs.getString("TipUgovora");

        Gradjanin g = new Gradjanin(JMBG, null, null, null, null, null, null);
        Mesto m = new Mesto(sifraMesta, null);
        PrijavaZaPosao p = new PrijavaZaPosao(sifraPrijave, null, null, g, null, null);

        return new Ugovor(brUg, datum, tipUgovora, PIB, g, m, p); 
    }

}
