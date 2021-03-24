package s0.a;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public class i {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(i.class, "_handled");
    private volatile int _handled;
    public final Throwable a;

    public i(Throwable th, boolean z) {
        this.a = th;
        this._handled = z ? 1 : 0;
    }

    public i(Throwable th, boolean z, int i) {
        z = (i & 2) != 0 ? false : z;
        this.a = th;
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        this._handled = i2;
    }

    public String toString() {
        return getClass().getSimpleName() + '[' + this.a + ']';
    }
}
