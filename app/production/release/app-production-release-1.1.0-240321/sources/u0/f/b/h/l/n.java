package u0.f.b.h.l;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import u0.f.b.h.c;
import u0.f.b.h.d;
import u0.f.b.h.e;

public class n {
    public static int f;
    public ArrayList<d> a = new ArrayList<>();
    public int b = -1;
    public int c = 0;
    public ArrayList<a> d = null;
    public int e = -1;

    public class a {
        public a(n nVar, d dVar, u0.f.b.d dVar2, int i) {
            new WeakReference(dVar);
            dVar2.o(dVar.D);
            dVar2.o(dVar.E);
            dVar2.o(dVar.F);
            dVar2.o(dVar.G);
            dVar2.o(dVar.H);
        }
    }

    public n(int i) {
        int i2 = f;
        f = i2 + 1;
        this.b = i2;
        this.c = i;
    }

    public boolean a(d dVar) {
        if (this.a.contains(dVar)) {
            return false;
        }
        this.a.add(dVar);
        return true;
    }

    public void b(ArrayList<n> arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                n nVar = arrayList.get(i);
                if (this.e == nVar.b) {
                    d(this.c, nVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c(u0.f.b.d dVar, int i) {
        int i2;
        c cVar;
        if (this.a.size() == 0) {
            return 0;
        }
        ArrayList<d> arrayList = this.a;
        e eVar = (e) arrayList.get(0).P;
        dVar.u();
        eVar.d(dVar, false);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList.get(i3).d(dVar, false);
        }
        if (i == 0 && eVar.f52t0 > 0) {
            u0.d.a.a(eVar, dVar, arrayList, 0);
        }
        if (i == 1 && eVar.f53u0 > 0) {
            u0.d.a.a(eVar, dVar, arrayList, 1);
        }
        try {
            dVar.q();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.d = new ArrayList<>();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            this.d.add(new a(this, arrayList.get(i4), dVar, i));
        }
        if (i == 0) {
            i2 = dVar.o(eVar.D);
            cVar = eVar.F;
        } else {
            i2 = dVar.o(eVar.E);
            cVar = eVar.G;
        }
        int o = dVar.o(cVar);
        dVar.u();
        return o - i2;
    }

    public void d(int i, n nVar) {
        Iterator<d> it = this.a.iterator();
        while (it.hasNext()) {
            d next = it.next();
            nVar.a(next);
            if (i == 0) {
                next.j0 = nVar.b;
            } else {
                next.k0 = nVar.b;
            }
        }
        this.e = nVar.b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.c;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown");
        sb.append(" [");
        String k = o0.b.a.a.a.k(sb, this.b, "] <");
        Iterator<d> it = this.a.iterator();
        while (it.hasNext()) {
            StringBuilder v = o0.b.a.a.a.v(k, " ");
            v.append(it.next().d0);
            k = v.toString();
        }
        return o0.b.a.a.a.h(k, " >");
    }
}
