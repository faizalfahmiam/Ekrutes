package o0.d.a.l.w.h;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import o0.d.a.l.o;
import o0.d.a.l.u.w;
import o0.d.a.l.w.d.b;
import o0.d.a.l.w.g.c;
import o0.d.a.r.a;

public class d implements e<c, byte[]> {
    @Override // o0.d.a.l.w.h.e
    public w<byte[]> a(w<c> wVar, o oVar) {
        byte[] bArr;
        ByteBuffer asReadOnlyBuffer = wVar.get().f.a.a.g().asReadOnlyBuffer();
        AtomicReference<byte[]> atomicReference = a.a;
        a.b bVar = (asReadOnlyBuffer.isReadOnly() || !asReadOnlyBuffer.hasArray()) ? null : new a.b(asReadOnlyBuffer.array(), asReadOnlyBuffer.arrayOffset(), asReadOnlyBuffer.limit());
        if (bVar != null && bVar.a == 0 && bVar.b == bVar.c.length) {
            bArr = asReadOnlyBuffer.array();
        } else {
            ByteBuffer asReadOnlyBuffer2 = asReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr2 = new byte[asReadOnlyBuffer2.limit()];
            asReadOnlyBuffer2.position(0);
            asReadOnlyBuffer2.get(bArr2);
            bArr = bArr2;
        }
        return new b(bArr);
    }
}
