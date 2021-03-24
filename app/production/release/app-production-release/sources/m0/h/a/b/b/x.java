package m0.h.a.b.b;

import java.lang.ref.WeakReference;

public abstract class x extends v {
    public static final WeakReference<byte[]> d = new WeakReference<>(null);
    public WeakReference<byte[]> c = d;

    public x(byte[] bArr) {
        super(bArr);
    }

    @Override // m0.h.a.b.b.v
    public final byte[] G() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.c.get();
            if (bArr == null) {
                bArr = I();
                this.c = new WeakReference<>(bArr);
            }
        }
        return bArr;
    }

    public abstract byte[] I();
}
