package s0.t.b;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import s0.t.b.k;

public class d implements Runnable {
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ k g;

    public d(k kVar, ArrayList arrayList) {
        this.g = kVar;
        this.f = arrayList;
    }

    public void run() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            k.a aVar = (k.a) it.next();
            k kVar = this.g;
            Objects.requireNonNull(kVar);
            RecyclerView.d0 d0Var = aVar.a;
            View view = null;
            View view2 = d0Var == null ? null : d0Var.a;
            RecyclerView.d0 d0Var2 = aVar.b;
            if (d0Var2 != null) {
                view = d0Var2.a;
            }
            if (view2 != null) {
                ViewPropertyAnimator duration = view2.animate().setDuration(kVar.f);
                kVar.r.add(aVar.a);
                duration.translationX((float) (aVar.e - aVar.c));
                duration.translationY((float) (aVar.f - aVar.d));
                duration.alpha(0.0f).setListener(new i(kVar, aVar, duration, view2)).start();
            }
            if (view != null) {
                ViewPropertyAnimator animate = view.animate();
                kVar.r.add(aVar.b);
                animate.translationX(0.0f).translationY(0.0f).setDuration(kVar.f).alpha(1.0f).setListener(new j(kVar, aVar, animate, view)).start();
            }
        }
        this.f.clear();
        this.g.n.remove(this.f);
    }
}
