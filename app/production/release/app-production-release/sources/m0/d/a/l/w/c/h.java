package m0.d.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;
import m0.d.a.l.o;
import m0.d.a.l.q;
import m0.d.a.l.u.w;

public final class h implements q<ByteBuffer, Bitmap> {
    public final d a = new d();

    /* Return type fixed from 'm0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public w<Bitmap> a(ByteBuffer byteBuffer, int i, int i2, o oVar) {
        return this.a.a(ImageDecoder.createSource(byteBuffer), i, i2, oVar);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public /* bridge */ /* synthetic */ boolean b(ByteBuffer byteBuffer, o oVar) {
        return true;
    }
}
