/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mapper;

import domen.Adresa;
import domen.Drzava;
import domen.Grad;
import domen.Opstina;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author radule
 */
public class AdresaResultSetMapper {

    public static Adresa mapToResultAdresa(ResultSet rs) throws SQLException {
        String sifraDrzave = rs.getString("SifraDrzave");
        String sifraGrada = rs.getString("SifraGrada");
        String sifraOpstine = rs.getString("SifraOpstine");
        String sifraAdrese = rs.getString("SifraAdrese");
        String nazivUlice = rs.getString("NazivUlice");
        String broj = rs.getString("Broj");
        
//        int drzavaId = rs.getInt("SifraDrzave");
        Drzava drzava = new Drzava(sifraDrzave, null);
        Grad grad = new Grad(drzava, sifraGrada);
        Opstina opstina= new Opstina(drzava, grad, sifraOpstine);
        Adresa adresa=new Adresa(drzava, grad, opstina, sifraAdrese, nazivUlice, broj);
        
        return adresa;
    }

}
