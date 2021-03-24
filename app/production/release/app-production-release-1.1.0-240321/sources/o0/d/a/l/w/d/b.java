package o0.d.a.l.w.d;

import java.util.Objects;
import o0.d.a.l.u.w;

public class b implements w<byte[]> {
    public final byte[] f;

    public b(byte[] bArr) {
        Objects.requireNonNull(bArr, "Argument must not be null");
        this.f = bArr;
    }

    @Override // o0.d.a.l.u.w
    public int b() {
        return this.f.length;
    }

    @Override // o0.d.a.l.u.w
    public Class<byte[]> c() {
        return byte[].class;
    }

    @Override // o0.d.a.l.u.w
    public void d() {
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // o0.d.a.l.u.w
    public byte[] get() {
        return this.f;
    }
}
