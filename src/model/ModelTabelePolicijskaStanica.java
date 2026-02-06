/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.PolicijskaStanica;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author radule
 */
public class ModelTabelePolicijskaStanica extends AbstractTableModel{
    List<PolicijskaStanica>lista;
    String[] kolone = {"Sifra PS", "Naziv PS"};

    public ModelTabelePolicijskaStanica() {
        lista = new ArrayList<>();
    }

    public ModelTabelePolicijskaStanica(List<PolicijskaStanica> stanice) {
        this.lista = stanice;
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
        PolicijskaStanica ps= lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return ps.getSifraPS();
            case 1:
                return ps.getNazivPS();
            default:
                return "";
        }    
    }
    
    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<PolicijskaStanica> getLista() {
        return lista;
    }

    public void setLista(ArrayList<PolicijskaStanica> novaLista) {
        lista = novaLista;
        fireTableDataChanged();
    }

    public void add(PolicijskaStanica ps) {
        lista.add(ps);
        fireTableDataChanged();
    }

    public void remove(int selectedRow) {
        lista.remove(selectedRow);
        fireTableDataChanged();
    }

    public PolicijskaStanica returnObject(int red) {
        return lista.get(red);
    }
    
}
