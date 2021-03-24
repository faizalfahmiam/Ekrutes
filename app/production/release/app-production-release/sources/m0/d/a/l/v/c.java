package m0.d.a.l.v;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import m0.d.a.l.d;
import m0.d.a.l.o;
import m0.d.a.r.a;

public class c implements d<ByteBuffer> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.io.File, m0.d.a.l.o] */
    @Override // m0.d.a.l.d
    public boolean a(ByteBuffer byteBuffer, File file, o oVar) {
        try {
            a.b(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e);
            }
            return false;
        }
    }
}
