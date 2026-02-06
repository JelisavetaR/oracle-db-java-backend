/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.PrijavaZaPosao;
import domen.Ugovor;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import tipovi.DatumPrijave;

/**
 *
 * @author radule
 */
public class ModelTabeleUgovor extends AbstractTableModel {

    List<Ugovor> lista;
    String[] kolone = {"Br. ugovora", "Datum", "PIB", "JMBG", "Mesto", "Prijava", "Tip ugovora"};

    public ModelTabeleUgovor() {
        lista = new ArrayList<>();
    }

    public ModelTabeleUgovor(List<Ugovor> ugovori) {
        this.lista = ugovori;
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
        Ugovor u = lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return u.getBrUgovora();
            case 1:
                return u.getDatum();
            case 2:
                return u.getPib();
            case 3:
                return u.getGradjanin().getJMBG();
            case 4:
                return u.getMesto().getSiframesta();
            case 5:
                return u.getPrijava().getSifraPrijave();
            case 6:
                return u.getTipUgovora();
            default:
                return "";
        }
    }
@Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Ugovor> getLista() {
        return lista;
    }
    
     public void setLista(ArrayList<Ugovor> novaLista) {
        lista = novaLista;
        fireTableDataChanged();
    }

    public void add(Ugovor u) {
        lista.add(u);
        fireTableDataChanged();
    }

    public void remove(int selectedRow) {
        lista.remove(selectedRow);
        fireTableDataChanged();
    }


    public Ugovor returnObject(int red) {
        return lista.get(red);
    }
}
