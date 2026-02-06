/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

/**
 *
 * @author radule
 */
public class TipOsiguranja {
    private String sifraTipa;
    private String imeTipa;

    public TipOsiguranja() {
    }

    public TipOsiguranja(String sifraTipa, String imeTipa) {
        this.sifraTipa = sifraTipa;
        this.imeTipa = imeTipa;
    }

    public String getSifraTipa() {
        return sifraTipa;
    }

    public void setSifraTipa(String sifraTipa) {
        this.sifraTipa = sifraTipa;
    }

    public String getImeTipa() {
        return imeTipa;
    }

    public void setImeTipa(String imeTipa) {
        this.imeTipa = imeTipa;
    }
    
    
}
