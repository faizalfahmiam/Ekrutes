package u0.s;

import android.content.Context;
import android.os.Bundle;
import java.util.UUID;
import u0.o.e;
import u0.o.j;
import u0.o.k;
import u0.o.x;
import u0.o.y;
import u0.v.a;
import u0.v.b;
import u0.v.c;

public final class e implements j, y, c {
    public final j f;
    public Bundle g;
    public final k h;
    public final b i;
    public final UUID j;
    public e.b k;
    public e.b l;
    public g m;

    public e(Context context, j jVar, Bundle bundle, j jVar2, g gVar) {
        this(context, jVar, bundle, jVar2, gVar, UUID.randomUUID(), null);
    }

    public e(Context context, j jVar, Bundle bundle, j jVar2, g gVar, UUID uuid, Bundle bundle2) {
        this.h = new k(this);
        b bVar = new b(this);
        this.i = bVar;
        this.k = e.b.CREATED;
        this.l = e.b.RESUMED;
        this.j = uuid;
        this.f = jVar;
        this.g = bundle;
        this.m = gVar;
        bVar.a(bundle2);
        if (jVar2 != null) {
            this.k = ((k) jVar2.a()).b;
        }
    }

    @Override // u0.o.j
    public u0.o.e a() {
        return this.h;
    }

    public void b() {
        k kVar;
        e.b bVar;
        if (this.k.ordinal() < this.l.ordinal()) {
            kVar = this.h;
            bVar = this.k;
        } else {
            kVar = this.h;
            bVar = this.l;
        }
        kVar.f(bVar);
    }

    @Override // u0.v.c
    public a d() {
        return this.i.b;
    }

    @Override // u0.o.y
    public x i() {
        g gVar = this.m;
        if (gVar != null) {
            UUID uuid = this.j;
            x xVar = gVar.c.get(uuid);
            if (xVar != null) {
                return xVar;
            }
            x xVar2 = new x();
            gVar.c.put(uuid, xVar2);
            return xVar2;
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }
}
