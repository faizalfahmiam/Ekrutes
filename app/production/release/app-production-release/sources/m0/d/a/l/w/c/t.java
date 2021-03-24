package m0.d.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import m0.d.a.l.o;
import m0.d.a.l.q;
import m0.d.a.l.u.w;
import m0.d.a.r.a;

public final class t implements q<InputStream, Bitmap> {
    public final d a = new d();

    /* Return type fixed from 'm0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public w<Bitmap> a(InputStream inputStream, int i, int i2, o oVar) {
        InputStream inputStream2 = inputStream;
        AtomicReference<byte[]> atomicReference = a.a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = a.a.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int read = inputStream2.read(andSet);
            if (read >= 0) {
                byteArrayOutputStream.write(andSet, 0, read);
            } else {
                a.a.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return this.a.a(ImageDecoder.createSource((ByteBuffer) ByteBuffer.allocateDirect(byteArray.length).put(byteArray).position(0)), i, i2, oVar);
            }
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, m0.d.a.l.o] */
    @Override // m0.d.a.l.q
    public /* bridge */ /* synthetic */ boolean b(InputStream inputStream, o oVar) {
        return true;
    }
}
