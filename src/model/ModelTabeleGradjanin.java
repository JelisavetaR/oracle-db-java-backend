/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.Adresa;
import domen.Gradjanin;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author radule
 */
public class ModelTabeleGradjanin extends AbstractTableModel {

    List<Gradjanin> lista;
    String[] kolone = {"JMBG", "Ime", "Prezime", "Ime roditelja", "Datum rodjenja", "Datum promene", "Pol", "Adresa"};

    public ModelTabeleGradjanin() {
        lista = new ArrayList<>();
    }

    public ModelTabeleGradjanin(List<Gradjanin> gradjani) {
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
        Gradjanin gradjanin = lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return gradjanin.getJMBG();
            case 1:
                return gradjanin.getIme();
            case 2:
                return gradjanin.getPrezime();
            case 3:
                return gradjanin.getLicnipodaci() != null ? gradjanin.getLicnipodaci().getImeRoditelja() : "";
            case 4:
                return gradjanin.getDatumRodjenja();
            /*case 5:
                return student.getKontakt() != null ? student.getKontakt().getBrojTelefona() : "";
            case 6:
                return student.getKontakt() != null ? student.getKontakt().getEmail() : "";*/
            case 5:
                return gradjanin.getDatumPromene();
            case 6:
                return gradjanin.getLicnipodaci() != null ? gradjanin.getLicnipodaci().getPol() : "";
            case 7:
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

    public List<Gradjanin> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Gradjanin> novaLista) {
        lista = novaLista;
        fireTableDataChanged();
    }

    public void add(Gradjanin g) {
        lista.add(g);
        fireTableDataChanged();
    }

    public void remove(int selectedRow) {
        lista.remove(selectedRow);
        fireTableDataChanged();
    }

    public Gradjanin returnObject(int red) {
        return lista.get(red);
    }

}
