package u0.t.b;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

public class e implements Runnable {
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ k g;

    public e(k kVar, ArrayList arrayList) {
        this.g = kVar;
        this.f = arrayList;
    }

    public void run() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            RecyclerView.d0 d0Var = (RecyclerView.d0) it.next();
            k kVar = this.g;
            Objects.requireNonNull(kVar);
            View view = d0Var.a;
            ViewPropertyAnimator animate = view.animate();
            kVar.o.add(d0Var);
            animate.alpha(1.0f).setDuration(kVar.c).setListener(new g(kVar, d0Var, view, animate)).start();
        }
        this.f.clear();
        this.g.l.remove(this.f);
    }
}
