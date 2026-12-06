import java.util.Scanner;

/**
 * Main = titik awal program (method main) dan loop game.
 * Kontrol: W/A/S/D lalu Enter. Q untuk keluar.
 * Jalan ke arah musuh = menyerang musuh itu.
 */
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ===== Sesi 2: membuat object dari class =====
        GameMap peta = new GameMap();
        Player player = new Player("Hero", 1, 1);

        Enemy[] musuh = {
            new Enemy("Slime", 10, 1),                       // pakai constructor singkat
            new Enemy("Goblin", 40, 8, 'G', 25, 17, 9),      // pakai constructor lengkap
            new Boss("Raja Slime", 17, 5)                    // object dari class Boss
        };

        Potion[] potion = {
            new Potion(1, 9, 40),
            new Potion(5, 5, 40),
            new Potion(10, 9, 40)
        };

        String pesan = "Selamat datang! Kalahkan semua musuh.";
        boolean berjalan = true;

        while (berjalan) {
            System.out.println();
            peta.gambar(player, musuh, potion);
            tampilkanStatus(player, musuh);
            System.out.println(">> " + pesan);
            System.out.print("Gerak (W/A/S/D, Q=keluar): ");

            if (!input.hasNextLine()) {
                break;   // input habis
            }
            String perintah = input.nextLine().trim().toLowerCase();

            int dx = 0;
            int dy = 0;
            if (perintah.equals("w")) {
                dy = -1;
            } else if (perintah.equals("s")) {
                dy = 1;
            } else if (perintah.equals("a")) {
                dx = -1;
            } else if (perintah.equals("d")) {
                dx = 1;
            } else if (perintah.equals("q")) {
                System.out.println("Game dihentikan. Skor akhir: " + player.getSkor());
                break;
            } else {
                pesan = "Perintah tidak dikenal.";
                continue;
            }

            // ===== Giliran player =====
            pesan = giliranPlayer(player, peta, musuh, potion, dx, dy);

            // ===== Giliran musuh =====
            pesan += giliranMusuh(player, peta, musuh);

            // ===== Cek menang / kalah =====
            if (!player.isHidup()) {
                peta.gambar(player, musuh, potion);
                System.out.println(">> " + pesan);
                System.out.println("KAMU KALAH! Skor akhir: " + player.getSkor());
                berjalan = false;
            } else if (hitungMusuhHidup(musuh) == 0) {
                peta.gambar(player, musuh, potion);
                System.out.println(">> " + pesan);
                System.out.println("KAMU MENANG! Skor akhir: " + player.getSkor());
                berjalan = false;
            }
        }
        input.close();
    }

    // Mengurus gerakan / serangan / ambil potion. Mengembalikan pesan (String).
    private static String giliranPlayer(Player player, GameMap peta, Enemy[] musuh,
                                        Potion[] potion, int dx, int dy) {
        int xTujuan = player.getX() + dx;
        int yTujuan = player.getY() + dy;

        Enemy target = cariMusuhDi(musuh, xTujuan, yTujuan);
        if (target != null) {
            int damage = player.serang(target);
            String pesan = "Kamu menyerang " + target.getNama() + " (" + damage + " damage"
                    + (player.isSeranganKritis() ? ", KRITIS!" : "") + "). ";
            if (!target.isHidup()) {
                player.tambahSkor(target.getHadiahSkor());
                pesan += target.getNama() + " dikalahkan! +" + target.getHadiahSkor() + " skor. ";
            }
            return pesan;
        }

        if (!player.gerak(dx, dy, peta)) {
            return "Ada tembok di sana. ";
        }

        for (Potion p : potion) {
            if (!p.isSudahDiambil() && p.getX() == player.getX() && p.getY() == player.getY()) {
                player.ambilPotion(p);
                return "Kamu mengambil potion, HP pulih! ";
            }
        }
        return "";
    }

    private static String giliranMusuh(Player player, GameMap peta, Enemy[] musuh) {
        String pesan = "";
        for (Enemy e : musuh) {
            if (!e.isHidup()) {
                continue;
            }
            if (e.jarakKe(player) == 1) {
                int damage = e.serang(player);   // Boss.serang() atau Entity.serang()? (polimorfisme)
                pesan += e.getNama() + " menyerang kamu (" + damage + " damage). ";
            } else {
                e.kejar(player, peta, musuh);
            }
        }
        return pesan;
    }

    private static Enemy cariMusuhDi(Enemy[] musuh, int x, int y) {
        for (Enemy e : musuh) {
            if (e.isHidup() && e.getX() == x && e.getY() == y) {
                return e;
            }
        }
        return null;
    }

    private static int hitungMusuhHidup(Enemy[] musuh) {
        int jumlah = 0;
        for (Enemy e : musuh) {
            if (e.isHidup()) {
                jumlah++;
            }
        }
        return jumlah;
    }

    private static void tampilkanStatus(Player player, Enemy[] musuh) {
        System.out.println("HP " + player.getNama() + ": " + player.getHp() + "/" + player.getHpMaks()
                + " | Skor: " + player.getSkor());
        for (Enemy e : musuh) {
            if (e.isHidup()) {
                System.out.println("  [" + e.getSimbol() + "] " + e.getNama()
                        + " HP " + e.getHp() + "/" + e.getHpMaks());
            }
        }
        System.out.println("Legenda: @ kamu | E G B musuh | + potion | ██ tembok");
    }
}
