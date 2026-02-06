/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mapper;

import domen.Adresa;
import domen.Drzava;
import domen.Grad;
import domen.Gradjanin;
import domen.Opstina;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import tipovi.LicniPodaci;

/**
 *
 * @author radule
 */
public class GradjaninResultSetMapper {
    public static Gradjanin mapGradjaninResultSetMapper(ResultSet rs) throws SQLException {
        //Gradjanin gradjanin = new Gradjanin();
        //mozda ovako
        String sifraAdrese = rs.getString("SifraAdrese");
        
        String sifraOpstine = rs.getString("SifraOpstine");
        String sifraGrada = rs.getString("SifraGrada");
        String sifraDrzave = rs.getString("SifraDrzave");
        
        Drzava drzava = new Drzava(sifraDrzave); 
        Grad grad = new Grad(drzava, sifraGrada);
        Opstina opstina=new Opstina(drzava, grad, sifraOpstine);
        Adresa adresa = new Adresa(drzava, grad, opstina, sifraAdrese, null, null);
        
        String JMBG = rs.getString("JMBG");
        String ime = rs.getString("Ime");
        String prezime = rs.getString("Prezime");
        
        //licnipodaci
        String imerod = rs.getString("ImeRoditelja");
        String polStr = rs.getString("Pol");
        LicniPodaci lp=new LicniPodaci(imerod, polStr);
        //char pol = (polStr != null && !polStr.isEmpty()) ? polStr.charAt(0) : ' ';
        
        java.sql.Date sqlDatum = rs.getDate("DatumRodjenja");
        LocalDate datumRodjenja = sqlDatum != null ? sqlDatum.toLocalDate() : null;
        
        java.sql.Date sqlDatum1 = rs.getDate("DatumPromene");
        LocalDate datumPromene = sqlDatum1 != null ? sqlDatum1.toLocalDate() : null;
        
        //

        return new Gradjanin(JMBG, ime, prezime,datumRodjenja,datumPromene, adresa, lp);
    }
    
}
