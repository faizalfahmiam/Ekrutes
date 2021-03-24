package u0.l.b;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import u0.h.j.l;

public class i0 implements Runnable {
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ Map g;

    public i0(k0 k0Var, ArrayList arrayList, Map map) {
        this.f = arrayList;
        this.g = map;
    }

    public void run() {
        String str;
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f.get(i);
            AtomicInteger atomicInteger = l.a;
            String transitionName = view.getTransitionName();
            if (transitionName != null) {
                Iterator it = this.g.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (transitionName.equals(entry.getValue())) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                view.setTransitionName(str);
            }
        }
    }
}
