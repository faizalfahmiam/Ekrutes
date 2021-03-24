package o0.h.b.h.e.k;

import java.util.concurrent.Callable;
import o0.h.b.h.e.l.b;

public class m implements Callable<Void> {
    public final /* synthetic */ long f;
    public final /* synthetic */ String g;
    public final /* synthetic */ t h;

    public m(t tVar, long j, String str) {
        this.h = tVar;
        this.f = j;
        this.g = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public Void call() {
        if (this.h.o()) {
            return null;
        }
        b bVar = this.h.l;
        bVar.c.e(this.f, this.g);
        return null;
    }
}
