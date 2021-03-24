package p0.a.a.a.u0.n;

import java.util.Arrays;
import java.util.Collection;
import p0.a.a.a.u0.b.s;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class d {
    public final p0.a.a.a.u0.f.d a;
    public final p0.d0.d b;
    public final Collection<p0.a.a.a.u0.f.d> c;
    public final l<s, String> d;
    public final b[] e;

    public static final class a extends j implements l {
        public static final a g = new a();

        public a() {
            super(1);
        }

        @Override // p0.z.b.l
        public Object i(Object obj) {
            if (((s) obj) != null) {
                return null;
            }
            i.f("$receiver");
            throw null;
        }
    }

    public static final class b extends j implements l {
        public static final b g = new b();

        public b() {
            super(1);
        }

        @Override // p0.z.b.l
        public Object i(Object obj) {
            if (((s) obj) != null) {
                return null;
            }
            i.f("$receiver");
            throw null;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public d(Collection<p0.a.a.a.u0.f.d> collection, b[] bVarArr, l<? super s, String> lVar) {
        this(null, null, collection, lVar, (b[]) Arrays.copyOf(bVarArr, bVarArr.length));
        if (collection == null) {
            i.f("nameList");
            throw null;
        } else if (bVarArr == null) {
            i.f("checks");
            throw null;
        } else if (lVar != null) {
        } else {
            i.f("additionalChecks");
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: p0.z.b.l<? super p0.a.a.a.u0.b.s, java.lang.String> */
    /* JADX WARN: Multi-variable type inference failed */
    public d(p0.a.a.a.u0.f.d dVar, p0.d0.d dVar2, Collection<p0.a.a.a.u0.f.d> collection, l<? super s, String> lVar, b... bVarArr) {
        this.a = null;
        this.b = dVar2;
        this.c = collection;
        this.d = lVar;
        this.e = bVarArr;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: p0.z.b.l<? super p0.a.a.a.u0.b.s, java.lang.String> */
    /* JADX WARN: Multi-variable type inference failed */
    public d(p0.a.a.a.u0.f.d dVar, b[] bVarArr, l<? super s, String> lVar) {
        if (dVar == null) {
            i.f("name");
            throw null;
        } else if (bVarArr == null) {
            i.f("checks");
            throw null;
        } else if (lVar != 0) {
            this.a = dVar;
            this.b = null;
            this.c = null;
            this.d = lVar;
            this.e = (b[]) Arrays.copyOf(bVarArr, bVarArr.length);
        } else {
            i.f("additionalChecks");
            throw null;
        }
    }
}
