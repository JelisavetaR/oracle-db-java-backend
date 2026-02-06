/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.GradjaninOsnovno;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author radule
 */
public class ModelTabeleOsnovnoGradjanin extends AbstractTableModel{
    List<GradjaninOsnovno> lista; 
    String[] kolone = {"JMBG", "Ime", "Prezime"};

    public ModelTabeleOsnovnoGradjanin() {
        lista = new ArrayList<>();
    }
     public ModelTabeleOsnovnoGradjanin(List<GradjaninOsnovno> gradjani) {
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
        GradjaninOsnovno gradjanin = lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return gradjanin.getJmbg();
            case 1:
                return gradjanin.getIme();
            case 2:
                return gradjanin.getPrezime();
            default:
                return "";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<GradjaninOsnovno> getLista() {
        return lista;
    }
    
     public void setLista(ArrayList<GradjaninOsnovno> novaLista) {
        lista = novaLista;
        fireTableDataChanged();
    }

    public void add(GradjaninOsnovno g) {
        lista.add(g);
        fireTableDataChanged();
    }

    public void remove(int selectedRow) {
        lista.remove(selectedRow);
        fireTableDataChanged();
    }

    public GradjaninOsnovno returnObject(int red) {
        return lista.get(red);
    }
    
}
