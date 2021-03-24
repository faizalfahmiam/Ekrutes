package a1.a.c.h;

import a1.a.c.p.b;
import java.util.List;
import n0.a.c;
import n0.q;
import n0.z.b.l;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class a<T> {
    public final b a;
    public final c<?> b;
    public final a1.a.c.n.a c;
    public final p<a1.a.c.p.a, a1.a.c.m.a, T> d;
    public final c e;
    public final List<c<?>> f;
    public final d g;
    public final e h;
    public final b<T> i;

    /* renamed from: a1.a.c.h.a$a  reason: collision with other inner class name */
    public static final class C0000a extends j implements l<c<?>, String> {
        public static final C0000a g = new C0000a();

        public C0000a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public String i(c<?> cVar) {
            c<?> cVar2 = cVar;
            if (cVar2 != null) {
                return a1.a.d.a.a(cVar2);
            }
            i.f("it");
            throw null;
        }
    }

    public a(b bVar, c cVar, a1.a.c.n.a aVar, p pVar, c cVar2, List list, d dVar, e eVar, b bVar2, int i2) {
        int i3 = i2 & 4;
        list = (i2 & 32) != 0 ? n0.v.l.f : list;
        dVar = (i2 & 64) != 0 ? new d(false, false, 3) : dVar;
        e eVar2 = (i2 & 128) != 0 ? new e(null, 1) : null;
        b<T> bVar3 = (i2 & 256) != 0 ? new b<>(null, 1) : null;
        if (bVar == null) {
            i.f("scopeDefinition");
            throw null;
        } else if (cVar == null) {
            i.f("primaryType");
            throw null;
        } else if (eVar2 == null) {
            i.f("properties");
            throw null;
        } else if (bVar3 != null) {
            this.a = bVar;
            this.b = cVar;
            this.c = null;
            this.d = pVar;
            this.e = cVar2;
            this.f = list;
            this.g = dVar;
            this.h = eVar2;
            this.i = bVar3;
        } else {
            i.f("callbacks");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            a aVar = (a) obj;
            return !(i.a(this.b, aVar.b) ^ true) && !(i.a(this.c, aVar.c) ^ true) && !(i.a(this.a, aVar.a) ^ true);
        }
        throw new q("null cannot be cast to non-null type org.koin.core.definition.BeanDefinition<*>");
    }

    public int hashCode() {
        a1.a.c.n.a aVar = this.c;
        int hashCode = aVar != null ? aVar.hashCode() : 0;
        return this.a.hashCode() + ((this.b.hashCode() + (hashCode * 31)) * 31);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0031, code lost:
        if (r2 != null) goto L_0x0035;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
        // Method dump skipped, instructions count: 150
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.a.c.h.a.toString():java.lang.String");
    }
}
