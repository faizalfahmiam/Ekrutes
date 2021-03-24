package o0.h.a.b.f.b;

import java.util.Map;
import java.util.Objects;
import o0.g.a.a.c;

public final class a1 implements Runnable {
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;
    public final /* synthetic */ a h;

    public a1(a aVar, String str, long j) {
        this.h = aVar;
        this.f = str;
        this.g = j;
    }

    public final void run() {
        Object obj;
        Map map;
        a aVar = this.h;
        String str = this.f;
        long j = this.g;
        Objects.requireNonNull(aVar.a);
        aVar.b();
        c.e(str);
        if (aVar.c.isEmpty()) {
            aVar.d = j;
        }
        Integer num = aVar.c.get(str);
        if (num != null) {
            map = aVar.c;
            obj = Integer.valueOf(num.intValue() + 1);
        } else if (aVar.c.size() >= 100) {
            aVar.j().i.a("Too many ads visible");
            return;
        } else {
            aVar.c.put(str, 1);
            map = aVar.b;
            obj = Long.valueOf(j);
        }
        map.put(str, obj);
    }
}
