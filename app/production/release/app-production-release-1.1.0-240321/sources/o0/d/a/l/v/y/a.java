package o0.d.a.l.v.y;

import java.io.InputStream;
import java.util.Objects;
import java.util.Queue;
import o0.d.a.l.t.j;
import o0.d.a.l.v.g;
import o0.d.a.l.v.m;
import o0.d.a.l.v.n;
import o0.d.a.l.v.o;
import o0.d.a.l.v.r;

public class a implements n<g, InputStream> {
    public static final o0.d.a.l.n<Integer> b = o0.d.a.l.n.a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);
    public final m<g, g> a;

    /* renamed from: o0.d.a.l.v.y.a$a  reason: collision with other inner class name */
    public static class C0053a implements o<g, InputStream> {
        public final m<g, g> a = new m<>(500);

        @Override // o0.d.a.l.v.o
        public n<g, InputStream> b(r rVar) {
            return new a(this.a);
        }
    }

    public a(m<g, g> mVar) {
        this.a = mVar;
    }

    /* Return type fixed from 'o0.d.a.l.v.n$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Queue<o0.d.a.l.v.m$b<?>> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // o0.d.a.l.v.n
    public n.a<InputStream> a(g gVar, int i, int i2, o0.d.a.l.o oVar) {
        g gVar2 = gVar;
        m<g, g> mVar = this.a;
        if (mVar != null) {
            m.b a2 = m.b.a(gVar2, 0, 0);
            B a3 = mVar.a.a(a2);
            Queue<m.b<?>> queue = m.b.d;
            synchronized (queue) {
                queue.offer(a2);
            }
            B b2 = a3;
            if (b2 == null) {
                m<g, g> mVar2 = this.a;
                Objects.requireNonNull(mVar2);
                mVar2.a.d(m.b.a(gVar2, 0, 0), gVar2);
            } else {
                gVar2 = b2;
            }
        }
        return new n.a(gVar2, new j(gVar2, ((Integer) oVar.c(b)).intValue()));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.d.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(g gVar) {
        return true;
    }
}
