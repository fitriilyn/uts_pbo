package com.example.uts_pbo_fitri;

public class Main {
    public static void main(String[] args) {
        System.out.println("========SIMULASI E-LEARNING========");

        //membuat objek matkul
        MataKuliah mk1 = new MataKuliah("MK001", "Pemrograman Berorientasi Objek", 3);
        MataKuliah mk2 = new MataKuliah("MK002", "Basis Data Terdistribusi", 3);

        //membuat objek dosen
        Dosen dosen1 = new Dosen("Ibu Siti", "siti@utb.ac.id", "Bandung", "08127456382", "D12345", "PBO");

        //membuat objek mahasiswa
        Mahasiswa mhs1 = new Mahasiswa("Fitri Liyani", "fitriilyn68@gmail.com", "Sumedang", "081536343368", "M24552011166", "Teknik Informatika", 3.90);

        //tampilkan info
        mk1.tampilkanInfo();
        System.out.println();

        //tampilkan info dosen
        dosen1.tampilkanInfo();
        System.out.println();

        //tampilkan info mahasiswa
        mhs1.tampilkanInfo();
        System.out.println("\n======== INTERAKSI =======");

        //skenario interaksi
        //1. dosen mengajar
        dosen1.mengajar();

        //2. mahasiswa mengambil matkul
        mhs1.ambilMataKuliah(mk1);
        mhs1.ambilMataKuliah(mk2);

        System.out.println("\n========= TEST VALIDASI =========");
        Mahasiswa mhsError = new Mahasiswa("Kinan", "kinan@gmail.com", "Bandung", "0855", "123", "DKV", 4.0);
    }
}
