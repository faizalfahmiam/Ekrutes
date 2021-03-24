package o0.d.a.l.w.g;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import o0.d.a.l.o;
import o0.d.a.l.q;
import o0.d.a.l.u.c0.b;
import o0.d.a.l.u.w;
import u0.x.f;

public class j implements q<InputStream, c> {
    public final List<ImageHeaderParser> a;
    public final q<ByteBuffer, c> b;
    public final b c;

    public j(List<ImageHeaderParser> list, q<ByteBuffer, c> qVar, b bVar) {
        this.a = list;
        this.b = qVar;
        this.c = bVar;
    }

    /* Return type fixed from 'o0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    @Override // o0.d.a.l.q
    public w<c> a(InputStream inputStream, int i, int i2, o oVar) {
        byte[] bArr;
        InputStream inputStream2 = inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream2.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e);
            }
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.b.a(ByteBuffer.wrap(bArr), i, i2, oVar);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, o0.d.a.l.o] */
    @Override // o0.d.a.l.q
    public boolean b(InputStream inputStream, o oVar) {
        return !((Boolean) oVar.c(i.b)).booleanValue() && f.d(this.a, inputStream, this.c) == ImageHeaderParser.ImageType.GIF;
    }
}
