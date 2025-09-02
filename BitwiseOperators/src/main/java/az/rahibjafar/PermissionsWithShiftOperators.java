package az.rahibjafar;

public class PermissionsWithShiftOperators {
    public static final int READ   = 1 << 0;
    public static final int WRITE  = 1 << 1;
    public static final int DELETE = 1 << 2;
    public static final int EXEC   = 1 << 3;

    private int mask;

    public PermissionsWithShiftOperators(int initial) {
        this.mask = initial;
    }

    public void add(int perm) {
        mask |= perm;
    }

    public void remove(int perm) {
        mask &= ~perm;
    }

    public void toggle(int perm) {
        mask ^= perm;
    }

    public boolean has(int perm) {
        return (mask & perm) != 0;
    }

    public int value() {
        return mask;
    }
}
