package defpackage;

import android.content.Context;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.d.h.c;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

/* renamed from: i0  reason: default package */
/* compiled from: java-style lambda group */
public final class i0<T> implements p<a> {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public i0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public final void a(a aVar) {
        int i = this.a;
        if (i == 0) {
            a aVar2 = aVar;
            if (aVar2 != null) {
                int ordinal = aVar2.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal == 2 || ordinal == 4) {
                            c cVar = (c) this.b;
                            cVar.Y = 0;
                            cVar.a0 = 0;
                            cVar.Z = 0;
                        } else {
                            return;
                        }
                    }
                    f.c();
                    return;
                }
                Context h = ((c) this.b).h();
                if (h != null) {
                    i.b(h, "it1");
                    String w = ((c) this.b).w(R.string.str_menuunggu);
                    i.b(w, "getString(R.string.str_menuunggu)");
                    f.f(h, w);
                }
            }
        } else if (i == 1) {
            a aVar3 = aVar;
            if (aVar3 != null) {
                int ordinal2 = aVar3.ordinal();
                if (ordinal2 == 0) {
                    Context h2 = ((c) this.b).h();
                    if (h2 != null) {
                        i.b(h2, "it1");
                        String w2 = ((c) this.b).w(R.string.str_menuunggu);
                        i.b(w2, "getString(R.string.str_menuunggu)");
                        f.f(h2, w2);
                    }
                } else if (ordinal2 == 1 || ordinal2 == 2 || ordinal2 == 4) {
                    f.c();
                }
            }
        } else {
            throw null;
        }
    }
}
