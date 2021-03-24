package m0.h.b.h.e.l;

import java.io.InputStream;
import m0.h.b.h.e.l.c;

public class d implements c.d {
    public final /* synthetic */ byte[] a;
    public final /* synthetic */ int[] b;

    public d(e eVar, byte[] bArr, int[] iArr) {
        this.a = bArr;
        this.b = iArr;
    }

    @Override // m0.h.b.h.e.l.c.d
    public void a(InputStream inputStream, int i) {
        try {
            inputStream.read(this.a, this.b[0], i);
            int[] iArr = this.b;
            iArr[0] = iArr[0] + i;
        } finally {
            inputStream.close();
        }
    }
}
