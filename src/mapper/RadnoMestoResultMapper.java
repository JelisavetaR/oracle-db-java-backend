/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mapper;

import domen.RadnoMesto;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author radule
 */
public class RadnoMestoResultMapper {

    public static RadnoMesto mapToResultSetRadnoMesto(ResultSet resultSet) throws SQLException {
        RadnoMesto rm = new RadnoMesto();
        String sifrarm=resultSet.getString("SifraRadnogMesta");
        String nazivrm=resultSet.getString("NazivRM");
        
        rm.setNazivRM(nazivrm);
        rm.setSifraRadnogMesta(sifrarm);
        
        return rm;
    }

}
