package utsbukualamat;

public class Kontak {
    private String nama;
    private String telepon;
    private String email;
    private String alamat;
    private String tanggalLahir;
    private String kelamin;
    private String kategori;
    private String catatan;

    public Kontak(String nama, String telepon, String email, String alamat,
                  String tanggalLahir, String kelamin, String kategori, String catatan) {
        this.nama = nama;
        this.telepon = telepon;
        this.email = email;
        this.alamat = alamat;
        this.tanggalLahir = tanggalLahir;
        this.kelamin = kelamin;
        this.kategori = kategori;
        this.catatan = catatan;
    }

    // ============ GETTER SETTER =============
    public String getNama() { return nama; }
    public String getTelepon() { return telepon; }
    public String getEmail() { return email; }
    public String getAlamat() { return alamat; }
    public String getTanggalLahir() { return tanggalLahir; }
    public String getKelamin() { return kelamin; }
    public String getKategori() { return kategori; }
    public String getCatatan() { return catatan; }

    public void setNama(String nama) { this.nama = nama; }
    public void setTelepon(String telepon) { this.telepon = telepon; }
    public void setEmail(String email) { this.email = email; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public void setTanggalLahir(String t) { this.tanggalLahir = t; }
    public void setKelamin(String k) { this.kelamin = k; }
    public void setKategori(String k) { this.kategori = k; }
    public void setCatatan(String c) { this.catatan = c; }
}
