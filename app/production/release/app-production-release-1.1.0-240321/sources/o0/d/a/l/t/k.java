package o0.d.a.l.t;

import java.io.InputStream;
import o0.d.a.l.t.e;
import o0.d.a.l.u.c0.b;
import o0.d.a.l.w.c.w;

public final class k implements e<InputStream> {
    public final w a;

    public static final class a implements e.a<InputStream> {
        public final b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // o0.d.a.l.t.e.a
        public Class<InputStream> a() {
            return InputStream.class;
        }

        /* Return type fixed from 'o0.d.a.l.t.e' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // o0.d.a.l.t.e.a
        public e<InputStream> b(InputStream inputStream) {
            return new k(inputStream, this.a);
        }
    }

    public k(InputStream inputStream, b bVar) {
        w wVar = new w(inputStream, bVar);
        this.a = wVar;
        wVar.mark(5242880);
    }

    @Override // o0.d.a.l.t.e
    public void b() {
        this.a.f();
    }

    /* renamed from: c */
    public InputStream a() {
        this.a.reset();
        return this.a;
    }
}
