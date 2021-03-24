package m0.d.a.l.v;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import m0.d.a.e;
import m0.d.a.l.o;
import m0.d.a.l.t.d;
import m0.d.a.l.v.n;

public class b<Data> implements n<byte[], Data> {
    public final AbstractC0037b<Data> a;

    public static class a implements o<byte[], ByteBuffer> {

        /* renamed from: m0.d.a.l.v.b$a$a  reason: collision with other inner class name */
        public class C0036a implements AbstractC0037b<ByteBuffer> {
            public C0036a(a aVar) {
            }

            @Override // m0.d.a.l.v.b.AbstractC0037b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // m0.d.a.l.v.b.AbstractC0037b
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // m0.d.a.l.v.o
        public n<byte[], ByteBuffer> b(r rVar) {
            return new b(new C0036a(this));
        }
    }

    /* renamed from: m0.d.a.l.v.b$b  reason: collision with other inner class name */
    public interface AbstractC0037b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    public static class c<Data> implements m0.d.a.l.t.d<Data> {
        public final byte[] f;
        public final AbstractC0037b<Data> g;

        public c(byte[] bArr, AbstractC0037b<Data> bVar) {
            this.f = bArr;
            this.g = bVar;
        }

        @Override // m0.d.a.l.t.d
        public Class<Data> a() {
            return this.g.a();
        }

        @Override // m0.d.a.l.t.d
        public void b() {
        }

        @Override // m0.d.a.l.t.d
        public void cancel() {
        }

        @Override // m0.d.a.l.t.d
        public m0.d.a.l.a e() {
            return m0.d.a.l.a.LOCAL;
        }

        @Override // m0.d.a.l.t.d
        public void f(e eVar, d.a<? super Data> aVar) {
            aVar.d(this.g.b(this.f));
        }
    }

    public static class d implements o<byte[], InputStream> {

        public class a implements AbstractC0037b<InputStream> {
            public a(d dVar) {
            }

            @Override // m0.d.a.l.v.b.AbstractC0037b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // m0.d.a.l.v.b.AbstractC0037b
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // m0.d.a.l.v.o
        public n<byte[], InputStream> b(r rVar) {
            return new b(new a(this));
        }
    }

    public b(AbstractC0037b<Data> bVar) {
        this.a = bVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, m0.d.a.l.o] */
    @Override // m0.d.a.l.v.n
    public n.a a(byte[] bArr, int i, int i2, o oVar) {
        byte[] bArr2 = bArr;
        return new n.a(new m0.d.a.q.d(bArr2), new c(bArr2, this.a));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m0.d.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(byte[] bArr) {
        return true;
    }
}
