package o0.d.a.l.v;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import o0.d.a.e;
import o0.d.a.l.o;
import o0.d.a.l.t.d;
import o0.d.a.l.v.n;

public class d implements n<File, ByteBuffer> {

    public static final class a implements o0.d.a.l.t.d<ByteBuffer> {
        public final File f;

        public a(File file) {
            this.f = file;
        }

        @Override // o0.d.a.l.t.d
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // o0.d.a.l.t.d
        public void b() {
        }

        @Override // o0.d.a.l.t.d
        public void cancel() {
        }

        @Override // o0.d.a.l.t.d
        public o0.d.a.l.a e() {
            return o0.d.a.l.a.LOCAL;
        }

        @Override // o0.d.a.l.t.d
        public void f(e eVar, d.a<? super ByteBuffer> aVar) {
            try {
                aVar.d(o0.d.a.r.a.a(this.f));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                }
                aVar.c(e);
            }
        }
    }

    public static class b implements o<File, ByteBuffer> {
        @Override // o0.d.a.l.v.o
        public n<File, ByteBuffer> b(r rVar) {
            return new d();
        }
    }

    /* Return type fixed from 'o0.d.a.l.v.n$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    @Override // o0.d.a.l.v.n
    public n.a<ByteBuffer> a(File file, int i, int i2, o oVar) {
        File file2 = file;
        return new n.a(new o0.d.a.q.d(file2), new a(file2));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.d.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(File file) {
        return true;
    }
}
