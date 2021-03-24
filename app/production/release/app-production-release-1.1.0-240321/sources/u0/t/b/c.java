package u0.t.b;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import u0.t.b.k;

public class c implements Runnable {
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ k g;

    public c(k kVar, ArrayList arrayList) {
        this.g = kVar;
        this.f = arrayList;
    }

    public void run() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            k.b bVar = (k.b) it.next();
            k kVar = this.g;
            RecyclerView.d0 d0Var = bVar.a;
            int i = bVar.b;
            int i2 = bVar.c;
            int i3 = bVar.d;
            int i4 = bVar.e;
            Objects.requireNonNull(kVar);
            View view = d0Var.a;
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (i5 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i6 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator animate = view.animate();
            kVar.p.add(d0Var);
            animate.setDuration(kVar.e).setListener(new h(kVar, d0Var, i5, view, i6, animate)).start();
        }
        this.f.clear();
        this.g.m.remove(this.f);
    }
}
