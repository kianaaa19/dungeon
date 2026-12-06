import java.util.Random;

/**
 * Player = class turunan (child / subclass) dari Entity.
 * Materi Sesi 5: Inheritance (extends, super, override).
 */
public class Player extends Entity {

    private int skor;
    private boolean seranganKritis;   // true kalau serangan terakhir kritis
    private Random acak = new Random();

    // Constructor child memanggil constructor parent lewat super(...)
    public Player(String nama, int x, int y) {
        super(nama, 150, 12, '@', x, y);   // HP 150, kekuatan 12, simbol '@'
        this.skor = 0;
    }

    public int getSkor() { return skor; }
    public boolean isSeranganKritis() { return seranganKritis; }

    public void tambahSkor(int tambahan) {
        if (tambahan > 0) {
            skor += tambahan;
        }
    }

    // ===== Override: perilaku serang Player berbeda dari Entity =====
    // Ada 25% peluang serangan kritis (damage x2). double dipakai sebagai pengali.
    @Override
    public int serang(Entity target) {
        double pengali = 1.0;
        seranganKritis = false;
        if (acak.nextInt(100) < 25) {
            pengali = 2.0;
            seranganKritis = true;
        }
        int damage = (int) (getKekuatan() * pengali);
        target.terimaDamage(damage);
        return damage;
    }

    // Parameter: dx, dy (int) dan peta (object GameMap)
    // Return true kalau berhasil bergerak, false kalau menabrak tembok
    public boolean gerak(int dx, int dy, GameMap peta) {
        int xBaru = getX() + dx;
        int yBaru = getY() + dy;
        if (peta.isTembok(xBaru, yBaru)) {
            return false;
        }
        pindahKe(xBaru, yBaru);
        return true;
    }

    // Parameter berupa object Potion
    public void ambilPotion(Potion potion) {
        sembuh(potion.ambil());
    }
}
