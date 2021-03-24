package s0.l.b;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import s0.h.j.l;

public class j0 implements Runnable {
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ Map g;

    public j0(k0 k0Var, ArrayList arrayList, Map map) {
        this.f = arrayList;
        this.g = map;
    }

    public void run() {
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f.get(i);
            AtomicInteger atomicInteger = l.a;
            view.setTransitionName((String) this.g.get(view.getTransitionName()));
        }
    }
}
