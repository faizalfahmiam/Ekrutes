package o0.h.b.h;

import java.io.FilenameFilter;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import o0.h.a.b.h.i;
import o0.h.b.h.e.e;
import o0.h.b.h.e.f;
import o0.h.b.h.e.h;
import o0.h.b.h.e.k.a1;
import o0.h.b.h.e.k.c1;
import o0.h.b.h.e.k.f0;
import o0.h.b.h.e.k.g0;
import o0.h.b.h.e.s.d;

public class c implements Callable<Void> {
    public final /* synthetic */ h f;
    public final /* synthetic */ ExecutorService g;
    public final /* synthetic */ d h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ g0 j;

    public c(h hVar, ExecutorService executorService, d dVar, boolean z, g0 g0Var) {
        this.f = hVar;
        this.g = executorService;
        this.h = dVar;
        this.i = z;
        this.j = g0Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public Void call() {
        h hVar = this.f;
        ExecutorService executorService = this.g;
        d dVar = this.h;
        o0.h.b.c cVar = hVar.b;
        cVar.a();
        hVar.m.b().n(executorService, new f(hVar, dVar)).n(executorService, new e(hVar, cVar.c.b, dVar, executorService));
        if (!this.i) {
            return null;
        }
        g0 g0Var = this.j;
        d dVar2 = this.h;
        ExecutorService executorService2 = g0Var.k;
        f0 f0Var = new f0(g0Var, dVar2);
        FilenameFilter filenameFilter = a1.a;
        executorService2.execute(new c1(f0Var, new i()));
        return null;
    }
}
