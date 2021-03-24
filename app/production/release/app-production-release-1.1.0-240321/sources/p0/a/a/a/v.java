package p0.a.a.a;

import java.lang.annotation.Annotation;
import java.util.List;
import p0.a.a.a.u0.b.c0;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.f.d;
import p0.a.h;
import p0.a.j;
import p0.z.c.i;
import p0.z.c.p;
import p0.z.c.u;

public final class v implements h {
    public static final /* synthetic */ j[] e = {u.c(new p(u.a(v.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), u.c(new p(u.a(v.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    public final j0 a;
    public final f<?> b;
    public final int c;
    public final h.a d;

    public static final class a extends p0.z.c.j implements p0.z.b.a<List<? extends Annotation>> {
        public final /* synthetic */ v g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(v vVar) {
            super(0);
            this.g = vVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public List<? extends Annotation> invoke() {
            return r0.b(this.g.a());
        }
    }

    public v(f<?> fVar, int i, h.a aVar, p0.z.b.a<? extends c0> aVar2) {
        if (fVar != null) {
            this.b = fVar;
            this.c = i;
            this.d = aVar;
            this.a = o0.k.a.a.b2(aVar2);
            o0.k.a.a.b2(new a(this));
            return;
        }
        i.f("callable");
        throw null;
    }

    public final c0 a() {
        j0 j0Var = this.a;
        j jVar = e[0];
        return (c0) j0Var.a();
    }

    @Override // p0.a.h
    public String d() {
        c0 a2 = a();
        if (!(a2 instanceof w0)) {
            a2 = null;
        }
        w0 w0Var = (w0) a2;
        if (w0Var == null || w0Var.c().Y()) {
            return null;
        }
        d d2 = w0Var.d();
        i.b(d2, "valueParameter.name");
        if (d2.g) {
            return null;
        }
        return d2.j();
    }

    public boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            return i.a(this.b, vVar.b) && i.a(a(), vVar.a());
        }
    }

    public int hashCode() {
        return a().hashCode() + (this.b.hashCode() * 31);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0050  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
        // Method dump skipped, instructions count: 130
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.v.toString():java.lang.String");
    }
}
