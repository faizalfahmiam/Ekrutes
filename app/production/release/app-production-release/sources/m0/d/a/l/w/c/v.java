package m0.d.a.l.w.c;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import java.util.Objects;
import m0.d.a.l.o;
import m0.d.a.l.q;
import m0.d.a.l.u.w;
import m0.d.a.l.w.c.s;

public final class v implements q<ParcelFileDescriptor, Bitmap> {
    public final m a;

    public v(m mVar) {
        this.a = mVar;
    }

    /* Return type fixed from 'm0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public w<Bitmap> a(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, o oVar) {
        m mVar = this.a;
        return mVar.a(new s.b(parcelFileDescriptor, mVar.d, mVar.c), i, i2, oVar, m.k);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public boolean b(ParcelFileDescriptor parcelFileDescriptor, o oVar) {
        Objects.requireNonNull(this.a);
        return true;
    }
}
