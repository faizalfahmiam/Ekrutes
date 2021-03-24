package o0.d.a.l.w.c;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import o0.d.a.l.o;
import o0.d.a.l.q;
import o0.d.a.l.u.w;
import o0.d.a.r.a;

public class g implements q<ByteBuffer, Bitmap> {
    public final m a;

    public g(m mVar) {
        this.a = mVar;
    }

    /* Return type fixed from 'o0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    @Override // o0.d.a.l.q
    public w<Bitmap> a(ByteBuffer byteBuffer, int i, int i2, o oVar) {
        AtomicReference<byte[]> atomicReference = a.a;
        return this.a.b(new a.C0061a(byteBuffer), i, i2, oVar, m.k);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, o0.d.a.l.o] */
    @Override // o0.d.a.l.q
    public boolean b(ByteBuffer byteBuffer, o oVar) {
        Objects.requireNonNull(this.a);
        return true;
    }
}
