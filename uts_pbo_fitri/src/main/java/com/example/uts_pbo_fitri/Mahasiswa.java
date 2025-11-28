package com.example.uts_pbo_fitri;

public class Mahasiswa extends user {
    //atribut tambahan
    private String nim;
    private String jurusan;
    private double ipk;

    //construktor
    public Mahasiswa (String nama, String email, String alamat, String noHP, String nim, String jurusan, double ipk) {
        super(nama, email, alamat, noHP);
        setNim(nim);
        setJurusan(jurusan);
        setIpk(ipk);
    }

    //getter dan setter
    public String getNim() {
        return nim;
    }
    public  void setNim(String nim) {
        //validasi nim harus diawali "M"
        if (nim != null && nim.startsWith("M")) {
            this.nim = nim;
        } else {
            System.out.println("NIM harus diawali huruf 'M'!");
        }
    }

    public String getJurusan() {
        return nim;
    }
    public void setJurusan(String jurusan) {
        //validasi jurusan tidak boleh kosong
        if (jurusan != null && !jurusan.isEmpty()) {
            this.jurusan = jurusan;
        } else {
            System.out.println("Jurusan tidak boleh kosong!");
        }
    }

    public double getIpk() {
        return ipk;
    }
    public void setIpk(double ipk) {
        //validasi ipk antara 0.0 - 4.0
        if (ipk >= 0.0 && ipk <= 4.0) {
            this.ipk = ipk;
        } else {
            System.out.println("IPK harus antara 0.00 - 4.00");
        }
    }

    //Override tampilkan info
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("NIM      : " + nim);
        System.out.println("Jurusan  : " + jurusan);
        System.out.println("IPK      : " + ipk);
    }

    public void ambilMataKuliah(MataKuliah mk) {
        System.out.println("Mahasiswa " + getNama() + " mengambil mata kuliah " + mk.getNamaMatkul());
    }
}
