/**
 * Boss = turunan dari Enemy, yang juga turunan dari Entity.
 * Ini contoh inheritance bertingkat (multilevel): Entity -> Enemy -> Boss.
 */
public class Boss extends Enemy {

    private static final int BONUS_DAMAGE = 4;   // konstanta (final)

    public Boss(String nama, int x, int y) {
        super(nama, 80, 10, 'B', 100, x, y);
    }

    // Override: serangan Boss lebih sakit karena ada bonus damage
    @Override
    public int serang(Entity target) {
        int damage = getKekuatan() + BONUS_DAMAGE;
        target.terimaDamage(damage);
        return damage;
    }
}
