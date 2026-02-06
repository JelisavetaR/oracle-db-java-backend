/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.PotvrdaOsiguranja;
import domen.PrijavaZaPosao;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author radule
 */
public class ModelTabelePotvrdaOsiguranja extends AbstractTableModel {

    List<PotvrdaOsiguranja> lista;
    String[] kolone = {"Delovodni broj", "Vreme zavodjenja", "Datum pocetka", "Radno vreme", "Vrsta zaposlenja", "Datum podnosenja", "Primalac", "Tip",
        "Osnova os", "Zanimanje", "Gradjanin", "Poslodavac", "Ugovor", "Slika dokaza 1", "Slika dokaza 2", "Slika dokaza 3"};

    public ModelTabelePotvrdaOsiguranja() {
        lista = new ArrayList<>();
    }

    public ModelTabelePotvrdaOsiguranja(List<PotvrdaOsiguranja> potvrde) {
        this.lista = potvrde;
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        PotvrdaOsiguranja p = lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return p.getDelovodniBroj();
            case 1:
                return p.getVremeZavodjenja();
            case 2:
                return p.getDatumPocetka();      // LocalDate – prikazuje se kao 2026-01-13
            case 3:
                return p.getRadnoVreme();
            case 4:
                return p.getVrstaZaposlenja();
            case 5:
                return p.getDatumPodnosenja();   // LocalDate
            case 6:
                return p.getPrimalac().getSifraPrimaoca();
            case 7:
                return p.getTip().getSifraTipa();
            case 8:
                return p.getOsnova().getSifraOsnove();
            case 9:
                return p.getZanimanje().getSifraZanimanja();
            case 10:
                return p.getGradjanin().getJMBG();
            case 11:
                return p.getPoslodavac().getJMBG();
            case 12:
                return p.getUgovor().getBrUgovora();
            case 13:
                return p.getSlika1() != null ? "Postoji slika" : "Nema";
            case 14:
                return p.getSlika2() != null ? "Postoji slika" : "Nema";
            case 15:
                return p.getSlika3() != null ? "Postoji slika" : "Nema";
            default:
                return "";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<PotvrdaOsiguranja> getLista() {
        return lista;
    }

    public void setLista(ArrayList<PotvrdaOsiguranja> novaLista) {
        lista = novaLista;
        fireTableDataChanged();
    }

    public void add(PotvrdaOsiguranja p) {
        lista.add(p);
        fireTableDataChanged();
    }

    public void remove(int selectedRow) {
        lista.remove(selectedRow);
        fireTableDataChanged();
    }

    public PotvrdaOsiguranja returnObject(int red) {
        return lista.get(red);
    }
}
