package u0.l.b;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

public final class c0 implements Runnable {
    public final /* synthetic */ Object f;
    public final /* synthetic */ k0 g;
    public final /* synthetic */ View h;
    public final /* synthetic */ Fragment i;
    public final /* synthetic */ ArrayList j;
    public final /* synthetic */ ArrayList k;
    public final /* synthetic */ ArrayList l;
    public final /* synthetic */ Object m;

    public c0(Object obj, k0 k0Var, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
        this.f = obj;
        this.g = k0Var;
        this.h = view;
        this.i = fragment;
        this.j = arrayList;
        this.k = arrayList2;
        this.l = arrayList3;
        this.m = obj2;
    }

    public void run() {
        Object obj = this.f;
        if (obj != null) {
            this.g.m(obj, this.h);
            this.k.addAll(f0.h(this.g, this.f, this.i, this.j, this.h));
        }
        if (this.l != null) {
            if (this.m != null) {
                ArrayList<View> arrayList = new ArrayList<>();
                arrayList.add(this.h);
                this.g.n(this.m, this.l, arrayList);
            }
            this.l.clear();
            this.l.add(this.h);
        }
    }
}
