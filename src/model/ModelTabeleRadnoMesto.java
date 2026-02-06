/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.RadnoMesto;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author radule
 */
public class ModelTabeleRadnoMesto extends AbstractTableModel {

    List<RadnoMesto> lista;
    String[] kolone = {"Sifra RM", "Naziv RM"};

    public ModelTabeleRadnoMesto() {
        lista = new ArrayList<>();
    }

    public ModelTabeleRadnoMesto(List<RadnoMesto> rm) {
        this.lista = rm;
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
        RadnoMesto rm = lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return rm.getSifraRadnogMesta();
            case 1:
                return rm.getNazivRM();
            default:
                return "";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<RadnoMesto> getLista() {
        return lista;
    }

    public void setLista(ArrayList<RadnoMesto> novaLista) {
        lista = novaLista;
        fireTableDataChanged();
    }

    public void add(RadnoMesto rm) {
        lista.add(rm);
        fireTableDataChanged();
    }

    public void remove(int selectedRow) {
        lista.remove(selectedRow);
        fireTableDataChanged();
    }

    public RadnoMesto returnObject(int red) {
        return lista.get(red);
    }
}
