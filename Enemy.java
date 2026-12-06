/**
 * Enemy = musuh biasa. Turunan dari Entity (Sesi 5: Inheritance).
 */
public class Enemy extends Entity {

    private int hadiahSkor;

    // Constructor lengkap
    public Enemy(String nama, int hpMaks, int kekuatan, char simbol,
                 int hadiahSkor, int x, int y) {
        super(nama, hpMaks, kekuatan, simbol, x, y);
        this.hadiahSkor = hadiahSkor;
    }

    // Constructor overload: musuh default (Slime kecil)
    public Enemy(String nama, int x, int y) {
        this(nama, 30, 6, 'E', 10, x, y);
    }

    public int getHadiahSkor() { return hadiahSkor; }

    // Musuh bergerak 1 langkah mendekati player.
    // Parameter: player (object), peta (object), semua (array musuh lain)
    public void kejar(Player player, GameMap peta, Enemy[] semua) {
        int dx = Integer.compare(player.getX(), getX());   // -1, 0, atau 1
        int dy = Integer.compare(player.getY(), getY());

        // Coba gerak ke arah sumbu yang jaraknya lebih jauh dulu
        boolean horizontalDulu =
                Math.abs(player.getX() - getX()) >= Math.abs(player.getY() - getY());

        if (horizontalDulu) {
            if (!coba(dx, 0, player, peta, semua)) {
                coba(0, dy, player, peta, semua);
            }
        } else {
            if (!coba(0, dy, player, peta, semua)) {
                coba(dx, 0, player, peta, semua);
            }
        }
    }

    // Method bantu (private: hanya dipakai di dalam class ini)
    private boolean coba(int dx, int dy, Player player, GameMap peta, Enemy[] semua) {
        if (dx == 0 && dy == 0) {
            return false;
        }
        int xBaru = getX() + dx;
        int yBaru = getY() + dy;
        if (peta.isTembok(xBaru, yBaru)) {
            return false;
        }
        if (xBaru == player.getX() && yBaru == player.getY()) {
            return false;
        }
        for (Enemy lain : semua) {
            if (lain != this && lain.isHidup()
                    && lain.getX() == xBaru && lain.getY() == yBaru) {
                return false;
            }
        }
        pindahKe(xBaru, yBaru);
        return true;
    }
}
