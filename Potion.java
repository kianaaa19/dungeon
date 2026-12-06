/**
 * Potion = benda yang bisa diambil player untuk menyembuhkan HP.
 * Class biasa (bukan turunan Entity) untuk menunjukkan class mandiri.
 */
public class Potion {

    private int x;
    private int y;
    private int penyembuh;
    private boolean sudahDiambil;

    public Potion(int x, int y, int penyembuh) {
        this.x = x;
        this.y = y;
        this.penyembuh = penyembuh;
        this.sudahDiambil = false;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isSudahDiambil() { return sudahDiambil; }

    // Menandai potion sudah diambil dan mengembalikan jumlah penyembuhannya
    public int ambil() {
        sudahDiambil = true;
        return penyembuh;
    }
}
