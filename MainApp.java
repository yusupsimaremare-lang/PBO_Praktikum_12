import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        HeroDAO dao = new HeroDAO();

        // =========================
        // INSERT
        // =========================
        System.out.println("--- PROSES INSERT DATA ---");

        Hero h1 = new Hero("Gatotkaca", 99);
        Hero h2 = new Hero("Kadita", 45);

        dao.simpanPahlawan(h1);
        dao.simpanPahlawan(h2);

        // =========================
        // READ
        // =========================
        System.out.println("\n--- ISI DATABASE SAAT INI ---");

        List<Hero> daftar = dao.ambilSemuaHero();

        for (Hero h : daftar) {
            System.out.println("[*] ID: " + h.getId()
                    + " | Nama: " + h.getNama()
                    + " | Level: " + h.getLevel());
        }

        // =========================
        // UPDATE
        // =========================
        System.out.println("\n--- PROSES UPDATE DATA ---");
        dao.updateLevel(1, 100);

        // =========================
        // DELETE
        // =========================
        System.out.println("\n--- PROSES DELETE DATA ---");
        dao.hapusHero(2);

        // =========================
        // READ LAGI
        // =========================
        System.out.println("\n--- ISI DATABASE SETELAH UPDATE & DELETE ---");

        daftar = dao.ambilSemuaHero();

        for (Hero h : daftar) {
            System.out.println("[*] ID: " + h.getId()
                    + " | Nama: " + h.getNama()
                    + " | Level: " + h.getLevel());
        }
    }
}