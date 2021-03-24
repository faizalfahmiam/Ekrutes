package b1;

import java.util.zip.Inflater;

public final class o implements z {
    public int f;
    public boolean g;
    public final i h;
    public final Inflater i;

    public o(i iVar, Inflater inflater) {
        this.h = iVar;
        this.i = inflater;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0079 A[Catch:{ DataFormatException -> 0x00ac }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x006d A[SYNTHETIC] */
    @Override // b1.z
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long H(b1.f r9, long r10) {
        /*
        // Method dump skipped, instructions count: 229
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.o.H(b1.f, long):long");
    }

    public final void a() {
        int i2 = this.f;
        if (i2 != 0) {
            int remaining = i2 - this.i.getRemaining();
            this.f -= remaining;
            this.h.b((long) remaining);
        }
    }

    @Override // b1.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.g) {
            this.i.end();
            this.g = true;
            this.h.close();
        }
    }

    @Override // b1.z
    public a0 d() {
        return this.h.d();
    }
}
