package com.example.uts_pbo_fitri;

public class Dosen extends user{
    //atribut tambahan
    private String nidn;
    private String mataKuliahAjar;

    //construktor
    public Dosen (String nama, String email, String alamat, String noHP, String nidn, String mataKuliahAjar) {
        super(nama, email, alamat, noHP);
        setNidn(nidn);
        setMataKuliahAjar(mataKuliahAjar);
    }

    //getter dan setter
    public String getNidn () {
        return nidn;
    }
    public void setNidn(String nidn) {
        //validasi nidn harus diawali 'D'
        if (nidn != null && nidn.startsWith("D")) {
            this.nidn = nidn;
        } else {
            System.out.println("NIDN harus diawalai dengan huruf 'D'");
        }
    }

    public String getMataKuliahAjar() {
        return mataKuliahAjar;
    }
    public void setMataKuliahAjar(String mataKuliahAjar) {
        //validasi tidak boleh kosong
        if (mataKuliahAjar != null && !mataKuliahAjar.isEmpty()) {
            this.mataKuliahAjar = mataKuliahAjar;
        } else {
            System.out.println("Mata kuliah tidak boleh kosong");
        }
    }

    //Override tampilkan info
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("NIDN      : " + nidn);
        System.out.println("Mengajar  : " + mataKuliahAjar);
    }

    //method mengajar
    public void mengajar() {
        System.out.println("Dosen " + getNama() + " sedang mengajar mata kuliah " + mataKuliahAjar);
    }
}
