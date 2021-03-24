package u0.l.b;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import u0.h.j.l;

public class h0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ ArrayList g;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ ArrayList j;

    public h0(k0 k0Var, int i2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f = i2;
        this.g = arrayList;
        this.h = arrayList2;
        this.i = arrayList3;
        this.j = arrayList4;
    }

    public void run() {
        for (int i2 = 0; i2 < this.f; i2++) {
            AtomicInteger atomicInteger = l.a;
            ((View) this.g.get(i2)).setTransitionName((String) this.h.get(i2));
            ((View) this.i.get(i2)).setTransitionName((String) this.j.get(i2));
        }
    }
}
