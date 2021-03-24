package u0.l.b;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import u0.e.a;
import u0.l.b.f0;

public final class e0 implements Runnable {
    public final /* synthetic */ k0 f;
    public final /* synthetic */ a g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ f0.b i;
    public final /* synthetic */ ArrayList j;
    public final /* synthetic */ View k;
    public final /* synthetic */ Fragment l;
    public final /* synthetic */ Fragment m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ ArrayList o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Rect q;

    public e0(k0 k0Var, a aVar, Object obj, f0.b bVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f = k0Var;
        this.g = aVar;
        this.h = obj;
        this.i = bVar;
        this.j = arrayList;
        this.k = view;
        this.l = fragment;
        this.m = fragment2;
        this.n = z;
        this.o = arrayList2;
        this.p = obj2;
        this.q = rect;
    }

    public void run() {
        a<String, View> e = f0.e(this.f, this.g, this.h, this.i);
        if (e != null) {
            this.j.addAll(e.values());
            this.j.add(this.k);
        }
        f0.c(this.l, this.m, this.n, e, false);
        Object obj = this.h;
        if (obj != null) {
            this.f.u(obj, this.o, this.j);
            View k2 = f0.k(e, this.i, this.p, this.n);
            if (k2 != null) {
                this.f.j(k2, this.q);
            }
        }
    }
}
