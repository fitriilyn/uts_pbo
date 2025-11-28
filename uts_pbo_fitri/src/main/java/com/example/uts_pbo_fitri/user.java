package com.example.uts_pbo_fitri;

public class user {
    //atribut
    private String nama;
    private String email;
    private String alamat;
    private String noHP;

    //construktor
    public user(String nama, String email, String alamat, String noHP) {
        setNama(nama);
        setEmail(email);
        setAlamat(alamat);
        setNoHP(noHP);
    }

    //getter dan setter
    public String getNama() {
        return nama;
    }
    public void setNama(String nama) {
        //validasi nama tidak boleh kosong
        if (nama != null && !nama.isEmpty()) {
            this.nama = nama;
        } else {
            System.out.println("Nama tidak boleh kosong!");
        }
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        //validasi email harus mengandung @
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Email tidak valid (harus ada @)");
        }
    }

    public String getAlamat() {
        return alamat;
    }
    public void setAlamat(String alamat) {
        //validasi alamat tidak boleh kosong
        if (alamat != null && !alamat.isEmpty()) {
            this.alamat = alamat;
        } else {
            System.out.println("Alamat tidak boleh kosong");
        }
    }

    public  String getNoHP() {
        return noHP;
    }
    public void setNoHP (String noHP) {
        //validasi no hp minimal 10digit
        if (noHP != null && noHP.length() >= 10) {
            this.noHP = noHP;
        } else {
            System.out.println("No HP minimal 10 digit");
        }
    }

    //Method Tampilkan Info
    public void tampilkanInfo() {
        System.out.println("=====DATA USER=====");
        System.out.println("Nama    : " + nama);
        System.out.println("Email   : " + email);
        System.out.println("Alamat  : " + alamat);
        System.out.println("No HP   : " + noHP);
    }
}


