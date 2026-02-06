/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tipovi;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Struct;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import oracle.sql.Datum;
import oracle.sql.ORAData;
import oracle.sql.ORADataFactory;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;

/**
 *
 * @author radule
 */
public class DatumPrijave implements ORAData, ORADataFactory {

    public static final String SQL_TYPENAME = "DATUM_PRIJAVE";

    private LocalDate datumPrijave;

    public DatumPrijave() {
    }

    public DatumPrijave(LocalDate datumPrijave) {
        this.datumPrijave = datumPrijave;
    }

    public LocalDate getDatumPrijave() {
        return datumPrijave;
    }

    public void setDatumPrijave(LocalDate datumPrijave) {
        this.datumPrijave = datumPrijave;
    }

    @Override
    public Datum toDatum(Connection conn) throws SQLException {
        /*StructDescriptor desc = StructDescriptor.createDescriptor(SQL_TYPENAME, conn);
        Object[] attributes = new Object[]{datumPrijave};
        return new STRUCT(desc, conn, attributes);*/
        StructDescriptor desc = StructDescriptor.createDescriptor(SQL_TYPENAME, conn);
        Object[] attributes = new Object[]{
            datumPrijave != null ? java.sql.Date.valueOf(datumPrijave) : null
        };
        return new STRUCT(desc, conn, attributes);
    }

    @Override
    public ORAData create(Datum d, int i) throws SQLException {
        /*Struct s = (Struct) d;
        Object[] attr = s.getAttributes();
        return new DatumPrijave(((LocalDate) attr[0]));*/
        Struct s = (Struct) d;
        Object[] attr = s.getAttributes();

        Object o = attr[0];
        LocalDate ld = null;

        if (o instanceof java.sql.Timestamp ts) {
            ld = ts.toLocalDateTime().toLocalDate();
        } else if (o instanceof java.sql.Date dsql) {
            ld = dsql.toLocalDate();
        }

        return new DatumPrijave(ld);
    }

}
