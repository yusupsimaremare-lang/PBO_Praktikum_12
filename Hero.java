public class Hero {
    private int id;
    private String nama;
    private int level;

    // 1. Constructor Kosong (untuk HeroDAO)
    public Hero() {
    }

    // 2. Constructor Berparameter (Nama & Level) - UNTUK DI MAIN APP BARIS 13 & 14
    public Hero(String nama, int level) {
        this.nama = nama;
        this.level = level;
    }

    // 3. Constructor Lengkap (ID, Nama, Level)
    public Hero(int id, String nama, int level) {
        this.id = id;
        this.nama = nama;
        this.level = level;
    }

    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }
}