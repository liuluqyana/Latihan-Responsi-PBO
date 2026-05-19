/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logistik.model;

public class Kendaraan {
    private int    id;
    private String platNomor;
    private String jenis;
    private String merk;

    public Kendaraan(int id, String platNomor, String jenis, String merk) {
        this.id        = id;
        this.platNomor = platNomor;
        this.jenis     = jenis;
        this.merk      = merk;
    }

    public int    getId()        { return id; }
    public String getPlatNomor() { return platNomor; }
    public String getJenis()     { return jenis; }
    public String getMerk()      { return merk; }

    public void setPlatNomor(String platNomor) { this.platNomor = platNomor; }
    public void setJenis(String jenis)         { this.jenis = jenis; }
    public void setMerk(String merk)           { this.merk = merk; }
}