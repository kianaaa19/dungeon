/**
 * GameMap = peta dungeon. Menggambar "pixel" memakai karakter di konsol.
 * Tiap kotak = 2 karakter lebar supaya terlihat persegi.
 */
public class GameMap {

    private String[] denah;   // '#' = tembok, '.' = lantai
    private int lebar;
    private int tinggi;

    public GameMap() {
        denah = new String[] {
            "####################",
            "#..................#",
            "#..####......####..#",
            "#..#..........#....#",
            "#..#...####...#....#",
            "#......#..#........#",
            "#..#...####...#....#",
            "#..#..........#....#",
            "#..####......####..#",
            "#..................#",
            "####################"
        };
        tinggi = denah.length;
        lebar = denah[0].length();
    }

    public int getLebar() { return lebar; }
    public int getTinggi() { return tinggi; }

    // Cek apakah koordinat (x, y) adalah tembok / di luar peta
    public boolean isTembok(int x, int y) {
        if (x < 0 || y < 0 || x >= lebar || y >= tinggi) {
            return true;
        }
        return denah[y].charAt(x) == '#';
    }

    // Menggambar seluruh peta + semua objek ke layar
    public void gambar(Player player, Enemy[] musuh, Potion[] potion) {
        for (int y = 0; y < tinggi; y++) {
            StringBuilder baris = new StringBuilder();
            for (int x = 0; x < lebar; x++) {
                baris.append(pixelDi(x, y, player, musuh, potion));
            }
            System.out.println(baris);
        }
    }

    // Menentukan "pixel" apa yang tampil di kotak (x, y)
    private String pixelDi(int x, int y, Player player, Enemy[] musuh, Potion[] potion) {
        if (isTembok(x, y)) {
            return "██";
        }
        if (player.getX() == x && player.getY() == y) {
            return player.getSimbol() + " ";
        }
        for (Enemy e : musuh) {
            if (e.isHidup() && e.getX() == x && e.getY() == y) {
                return e.getSimbol() + " ";
            }
        }
        for (Potion p : potion) {
            if (!p.isSudahDiambil() && p.getX() == x && p.getY() == y) {
                return "+ ";
            }
        }
        return ". ";
    }
}
