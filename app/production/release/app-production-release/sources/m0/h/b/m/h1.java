package m0.h.b.m;

import android.content.Intent;
import java.util.concurrent.ExecutorService;
import m0.h.a.b.b.p.d;
import m0.h.a.b.h.h;

public final class h1 implements c0 {
    public final ExecutorService a;

    public h1(ExecutorService executorService) {
        this.a = executorService;
    }

    @Override // m0.h.b.m.c0
    public final h<Integer> a(Intent intent) {
        return d.c(this.a, new g1(intent));
    }
}
