package m0.d.a.l.w.h;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import m0.d.a.l.o;
import m0.d.a.l.u.w;
import m0.d.a.l.w.d.b;

public class a implements e<Bitmap, byte[]> {
    public final Bitmap.CompressFormat a = Bitmap.CompressFormat.JPEG;
    public final int b = 100;

    @Override // m0.d.a.l.w.h.e
    public w<byte[]> a(w<Bitmap> wVar, o oVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        wVar.get().compress(this.a, this.b, byteArrayOutputStream);
        wVar.d();
        return new b(byteArrayOutputStream.toByteArray());
    }
}
