package o0.h.a.c.t;

import android.graphics.Typeface;
import o0.h.a.c.r.b;
import o0.h.a.c.r.c;

public final class a extends d {
    public final Typeface a;
    public final AbstractC0082a b;
    public boolean c;

    /* renamed from: o0.h.a.c.t.a$a  reason: collision with other inner class name */
    public interface AbstractC0082a {
    }

    public a(AbstractC0082a aVar, Typeface typeface) {
        this.a = typeface;
        this.b = aVar;
    }

    @Override // o0.h.a.c.t.d
    public void a(int i) {
        c(this.a);
    }

    @Override // o0.h.a.c.t.d
    public void b(Typeface typeface, boolean z) {
        c(typeface);
    }

    public final void c(Typeface typeface) {
        if (!this.c) {
            c cVar = ((b) this.b).a;
            a aVar = cVar.v;
            boolean z = true;
            if (aVar != null) {
                aVar.c = true;
            }
            if (cVar.s != typeface) {
                cVar.s = typeface;
            } else {
                z = false;
            }
            if (z) {
                cVar.k();
            }
        }
    }
}
