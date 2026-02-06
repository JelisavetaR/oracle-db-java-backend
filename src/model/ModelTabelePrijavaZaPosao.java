/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.Gradjanin;
import domen.PrijavaZaPosao;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import tipovi.DatumPrijave;

/**
 *
 * @author radule
 */
public class ModelTabelePrijavaZaPosao extends AbstractTableModel {

    List<PrijavaZaPosao> lista;
    String[] kolone = {"Sifra Prijave", "Datum prijave", "Prijava Do", "Gradjanin", "Radnja", "Radno Mesto", "Naziv RM"};

    public ModelTabelePrijavaZaPosao() {
        lista = new ArrayList<>();
    }

    public ModelTabelePrijavaZaPosao(List<PrijavaZaPosao> prijave) {
        this.lista = prijave;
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
        PrijavaZaPosao prijava = lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return prijava.getSifraPrijave();
            case 1:
                //return prijava.getDatumPrijave();
                //DatumPrijave dp = prijava.getDatumPrijave();
                /*if (prijava.getDatumPrijave() != null) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                    return prijava.getDatumPrijave().getDatumPrijave().format(formatter);
                } else {
                    return "";
                }*/

                DatumPrijave dp = prijava.getDatumPrijave();
                if (dp != null && dp.getDatumPrijave() != null) {
                    // Formatiramo LocalDate u String
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                    return dp.getDatumPrijave().format(formatter);
                } else {
                    return "";
                }
            case 2:
                return prijava.getPrijavaDo();
            case 3:
                return prijava.getGradjanin().getJMBG();
            /*Gradjanin g = prijava.getGradjanin();
                if (g != null) {
                    return g.getJMBG(); // ovo mora biti String ili long
                } else {
                    return "";
                }*/
            case 4:
                return prijava.getRadnja().getRadnjaID();
            case 5:
                return prijava.getRadnoMesto().getSifraRadnogMesta();
            case 6:
                return prijava.getRadnoMesto().getNazivRM();
            default:
                return "";
        }
    }
    
    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<PrijavaZaPosao> getLista() {
        return lista;
    }
    
     public void setLista(ArrayList<PrijavaZaPosao> novaLista) {
        lista = novaLista;
        fireTableDataChanged();
    }

    public void add(PrijavaZaPosao p) {
        lista.add(p);
        fireTableDataChanged();
    }

    public void remove(int selectedRow) {
        lista.remove(selectedRow);
        fireTableDataChanged();
    }


    public PrijavaZaPosao returnObject(int red) {
        return lista.get(red);
    }
}
