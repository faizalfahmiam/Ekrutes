package o0.h.b.h.e.k;

import java.util.concurrent.Callable;
import o0.h.a.b.h.h;
import o0.h.a.b.h.i;

public class c1 implements Runnable {
    public final /* synthetic */ Callable f;
    public final /* synthetic */ i g;

    public class a implements o0.h.a.b.h.a<T, Void> {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // o0.h.a.b.h.a
        public Void a(h hVar) {
            if (hVar.m()) {
                i iVar = c1.this.g;
                iVar.a.p(hVar.i());
                return null;
            }
            i iVar2 = c1.this.g;
            iVar2.a.o(hVar.h());
            return null;
        }
    }

    public c1(Callable callable, i iVar) {
        this.f = callable;
        this.g = iVar;
    }

    public void run() {
        try {
            ((h) this.f.call()).e(new a());
        } catch (Exception e) {
            this.g.a.o(e);
        }
    }
}
