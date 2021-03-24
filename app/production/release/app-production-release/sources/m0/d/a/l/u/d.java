package m0.d.a.l.u;

import java.io.File;
import java.util.List;
import m0.d.a.l.a;
import m0.d.a.l.m;
import m0.d.a.l.t.d;
import m0.d.a.l.u.g;
import m0.d.a.l.v.n;

public class d implements g, d.a<Object> {
    public final List<m> f;
    public final h<?> g;
    public final g.a h;
    public int i = -1;
    public m j;
    public List<n<File, ?>> k;
    public int l;
    public volatile n.a<?> m;
    public File n;

    public d(List<m> list, h<?> hVar, g.a aVar) {
        this.f = list;
        this.g = hVar;
        this.h = aVar;
    }

    public d(h<?> hVar, g.a aVar) {
        List<m> a = hVar.a();
        this.f = a;
        this.g = hVar;
        this.h = aVar;
    }

    @Override // m0.d.a.l.u.g
    public boolean a() {
        while (true) {
            List<n<File, ?>> list = this.k;
            if (list != null) {
                if (this.l < list.size()) {
                    this.m = null;
                    boolean z = false;
                    while (!z) {
                        if (!(this.l < this.k.size())) {
                            break;
                        }
                        List<n<File, ?>> list2 = this.k;
                        int i2 = this.l;
                        this.l = i2 + 1;
                        File file = this.n;
                        h<?> hVar = this.g;
                        this.m = list2.get(i2).a(file, hVar.e, hVar.f, hVar.i);
                        if (this.m != null && this.g.g(this.m.c.a())) {
                            this.m.c.f(this.g.o, this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
            int i3 = this.i + 1;
            this.i = i3;
            if (i3 >= this.f.size()) {
                return false;
            }
            m mVar = this.f.get(this.i);
            h<?> hVar2 = this.g;
            File b = hVar2.b().b(new e(mVar, hVar2.n));
            this.n = b;
            if (b != null) {
                this.j = mVar;
                this.k = this.g.c.b.f(b);
                this.l = 0;
            }
        }
    }

    @Override // m0.d.a.l.t.d.a
    public void c(Exception exc) {
        this.h.j(this.j, exc, this.m.c, a.DATA_DISK_CACHE);
    }

    @Override // m0.d.a.l.u.g
    public void cancel() {
        n.a<?> aVar = this.m;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // m0.d.a.l.t.d.a
    public void d(Object obj) {
        this.h.l(this.j, obj, this.m.c, a.DATA_DISK_CACHE, this.j);
    }
}
