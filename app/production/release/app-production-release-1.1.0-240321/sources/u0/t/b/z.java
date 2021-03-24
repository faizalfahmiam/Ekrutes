package u0.t.b;

import androidx.recyclerview.widget.RecyclerView;
import u0.e.e;
import u0.e.h;
import u0.h.i.c;
import u0.h.i.d;

public class z {
    public final h<RecyclerView.d0, a> a = new h<>();
    public final e<RecyclerView.d0> b = new e<>();

    public static class a {
        public static c<a> d = new d(20);
        public int a;
        public RecyclerView.l.c b;
        public RecyclerView.l.c c;

        public static a a() {
            a b2 = d.b();
            return b2 == null ? new a() : b2;
        }

        public static void b(a aVar) {
            aVar.a = 0;
            aVar.b = null;
            aVar.c = null;
            d.a(aVar);
        }
    }

    public interface b {
    }

    public void a(RecyclerView.d0 d0Var) {
        a orDefault = this.a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.a.put(d0Var, orDefault);
        }
        orDefault.a |= 1;
    }

    public void b(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a orDefault = this.a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.a.put(d0Var, orDefault);
        }
        orDefault.c = cVar;
        orDefault.a |= 8;
    }

    public void c(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a orDefault = this.a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.a.put(d0Var, orDefault);
        }
        orDefault.b = cVar;
        orDefault.a |= 4;
    }

    public boolean d(RecyclerView.d0 d0Var) {
        a orDefault = this.a.getOrDefault(d0Var, null);
        return (orDefault == null || (orDefault.a & 1) == 0) ? false : true;
    }

    public final RecyclerView.l.c e(RecyclerView.d0 d0Var, int i) {
        a m;
        RecyclerView.l.c cVar;
        int e = this.a.e(d0Var);
        if (e >= 0 && (m = this.a.m(e)) != null) {
            int i2 = m.a;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                m.a = i3;
                if (i == 4) {
                    cVar = m.b;
                } else if (i == 8) {
                    cVar = m.c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    this.a.k(e);
                    a.b(m);
                }
                return cVar;
            }
        }
        return null;
    }

    public void f(RecyclerView.d0 d0Var) {
        a orDefault = this.a.getOrDefault(d0Var, null);
        if (orDefault != null) {
            orDefault.a &= -2;
        }
    }

    public void g(RecyclerView.d0 d0Var) {
        int r = this.b.r() - 1;
        while (true) {
            if (r < 0) {
                break;
            } else if (d0Var == this.b.s(r)) {
                e<RecyclerView.d0> eVar = this.b;
                Object[] objArr = eVar.h;
                Object obj = objArr[r];
                Object obj2 = e.j;
                if (obj != obj2) {
                    objArr[r] = obj2;
                    eVar.f = true;
                }
            } else {
                r--;
            }
        }
        a remove = this.a.remove(d0Var);
        if (remove != null) {
            a.b(remove);
        }
    }
}
