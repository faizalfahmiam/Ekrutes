package m0.h.b.g;

import java.util.Map;
import m0.h.b.k.a;
import m0.h.b.k.b;

public final /* synthetic */ class r implements Runnable {
    public final Map.Entry f;
    public final a g;

    public r(Map.Entry entry, a aVar) {
        this.f = entry;
        this.g = aVar;
    }

    public void run() {
        Map.Entry entry = this.f;
        ((b) entry.getKey()).a(this.g);
    }
}
