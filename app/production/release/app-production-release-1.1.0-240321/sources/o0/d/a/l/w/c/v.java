package o0.d.a.l.w.c;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import java.util.Objects;
import o0.d.a.l.o;
import o0.d.a.l.q;
import o0.d.a.l.u.w;
import o0.d.a.l.w.c.s;

public final class v implements q<ParcelFileDescriptor, Bitmap> {
    public final m a;

    public v(m mVar) {
        this.a = mVar;
    }

    /* Return type fixed from 'o0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    @Override // o0.d.a.l.q
    public w<Bitmap> a(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, o oVar) {
        m mVar = this.a;
        return mVar.a(new s.b(parcelFileDescriptor, mVar.d, mVar.c), i, i2, oVar, m.k);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, o0.d.a.l.o] */
    @Override // o0.d.a.l.q
    public boolean b(ParcelFileDescriptor parcelFileDescriptor, o oVar) {
        Objects.requireNonNull(this.a);
        return true;
    }
}
