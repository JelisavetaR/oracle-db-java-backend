/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tipovi;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Struct;
import oracle.sql.Datum;
import oracle.sql.ORAData;
import oracle.sql.ORADataFactory;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;

/**
 *
 * @author radule
 */
public class LicniPodaci implements ORAData, ORADataFactory{
 public static final String SQL_TYPENAME = "LICNI_PODACI_";

    private String imeRoditelja;
    private String Pol;

    public LicniPodaci() {
    }

    public LicniPodaci(String imeRoditelja, String Pol) {
        this.imeRoditelja = imeRoditelja;
        this.Pol = Pol;
    }

    public String getImeRoditelja() {
        return imeRoditelja;
    }

    public void setImeRoditelja(String imeRoditelja) {
        this.imeRoditelja = imeRoditelja;
    }

    public String getPol() {
        return Pol;
    }

    public void setPol(String Pol) {
        this.Pol = Pol;
    }
    
    

    @Override
    public Datum toDatum(Connection conn) throws SQLException {
        StructDescriptor desc = StructDescriptor.createDescriptor(SQL_TYPENAME, conn);
        Object[] attributes = new Object[]{Pol, imeRoditelja};
        return new STRUCT(desc, conn, attributes);
    }

    @Override
    public ORAData create(Datum datum, int i) throws SQLException {
        Struct s = (Struct) datum;
        Object[] attr = s.getAttributes();
        return new LicniPodaci((String) attr[1], (String) attr[0]);
    }
    
}
