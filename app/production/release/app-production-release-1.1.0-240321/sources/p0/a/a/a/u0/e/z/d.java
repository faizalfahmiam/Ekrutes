package p0.a.a.a.u0.e.z;

import java.util.LinkedList;
import java.util.List;
import p0.a.a.a.u0.e.o;
import p0.a.a.a.u0.e.p;
import p0.v.f;
import p0.z.c.i;

public final class d implements c {
    public final p a;
    public final o b;

    public d(p pVar, o oVar) {
        this.a = pVar;
        this.b = oVar;
    }

    @Override // p0.a.a.a.u0.e.z.c
    public String a(int i) {
        String str = (String) this.a.g.get(i);
        i.b(str, "strings.getString(index)");
        return str;
    }

    @Override // p0.a.a.a.u0.e.z.c
    public boolean b(int i) {
        return d(i).h.booleanValue();
    }

    @Override // p0.a.a.a.u0.e.z.c
    public String c(int i) {
        p0.p<List<String>, List<String>, Boolean> d = d(i);
        A a2 = d.f;
        String x = f.x(d.g, ".", null, null, 0, null, null, 62);
        if (a2.isEmpty()) {
            return x;
        }
        return f.x(a2, "/", null, null, 0, null, null, 62) + '/' + x;
    }

    public final p0.p<List<String>, List<String>, Boolean> d(int i) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z = false;
        while (i != -1) {
            o.c cVar = this.b.g.get(i);
            p pVar = this.a;
            i.b(cVar, "proto");
            String str = (String) pVar.g.get(cVar.i);
            o.c.EnumC0175c cVar2 = cVar.j;
            if (cVar2 != null) {
                int ordinal = cVar2.ordinal();
                if (ordinal == 0) {
                    linkedList2.addFirst(str);
                } else if (ordinal == 1) {
                    linkedList.addFirst(str);
                } else if (ordinal == 2) {
                    linkedList2.addFirst(str);
                    z = true;
                }
                i = cVar.h;
            } else {
                i.e();
                throw null;
            }
        }
        return new p0.p<>(linkedList, linkedList2, Boolean.valueOf(z));
    }
}
