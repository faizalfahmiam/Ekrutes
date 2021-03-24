package o0.h.a.b.b;

import java.util.Arrays;

public final class w extends v {
    public final byte[] c;

    public w(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override // o0.h.a.b.b.v
    public final byte[] G() {
        return this.c;
    }
}
