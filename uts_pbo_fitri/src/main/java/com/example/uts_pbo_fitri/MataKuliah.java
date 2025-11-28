package com.example.uts_pbo_fitri;

public class MataKuliah {
    //atribut
    private String kode;
    private String namaMatkul;
    private int sks;

    //construktor
    public MataKuliah (String kode, String namaMatkul, int sks) {
        setKode(kode);
        setNamaMatkul(namaMatkul);
        setSks(sks);
    }

    //getter dan setter
    public String getKode() {
        return kode;
    }
    public void setKode(String kode) {
        //validasi harus diawali 'MK'
        if (kode != null && kode.startsWith("MK")) {
            this.kode = kode;
        } else {
            System.out.println("Kode mata kuliah harus diawali 'MK'");
        }
    }

    public String getNamaMatkul() {
        return namaMatkul;
    }
    public void setNamaMatkul(String namaMatkul) {
        //validasi tidak boleh kosong
        if (namaMatkul != null && !namaMatkul.isEmpty()) {
            this.namaMatkul = namaMatkul;
        } else {
            System.out.println("Nama mata kuliah tidak boleh kosong");
        }
    }

    public int getSks() {
        return sks;
    }
    public void setSks(int sks) {
        //validasi antara 1 sampai 4
        if (sks >= 1 && sks <= 4) {
            this.sks = sks;
        } else {
            System.out.println("SKS harus antara 1-4!");
        }
    }

    //Method tampilkan info
    public void tampilkanInfo() {
        System.out.println("=====DATA MATA KULIAH=====");
        System.out.println("Kode   : " + kode);
        System.out.println("Nama   : " + namaMatkul);
        System.out.println("SKS    : " + sks);
    }
}
