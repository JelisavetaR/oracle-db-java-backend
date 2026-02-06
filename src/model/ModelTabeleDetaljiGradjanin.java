/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.Adresa;
import domen.Gradjanin;
import domen.GradjaninDetalji;
import domen.GradjaninOsnovno;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author radule
 */
public class ModelTabeleDetaljiGradjanin extends AbstractTableModel {

    List<GradjaninDetalji> lista;
    String[] kolone = {"JMBG", "Ime roditelja", "Pol", "Datum rodjenja", "Datum promene", "Adresa"};

    public ModelTabeleDetaljiGradjanin() {
        lista = new ArrayList<>();
    }

    public ModelTabeleDetaljiGradjanin(List<GradjaninDetalji> gradjani) {
        this.lista = gradjani;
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
        GradjaninDetalji gradjanin = lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return gradjanin.getJmbg();
            case 1:
                return gradjanin.getLicnipod() != null ? gradjanin.getLicnipod().getImeRoditelja() : "";
            case 2:
                return gradjanin.getLicnipod() != null ? gradjanin.getLicnipod().getPol() : "";
            case 3:
                return gradjanin.getDatumRodjenja();
            case 4:
                return gradjanin.getDatumPromene();
            case 5:
                if (gradjanin.getAdresa() != null) {
                    Adresa adresa = gradjanin.getAdresa();
                    String drzava = adresa.getSifraDrzave() != null ? adresa.getSifraDrzave().getSifraDrzave() : "";
                    String grad = adresa.getSifraGrada() != null ? adresa.getSifraGrada().getSifraGrada() : "";
                    String opstina = adresa.getSifraOpstine() != null ? adresa.getSifraOpstine().getSifraOpstine() : "";
                    String sifraAdrese = adresa.getSifraAdrese() != null ? adresa.getSifraAdrese() : "";
                    String ulica = adresa.getNazivUlice() != null ? adresa.getNazivUlice() : "";
                    String broj = adresa.getBroj() != null ? adresa.getBroj() : "";

                    return drzava + " " + grad + " " + opstina + " " + sifraAdrese + " " + ulica + " " + broj;
                } else {
                    return "";
                }
            default:
                return "";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<GradjaninDetalji> getLista() {
        return lista;
    }

    public void setLista(ArrayList<GradjaninDetalji> novaLista) {
        lista = novaLista;
        fireTableDataChanged();
    }

    public void add(GradjaninDetalji g) {
        lista.add(g);
        fireTableDataChanged();
    }

    public void remove(int selectedRow) {
        lista.remove(selectedRow);
        fireTableDataChanged();
    }

    public GradjaninDetalji returnObject(int red) {
        return lista.get(red);
    }

}
