/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mapper;

import domen.GradjaninOsnovno;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author radule
 */
public class GradjaninOsnovnoResultSetMapper {
    public static GradjaninOsnovno mapToResultSetGradjaninOsnovno(ResultSet rs) throws SQLException {

        String jmbg = rs.getString("JMBG");
        String ime = rs.getString("Ime");
        String prezime = rs.getString("Prezime");

        GradjaninOsnovno g = new GradjaninOsnovno(jmbg, ime, prezime);

        return g;
    }
}
