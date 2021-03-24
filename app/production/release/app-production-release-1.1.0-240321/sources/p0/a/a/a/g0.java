package p0.a.a.a;

import java.util.ArrayList;
import java.util.List;
import p0.a.a.a.u0.b.r0;
import p0.a.a.a.u0.m.d0;
import p0.a.j;
import p0.a.k;
import p0.a.l;
import p0.z.c.i;
import p0.z.c.p;
import p0.z.c.u;

public final class g0 implements l {
    public static final /* synthetic */ j[] c = {u.c(new p(u.a(g0.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};
    public final j0 a;
    public final r0 b;

    public static final class a extends p0.z.c.j implements p0.z.b.a<List<? extends e0>> {
        public final /* synthetic */ g0 g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(g0 g0Var) {
            super(0);
            this.g = g0Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public List<? extends e0> invoke() {
            List<d0> upperBounds = this.g.b.getUpperBounds();
            i.b(upperBounds, "descriptor.upperBounds");
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(upperBounds, 10));
            for (T t : upperBounds) {
                i.b(t, "kotlinType");
                arrayList.add(new e0(t, new f0(this)));
            }
            return arrayList;
        }
    }

    public g0(r0 r0Var) {
        if (r0Var != null) {
            this.b = r0Var;
            this.a = o0.k.a.a.b2(new a(this));
            return;
        }
        i.f("descriptor");
        throw null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof g0) && i.a(this.b, ((g0) obj).b);
    }

    @Override // p0.a.l
    public List<k> getUpperBounds() {
        j0 j0Var = this.a;
        j jVar = c[0];
        return (List) j0Var.a();
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        String str;
        n0 n0Var = n0.b;
        r0 r0Var = this.b;
        if (r0Var != null) {
            StringBuilder sb = new StringBuilder();
            int ordinal = r0Var.l0().ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    str = "out ";
                }
                sb.append(r0Var.d());
                String sb2 = sb.toString();
                i.b(sb2, "StringBuilder().apply(builderAction).toString()");
                return sb2;
            }
            str = "in ";
            sb.append(str);
            sb.append(r0Var.d());
            String sb22 = sb.toString();
            i.b(sb22, "StringBuilder().apply(builderAction).toString()");
            return sb22;
        }
        i.f("typeParameter");
        throw null;
    }
}
