package o0.d.a.l.w.g;

import android.graphics.Bitmap;
import o0.d.a.l.u.s;
import o0.d.a.l.w.e.b;
import o0.d.a.l.w.g.g;

public class e extends b<c> implements s {
    public e(c cVar) {
        super(cVar);
    }

    @Override // o0.d.a.l.w.e.b, o0.d.a.l.u.s
    public void a() {
        ((c) this.f).b().prepareToDraw();
    }

    @Override // o0.d.a.l.u.w
    public int b() {
        g gVar = ((c) this.f).f.a;
        return gVar.a.f() + gVar.o;
    }

    @Override // o0.d.a.l.u.w
    public Class<c> c() {
        return c.class;
    }

    @Override // o0.d.a.l.u.w
    public void d() {
        ((c) this.f).stop();
        c cVar = (c) this.f;
        cVar.i = true;
        g gVar = cVar.f.a;
        gVar.c.clear();
        Bitmap bitmap = gVar.l;
        if (bitmap != null) {
            gVar.e.e(bitmap);
            gVar.l = null;
        }
        gVar.f = false;
        g.a aVar = gVar.i;
        if (aVar != null) {
            gVar.d.m(aVar);
            gVar.i = null;
        }
        g.a aVar2 = gVar.k;
        if (aVar2 != null) {
            gVar.d.m(aVar2);
            gVar.k = null;
        }
        g.a aVar3 = gVar.n;
        if (aVar3 != null) {
            gVar.d.m(aVar3);
            gVar.n = null;
        }
        gVar.a.clear();
        gVar.j = true;
    }
}
