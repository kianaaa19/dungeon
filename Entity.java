/**
 * Entity = class induk (parent / superclass) untuk semua makhluk di game.
 * Materi: Sesi 1 (OOP & Java), Sesi 2 (Class & Object), Sesi 3 (Constructor,
 * tipe data, pembatasan akses), Sesi 4 (Parameter), Sesi 5 (Inheritance).
 */
public class Entity {

    // ===== Sesi 3: tipe data + pembatasan akses (private = enkapsulasi) =====
    private String nama;     // String  -> teks
    private int hp;          // int     -> bilangan bulat
    private int hpMaks;
    private int kekuatan;
    private char simbol;     // char    -> satu karakter, dipakai untuk "pixel" di peta
    private int x;           // posisi kolom di peta
    private int y;           // posisi baris di peta

    // ===== Sesi 3: Constructor =====
    // Constructor utama (parameter lengkap)
    public Entity(String nama, int hpMaks, int kekuatan, char simbol, int x, int y) {
        this.nama = nama;
        this.hpMaks = hpMaks;
        this.hp = hpMaks;          // awalnya HP penuh
        this.kekuatan = kekuatan;
        this.simbol = simbol;
        this.x = x;
        this.y = y;
    }

    // Constructor overload: pakai nilai default (HP 50, kekuatan 5)
    public Entity(String nama, char simbol, int x, int y) {
        this(nama, 50, 5, simbol, x, y);   // memanggil constructor utama
    }

    // ===== Getter & Setter (cara resmi mengakses atribut private) =====
    public String getNama() { return nama; }
    public int getHp() { return hp; }
    public int getHpMaks() { return hpMaks; }
    public int getKekuatan() { return kekuatan; }
    public char getSimbol() { return simbol; }
    public int getX() { return x; }
    public int getY() { return y; }

    // Setter dengan validasi: HP tidak boleh < 0 dan tidak boleh > hpMaks
    public void setHp(int hpBaru) {
        if (hpBaru < 0) {
            hp = 0;
        } else if (hpBaru > hpMaks) {
            hp = hpMaks;
        } else {
            hp = hpBaru;
        }
    }

    // Setter dengan validasi: kekuatan tidak boleh negatif
    public void setKekuatan(int kekuatanBaru) {
        if (kekuatanBaru >= 0) {
            kekuatan = kekuatanBaru;
        }
    }

    // ===== Sesi 4: Method dengan parameter =====
    public void pindahKe(int xBaru, int yBaru) {
        this.x = xBaru;
        this.y = yBaru;
    }

    // Parameter berupa OBJECT (target bertipe Entity)
    // Mengembalikan jumlah damage (return value bertipe int)
    public int serang(Entity target) {
        int damage = kekuatan;
        target.terimaDamage(damage);
        return damage;
    }

    public void terimaDamage(int jumlah) {
        setHp(hp - jumlah);
    }

    // Method overloading: nama sama, parameter beda
    public void sembuh(int jumlah) {
        setHp(hp + jumlah);
    }

    public void sembuh() {
        sembuh(hpMaks / 2);   // default: sembuh setengah HP maksimal
    }

    public boolean isHidup() {
        return hp > 0;
    }

    // Jarak "kotak" (Manhattan) ke entity lain, dipakai untuk cek bersebelahan
    public int jarakKe(Entity lain) {
        return Math.abs(x - lain.getX()) + Math.abs(y - lain.getY());
    }
}
