package c1.a.c.p;

import java.util.ArrayList;
import p0.a.c;
import p0.z.c.i;
import p0.z.c.j;

public final class a {
    public final ArrayList<a> a;
    public final c1.a.c.o.a b;
    public final ArrayList<Object> c;
    public boolean d;
    public final String e;
    public final b f;
    public final c1.a.c.a g;
    public final Object h;

    /* renamed from: c1.a.c.p.a$a  reason: collision with other inner class name */
    public static final class C0017a extends j implements p0.z.b.a<T> {
        public final /* synthetic */ a g;
        public final /* synthetic */ c1.a.c.n.a h;
        public final /* synthetic */ c i;
        public final /* synthetic */ p0.z.b.a j;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0017a(a aVar, c1.a.c.n.a aVar2, c cVar, p0.z.b.a aVar3) {
            super(0);
            this.g = aVar;
            this.h = aVar2;
            this.i = cVar;
            this.j = aVar3;
        }

        @Override // p0.z.b.a
        public final T invoke() {
            return (T) this.g.b(this.h, this.i, this.j);
        }
    }

    public a(String str, b bVar, c1.a.c.a aVar, Object obj) {
        if (str == null) {
            i.f("id");
            throw null;
        } else if (bVar == null) {
            i.f("_scopeDefinition");
            throw null;
        } else if (aVar != null) {
            this.e = str;
            this.f = bVar;
            this.g = aVar;
            this.h = obj;
            this.a = new ArrayList<>();
            this.b = new c1.a.c.o.a(aVar, this);
            this.c = new ArrayList<>();
        } else {
            i.f("_koin");
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0027, code lost:
        if (r2 != null) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> T a(p0.a.c<?> r8, c1.a.c.n.a r9, p0.z.b.a<c1.a.c.m.a> r10) {
        /*
        // Method dump skipped, instructions count: 190
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.a.c.p.a.a(p0.a.c, c1.a.c.n.a, p0.z.b.a):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a4, code lost:
        if (r7 != null) goto L_0x00a9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> T b(c1.a.c.n.a r7, p0.a.c<?> r8, p0.z.b.a<c1.a.c.m.a> r9) {
        /*
        // Method dump skipped, instructions count: 229
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.a.c.p.a.b(c1.a.c.n.a, p0.a.c, p0.z.b.a):java.lang.Object");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.e, aVar.e) && i.a(this.f, aVar.f) && i.a(this.g, aVar.g) && i.a(this.h, aVar.h);
    }

    public int hashCode() {
        String str = this.e;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        b bVar = this.f;
        int hashCode2 = (hashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        c1.a.c.a aVar = this.g;
        int hashCode3 = (hashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        Object obj = this.h;
        if (obj != null) {
            i = obj.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        return o0.b.a.a.a.l(o0.b.a.a.a.s("['"), this.e, "']");
    }
}
