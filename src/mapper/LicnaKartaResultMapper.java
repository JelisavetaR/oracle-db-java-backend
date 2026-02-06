/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mapper;

import domen.Gradjanin;
import domen.LicnaKarta;
import domen.PolicijskaStanica;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

/**
 *
 * @author radule
 */
public class LicnaKartaResultMapper {
    public static LicnaKarta mapResultSetToLicnaKarta(ResultSet rs) throws SQLException {

 
        LicnaKarta lk = new LicnaKarta();
        //
        String brDok = rs.getString("BrojDokumenta");
        
        java.sql.Date sqlDatum = rs.getDate("DatumIzdavanja");
        LocalDate datumIzdavanja = sqlDatum != null ? sqlDatum.toLocalDate() : null;
        
        java.sql.Date sqlDatum1 = rs.getDate("VaziDo");
        LocalDate vaziDo = sqlDatum1 != null ? sqlDatum1.toLocalDate() : null;
        
        String ime=rs.getString("Ime");
        
        int sifraPS=rs.getInt("SifraPS");
        PolicijskaStanica ps=new PolicijskaStanica(sifraPS, null);
        
        String JMBG = rs.getString("JMBG");
        Gradjanin g=new Gradjanin(JMBG, ime, null, null, null, null, null);
        
        lk.setGradjanin(g);
        lk.setBrojDokumenta(brDok);
        lk.setDatumIzdavanja(datumIzdavanja);
        lk.setVaziDo(vaziDo);
        lk.setPs(ps);
        lk.setIme(ime);

        return lk;
    }
    
}
