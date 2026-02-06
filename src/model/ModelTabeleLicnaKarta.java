/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.Gradjanin;
import domen.LicnaKarta;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author radule
 */
public class ModelTabeleLicnaKarta extends AbstractTableModel{
    List<LicnaKarta> lista; 
    String[] kolone = {"JMBG", "Br. dokumenta", "Datum izdavanja", "Vazi do", "Policijaska stanica", "Ime"};

    public ModelTabeleLicnaKarta() {
        lista = new ArrayList<>();
    }
     public ModelTabeleLicnaKarta(List<LicnaKarta> licneKarte) {
        this.lista = licneKarte;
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
    LicnaKarta lk = lista.get(rowIndex);
    

        switch (columnIndex) {
            case 0:
                return lk.getGradjanin().getJMBG();
            case 1:
                return lk.getBrojDokumenta();
            case 2:
                return lk.getDatumIzdavanja();
            case 3:
                return lk.getVaziDo();
            case 4:
                return lk.getPs().getSifraPS();
            case 5:
                return lk.getGradjanin().getIme();
            /*case 6:
                return student.getKontakt() != null ? student.getKontakt().getEmail() : "";*/
            default:
                return "";    
        }
    }
    
     @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<LicnaKarta> getLista() {
        return lista;
    }
    
     public void setLista(ArrayList<LicnaKarta> novaLista) {
        lista = novaLista;
        fireTableDataChanged();
    }

    public void add(LicnaKarta lk) {
        lista.add(lk);
        fireTableDataChanged();
    }

    public void remove(int selectedRow) {
        lista.remove(selectedRow);
        fireTableDataChanged();
    }

    public LicnaKarta returnObject(int red) {
        return lista.get(red);
    }
    
}
