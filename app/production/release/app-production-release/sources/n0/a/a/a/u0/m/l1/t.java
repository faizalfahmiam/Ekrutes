package n0.a.a.a.u0.m.l1;

import java.util.Objects;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.l1.l;
import n0.a.e;
import n0.z.b.p;
import n0.z.c.h;
import n0.z.c.i;
import n0.z.c.u;

public final /* synthetic */ class t extends h implements p<d0, d0, Boolean> {
    public t(s sVar) {
        super(2, sVar);
    }

    @Override // n0.a.b, n0.z.c.b
    public final String d() {
        return "isStrictSupertype";
    }

    @Override // n0.z.c.b
    public final e f() {
        return u.a(s.class);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public Boolean h(d0 d0Var, d0 d0Var2) {
        d0 d0Var3 = d0Var;
        d0 d0Var4 = d0Var2;
        if (d0Var3 == null) {
            i.f("p1");
            throw null;
        } else if (d0Var4 != null) {
            Objects.requireNonNull((s) this.g);
            Objects.requireNonNull(l.b);
            m mVar = l.a.a;
            return Boolean.valueOf(mVar.d(d0Var3, d0Var4) && !mVar.d(d0Var4, d0Var3));
        } else {
            i.f("p2");
            throw null;
        }
    }

    @Override // n0.z.c.b
    public final String j() {
        return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
    }
}
